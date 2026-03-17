package com.workflow.workflow_engine.service;

import com.workflow.workflow_engine.dto.ExecutionRequestDTO;
import com.workflow.workflow_engine.engine.RuleEvaluationEngine;
import com.workflow.workflow_engine.model.*;
import com.workflow.workflow_engine.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;

/*
 * Handles workflow execution
 */
@Service
public class ExecutionService {

    private final ExecutionRepository executionRepository;
    private final WorkflowRepository workflowRepository;
    private final StepRepository stepRepository;
    private final RuleRepository ruleRepository;
    private final ExecutionLogRepository logRepository;
    private final RuleEvaluationEngine ruleEngine;

    public ExecutionService(
            ExecutionRepository executionRepository,
            WorkflowRepository workflowRepository,
            StepRepository stepRepository,
            RuleRepository ruleRepository,
            ExecutionLogRepository logRepository,
            RuleEvaluationEngine ruleEngine
    ) {
        this.executionRepository = executionRepository;
        this.workflowRepository = workflowRepository;
        this.stepRepository = stepRepository;
        this.ruleRepository = ruleRepository;
        this.logRepository = logRepository;
        this.ruleEngine = ruleEngine;
    }

    /*
     * Start workflow execution
     */
    public Execution startExecution(UUID workflowId, ExecutionRequestDTO request) {

        Workflow workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new RuntimeException("Workflow not found"));

        Execution execution = new Execution();

        execution.setWorkflowId(workflowId.toString());
        execution.setWorkflowVersion(workflow.getVersion());
        execution.setStatus("IN_PROGRESS");
        execution.setCurrentStepId(workflow.getStartStepId());
        execution.setData(request.getData());
        execution.setTriggeredBy(request.getTriggeredBy());
        execution.setRetries(0);

        execution = executionRepository.save(execution);

        executeWorkflow(execution);

        return execution;
    }

    /*
     * Get execution status
     */
    public Execution getExecution(UUID executionId) {

        return executionRepository.findById(executionId)
                .orElseThrow(() -> new RuntimeException("Execution not found"));
    }

    /*
     * Cancel execution
     */
    public Execution cancelExecution(UUID executionId) {

        Execution execution = getExecution(executionId);

        execution.setStatus("CANCELLED");

        return executionRepository.save(execution);
    }

    /*
     * Retry execution
     */
    public Execution retryExecution(UUID executionId) {

        Execution execution = getExecution(executionId);

        execution.setRetries(execution.getRetries() + 1);

        execution.setStatus("IN_PROGRESS");

        return executionRepository.save(execution);
    }

    private void executeWorkflow(Execution execution) {

        String currentStepId = execution.getCurrentStepId();

        while (currentStepId != null) {

            Step step = stepRepository.findById(UUID.fromString(currentStepId))
                    .orElseThrow(() -> new RuntimeException("Step not found"));

            List<Rule> rules = ruleRepository.findByStepIdOrderByPriorityAsc(step.getId().toString());

            String nextStepId = null;

            for (Rule rule : rules) {

                boolean result = ruleEngine.evaluate(rule.getCondition(), Map.of());

                if (result) {
                    nextStepId = rule.getNextStepId();

                    logStepExecution(execution, step, rule);

                    break;
                }
            }

            currentStepId = nextStepId;

            execution.setCurrentStepId(currentStepId);

            executionRepository.save(execution);
        }

        execution.setStatus("COMPLETED");

        executionRepository.save(execution);
    }

    private void logStepExecution(Execution execution, Step step, Rule rule) {

        ExecutionLog log = new ExecutionLog();

        log.setExecutionId(execution.getId().toString());
        log.setStepId(step.getId().toString());
        log.setRuleEvaluated(rule.getCondition());
        log.setNextStepId(rule.getNextStepId());
        log.setStatus("SUCCESS");
        log.setMessage("Rule matched and step executed");

        logRepository.save(log);
    }
    public List<ExecutionLog> getExecutionLogs(UUID executionId) {

        return logRepository.findByExecutionId(executionId.toString());

    }

}