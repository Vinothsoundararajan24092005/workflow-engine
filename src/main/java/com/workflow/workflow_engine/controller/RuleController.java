package com.workflow.workflow_engine.controller;

import com.workflow.workflow_engine.dto.RuleRequestDTO;
import com.workflow.workflow_engine.model.Rule;
import com.workflow.workflow_engine.service.RuleService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/*
 * REST APIs for managing rules
 */
@RestController
public class RuleController {

    private final RuleService ruleService;

    public RuleController(RuleService ruleService) {
        this.ruleService = ruleService;
    }

    /*
     * Create rule for step
     */
    @PostMapping("/steps/{stepId}/rules")
    public Rule createRule(
            @PathVariable String stepId,
            @Valid @RequestBody RuleRequestDTO request
    ) {
        return ruleService.createRule(stepId, request);
    }

    /*
     * Get rules for step
     */
    @GetMapping("/steps/{stepId}/rules")
    public List<Rule> getRules(@PathVariable String stepId) {
        return ruleService.getRulesByStep(stepId);
    }

    /*
     * Update rule
     */
    @PutMapping("/rules/{ruleId}")
    public Rule updateRule(
            @PathVariable UUID ruleId,
            @Valid @RequestBody RuleRequestDTO request
    ) {
        return ruleService.updateRule(ruleId, request);
    }

    /*
     * Delete rule
     */
    @DeleteMapping("/rules/{ruleId}")
    public void deleteRule(@PathVariable UUID ruleId) {
        ruleService.deleteRule(ruleId);
    }
}