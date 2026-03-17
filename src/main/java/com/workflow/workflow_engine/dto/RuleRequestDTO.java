package com.workflow.workflow_engine.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

/*
 * DTO for creating or updating rules
 */
@Getter
@Setter
public class RuleRequestDTO {

    /*
     * Logical condition for rule
     * Example: amount > 100 && country == 'US'
     */
    @NotBlank(message = "Condition is required")
    private String condition;

    /*
     * Next step ID to execute
     */
    private String nextStepId;

    /*
     * Rule priority
     * Lower number = higher priority
     */
    @NotNull(message = "Priority is required")
    private Integer priority;
}