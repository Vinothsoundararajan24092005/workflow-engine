package com.workflow.workflow_engine.service;
import com.workflow.workflow_engine.dto.WorkflowRequestDTO;
import com.workflow.workflow_engine.model.Workflow;
import com.workflow.workflow_engine.repository.WorkflowRepository;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/*
 * Service layer contains business logic
 */
@Service
public class WorkflowService {

    private final WorkflowRepository workflowRepository;

    /*
     * Constructor injection
     */
    public WorkflowService(WorkflowRepository workflowRepository) {
        this.workflowRepository = workflowRepository;
    }

    /*
     * Create new workflow
     */
    public Workflow createWorkflow(WorkflowRequestDTO request) {
        Workflow workflow = new Workflow();

        workflow.setName(request.getName());
        workflow.setVersion(request.getVersion());

        // ✅ ADD THIS
        workflow.setNodesJson(request.getNodesJson());
        workflow.setEdgesJson(request.getEdgesJson());

        return workflowRepository.save(workflow);
    }

    /*
     * Get all workflows
     */
    public List<Workflow> getAllWorkflows() {
        return workflowRepository.findAll();
    }

    /*
     * Get workflow by ID
     */
    public Optional<Workflow> getWorkflowById(UUID id) {
        return workflowRepository.findById(id);
    }

    /*
     * Update workflow
     */
    public Workflow updateWorkflow(UUID id, WorkflowRequestDTO request) {

        Workflow workflow = workflowRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workflow not found"));

        workflow.setName(request.getName());
        workflow.setVersion(request.getVersion());
        workflow.setIsActive(request.getIsActive());
        workflow.setInputSchema(request.getInputSchema());
        workflow.setStartStepId(request.getStartStepId());

        return workflowRepository.save(workflow);
    }

    /*
     * Delete workflow
     */
    public void deleteWorkflow(UUID id) {
        workflowRepository.deleteById(id);
    }
}