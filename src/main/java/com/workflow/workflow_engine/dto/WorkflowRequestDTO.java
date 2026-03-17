package com.workflow.workflow_engine.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

/*
 * DTO used when creating or updating workflows
 * This prevents exposing entity directly
 */
@Getter
@Setter
public class WorkflowRequestDTO {

    /*
     * Name of workflow
     */
    @NotBlank(message = "Workflow name is required")
    private String name;

    /*
     * Workflow version
     */
    @NotNull(message = "Version is required")
    private Integer version;

    /*
     * Whether workflow is active
     */
    private Boolean isActive;

    /*
     * JSON schema defining workflow input
     */
    private String inputSchema;

    /*
     * First step of workflow
     */
    private String startStepId;
}