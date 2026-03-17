package com.workflow.workflow_engine.service;
import com.workflow.workflow_engine.dto.StepRequestDTO;
import com.workflow.workflow_engine.model.Step;
import com.workflow.workflow_engine.repository.StepRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/*
 * Business logic for steps
 */
@Service
public class StepService {

    private final StepRepository stepRepository;

    public StepService(StepRepository stepRepository) {
        this.stepRepository = stepRepository;
    }

    /*
     * Create new step for a workflow
     */
    public Step createStep(String workflowId, StepRequestDTO request) {

        Step step = new Step();

        step.setWorkflowId(workflowId);
        step.setName(request.getName());
        step.setStepType(request.getStepType());
        step.setStepOrder(request.getStepOrder());
        step.setMetadata(request.getMetadata());

        return stepRepository.save(step);
    }

    /*
     * Get all steps for workflow
     */
    public List<Step> getStepsByWorkflow(String workflowId) {
        return stepRepository.findByWorkflowId(workflowId);
    }

    /*
     * Update step
     */
    public Step updateStep(UUID stepId, StepRequestDTO request) {

        Step step = stepRepository.findById(stepId)
                .orElseThrow(() -> new RuntimeException("Step not found"));

        step.setName(request.getName());
        step.setStepType(request.getStepType());
        step.setStepOrder(request.getStepOrder());
        step.setMetadata(request.getMetadata());

        return stepRepository.save(step);
    }

    /*
     * Delete step
     */
    public void deleteStep(UUID stepId) {
        stepRepository.deleteById(stepId);
    }
}