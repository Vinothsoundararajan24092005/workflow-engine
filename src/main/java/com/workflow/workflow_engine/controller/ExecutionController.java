package com.workflow.workflow_engine.controller;

import com.workflow.workflow_engine.dto.ExecutionRequestDTO;
import com.workflow.workflow_engine.model.Execution;
import com.workflow.workflow_engine.model.ExecutionLog;
import com.workflow.workflow_engine.repository.ExecutionLogRepository;
import com.workflow.workflow_engine.service.ExecutionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/*
 * REST APIs for workflow execution
 */



@RestController
public class ExecutionController {

    private final ExecutionService executionService;

    public ExecutionController(ExecutionService executionService) {
        this.executionService = executionService;
    }

    /*
     * Start workflow
     */
    @PostMapping("/workflows/{workflowId}/execute")
    public Execution startExecution(
            @PathVariable UUID workflowId,
            @Valid @RequestBody ExecutionRequestDTO request
    ) {
        return executionService.startExecution(workflowId, request);
    }

    /*
     * Get execution status
     */
    @GetMapping("/executions/{executionId}")
    public Execution getExecution(@PathVariable UUID executionId) {

        return executionService.getExecution(executionId);
    }

    /*
     * Cancel execution
     */
    @PostMapping("/executions/{executionId}/cancel")
    public Execution cancelExecution(@PathVariable UUID executionId) {

        return executionService.cancelExecution(executionId);
    }

    /*
     * Retry execution
     */
    @PostMapping("/executions/{executionId}/retry")
    public Execution retryExecution(@PathVariable UUID executionId) {

        return executionService.retryExecution(executionId);
    }

    @GetMapping("/executions/{executionId}/logs")
    public List<ExecutionLog> getExecutionLogs(@PathVariable UUID executionId) {

        return executionService.getExecutionLogs(executionId);

    }
}