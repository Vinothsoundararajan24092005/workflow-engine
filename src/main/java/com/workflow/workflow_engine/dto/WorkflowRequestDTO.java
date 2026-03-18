package com.workflow.workflow_engine.dto;

import jakarta.validation.constraints.NotNull;

public class WorkflowRequestDTO {

    @NotNull
    private String name;

    @NotNull
    private Integer version;

    // ✅ ADD THESE
    private String nodesJson;
    private String edgesJson;
    private Boolean isActive;
    private String inputSchema;
    private String startStepId;

    // getters & setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getVersion() { return version; }
    public void setVersion(Integer version) { this.version = version; }

    public String getNodesJson() { return nodesJson; }
    public void setNodesJson(String nodesJson) { this.nodesJson = nodesJson; }

    public String getEdgesJson() { return edgesJson; }
    public void setEdgesJson(String edgesJson) { this.edgesJson = edgesJson; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public String getInputSchema() { return inputSchema; }
    public void setInputSchema(String inputSchema) { this.inputSchema = inputSchema; }

    public String getStartStepId() { return startStepId; }
    public void setStartStepId(String startStepId) { this.startStepId = startStepId; }
}