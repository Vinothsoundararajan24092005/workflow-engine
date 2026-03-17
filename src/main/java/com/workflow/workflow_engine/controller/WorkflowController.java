package com.workflow.workflow_engine.controller;

import com.workflow.workflow_engine.dto.WorkflowRequestDTO;
import com.workflow.workflow_engine.model.Workflow;
import com.workflow.workflow_engine.service.WorkflowService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/*
 * REST Controller exposing workflow APIs
 */
@RestController
@RequestMapping("/workflows")
public class WorkflowController {

    private final WorkflowService workflowService;

    /*
     * Constructor injection
     */
    public WorkflowController(WorkflowService workflowService) {
        this.workflowService = workflowService;
    }

    /*
     * Create workflow
     */
    @PostMapping
    public Workflow createWorkflow(@Valid @RequestBody WorkflowRequestDTO request) {
        return workflowService.createWorkflow(request);
    }

    /*
     * Get all workflows
     */
    @GetMapping
    public List<Workflow> getAllWorkflows() {
        return workflowService.getAllWorkflows();
    }

    /*
     * Get workflow by ID
     */
    @GetMapping("/{id}")
    public Optional<Workflow> getWorkflow(@PathVariable UUID id) {
        return workflowService.getWorkflowById(id);
    }

    /*
     * Update workflow
     */
    @PutMapping("/{id}")
    public Workflow updateWorkflow(
            @PathVariable UUID id,
            @Valid @RequestBody WorkflowRequestDTO request
    ) {
        return workflowService.updateWorkflow(id, request);
    }

    /*
     * Delete workflow
     */
    @DeleteMapping("/{id}")
    public void deleteWorkflow(@PathVariable UUID id) {
        workflowService.deleteWorkflow(id);
    }
}