package com.workflow.workflow_engine.service;

import com.workflow.workflow_engine.dto.ExecutionRequestDTO;
import com.workflow.workflow_engine.model.Execution;
import com.workflow.workflow_engine.model.Workflow;
import com.workflow.workflow_engine.repository.ExecutionRepository;
import com.workflow.workflow_engine.repository.WorkflowRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

/*
 * Handles workflow execution
 */
@Service
public class ExecutionService {

    private final ExecutionRepository executionRepository;
    private final WorkflowRepository workflowRepository;

    public ExecutionService(
            ExecutionRepository executionRepository,
            WorkflowRepository workflowRepository
    ) {
        this.executionRepository = executionRepository;
        this.workflowRepository = workflowRepository;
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

        return executionRepository.save(execution);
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
}