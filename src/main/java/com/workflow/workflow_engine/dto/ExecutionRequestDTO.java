package com.workflow.workflow_engine.dto;

import lombok.Getter;
import lombok.Setter;

/*
 * Request body for starting workflow execution
 */
@Getter
@Setter
public class ExecutionRequestDTO {

    /*
     * Input data for workflow
     * Example:
     * { "amount": 200, "country": "US" }
     */
    private String data;

    /*
     * User triggering execution
     */
    private String triggeredBy;
}