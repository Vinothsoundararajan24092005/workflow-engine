package com.workflow.workflow_engine.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

/*
 * DTO used to create or update steps
 */
@Getter
@Setter
public class StepRequestDTO {

    /*
     * Step name
     * Example: Manager Approval
     */
    @NotBlank(message = "Step name is required")
    private String name;

    /*
     * Type of step
     * task | approval | notification
     */
    @NotBlank(message = "Step type is required")
    private String stepType;

    /*
     * Execution order
     */
    @NotNull(message = "Step order is required")
    private Integer stepOrder;

    /*
     * Additional configuration
     * Example: email template
     */
    private String metadata;
}