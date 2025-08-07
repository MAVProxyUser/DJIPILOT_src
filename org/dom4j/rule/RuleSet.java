package org.dom4j.rule;

import java.util.ArrayList;
import org.dom4j.Node;

public class RuleSet {
    private Rule[] ruleArray;
    private ArrayList rules;

    public void addAll(RuleSet ruleSet0) {
    }

    public void addRule(Rule rule0) {
    }

    public Rule getMatchingRule(Node node0) {
    }

    protected Rule[] getRuleArray() {
    }

    public void removeRule(Rule rule0) {
        this.rules.remove(rule0);
        this.ruleArray = null;
    }

    @Override
    public String toString() {
    }
}

