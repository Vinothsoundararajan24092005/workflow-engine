package com.workflow.workflow_engine.service;

import com.workflow.workflow_engine.dto.RuleRequestDTO;
import com.workflow.workflow_engine.model.Rule;
import com.workflow.workflow_engine.repository.RuleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/*
 * Business logic for rules
 */
@Service
public class RuleService {

    private final RuleRepository ruleRepository;

    public RuleService(RuleRepository ruleRepository) {
        this.ruleRepository = ruleRepository;
    }

    /*
     * Create rule
     */
    public Rule createRule(String stepId, RuleRequestDTO request) {

        Rule rule = new Rule();

        rule.setStepId(stepId);
        rule.setCondition(request.getCondition());
        rule.setNextStepId(request.getNextStepId());
        rule.setPriority(request.getPriority());

        return ruleRepository.save(rule);
    }

    /*
     * Get rules for step
     */
    public List<Rule> getRulesByStep(String stepId) {
        return ruleRepository.findByStepIdOrderByPriorityAsc(stepId);
    }

    /*
     * Update rule
     */
    public Rule updateRule(UUID ruleId, RuleRequestDTO request) {

        Rule rule = ruleRepository.findById(ruleId)
                .orElseThrow(() -> new RuntimeException("Rule not found"));

        rule.setCondition(request.getCondition());
        rule.setNextStepId(request.getNextStepId());
        rule.setPriority(request.getPriority());

        return ruleRepository.save(rule);
    }

    /*
     * Delete rule
     */
    public void deleteRule(UUID ruleId) {
        ruleRepository.deleteById(ruleId);
    }
}