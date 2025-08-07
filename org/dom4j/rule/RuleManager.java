package org.dom4j.rule;

import java.util.HashMap;
import org.dom4j.Node;

public class RuleManager {
    private int appearenceCount;
    private HashMap modes;
    private Action valueOfAction;

    protected void addDefaultRule(Mode mode0, Pattern pattern0, Action action0) {
    }

    protected void addDefaultRules(Mode mode0) {

        class org.dom4j.rule.RuleManager.1 implements Action {
            final Mode val$mode;

            org.dom4j.rule.RuleManager.1(RuleManager ruleManager0, Mode mode0) {
            }

            @Override  // org.dom4j.rule.Action
            public void run(Node node0) throws Exception {
            }
        }

    }

    public void addRule(Rule rule0) {
    }

    public void clear() {
    }

    protected Rule createDefaultRule(Pattern pattern0, Action action0) {
    }

    protected Mode createMode() {
    }

    public Rule getMatchingRule(String s, Node node0) {
        Mode mode0 = (Mode)this.modes.get(s);
        if(mode0 != null) {
            return mode0.getMatchingRule(node0);
        }
        System.out.println("Warning: No Mode for mode: " + null);
        return null;
    }

    public Mode getMode(String s) {
    }

    public Action getValueOfAction() {
    }

    public void removeRule(Rule rule0) {
    }

    public void setValueOfAction(Action action0) {
    }
}

