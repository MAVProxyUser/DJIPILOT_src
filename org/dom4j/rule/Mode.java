package org.dom4j.rule;

import java.util.Map;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.Node;

public class Mode {
    private Map attributeNameRuleSets;
    private Map elementNameRuleSets;
    private RuleSet[] ruleSets;

    public void addRule(Rule rule0) {
    }

    protected Map addToNameMap(Map map0, String s, Rule rule0) {
    }

    public void applyTemplates(Document document0) throws Exception {
        int v = document0.nodeCount();
        for(int v1 = 0; v1 < v; ++v1) {
            this.fireRule(document0.node(v1));
        }
    }

    public void applyTemplates(Element element0) throws Exception {
    }

    public void fireRule(Node node0) throws Exception {
    }

    public Rule getMatchingRule(Node node0) {
        int v = node0.getNodeType();
        if(v == 1) {
            if(this.elementNameRuleSets != null) {
                String s = node0.getName();
                RuleSet ruleSet0 = (RuleSet)this.elementNameRuleSets.get(s);
                if(ruleSet0 != null) {
                    Rule rule0 = ruleSet0.getMatchingRule(node0);
                    if(rule0 != null) {
                        return rule0;
                    }
                }
            }
        }
        else if(v == 2 && this.attributeNameRuleSets != null) {
            String s1 = node0.getName();
            RuleSet ruleSet1 = (RuleSet)this.attributeNameRuleSets.get(s1);
            if(ruleSet1 != null) {
                Rule rule1 = ruleSet1.getMatchingRule(node0);
                if(rule1 != null) {
                    return rule1;
                }
            }
        }
        if(v < 0 || v >= this.ruleSets.length) {
            v = 0;
        }
        Rule rule2 = null;
        RuleSet ruleSet2 = this.ruleSets[v];
        if(ruleSet2 != null) {
            rule2 = ruleSet2.getMatchingRule(node0);
        }
        if(rule2 == null && v != 0) {
            RuleSet ruleSet3 = this.ruleSets[0];
            return ruleSet3 == null ? rule2 : ruleSet3.getMatchingRule(node0);
        }
        return rule2;
    }

    protected RuleSet getRuleSet(int v) {
    }

    protected void removeFromNameMap(Map map0, String s, Rule rule0) {
    }

    public void removeRule(Rule rule0) {
    }
}

