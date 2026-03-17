package com.workflow.workflow_engine.controller;
import com.workflow.workflow_engine.dto.StepRequestDTO;
import com.workflow.workflow_engine.model.Step;
import com.workflow.workflow_engine.service.StepService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/*
 * REST APIs for managing steps
 */
@RestController
public class StepController {

    private final StepService stepService;

    public StepController(StepService stepService) {
        this.stepService = stepService;
    }

    /*
     * Create step for workflow
     */
    @PostMapping("/workflows/{workflowId}/steps")
    public Step createStep(
            @PathVariable String workflowId,
            @Valid @RequestBody StepRequestDTO request
    ) {
        return stepService.createStep(workflowId, request);
    }

    /*
     * Get all steps for workflow
     */
    @GetMapping("/workflows/{workflowId}/steps")
    public List<Step> getSteps(@PathVariable String workflowId) {
        return stepService.getStepsByWorkflow(workflowId);
    }

    /*
     * Update step
     */
    @PutMapping("/steps/{stepId}")
    public Step updateStep(
            @PathVariable UUID stepId,
            @Valid @RequestBody StepRequestDTO request
    ) {
        return stepService.updateStep(stepId, request);
    }

    /*
     * Delete step
     */
    @DeleteMapping("/steps/{stepId}")
    public void deleteStep(@PathVariable UUID stepId) {
        stepService.deleteStep(stepId);
    }
}