package org.dom4j.rule;

import java.util.List;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.XPath;

public class Stylesheet {
    private String modeName;
    private RuleManager ruleManager;

    public void addRule(Rule rule0) {
    }

    public void applyTemplates(Object object0, XPath xPath0) throws Exception {
        this.applyTemplates(object0, xPath0, this.modeName);
    }

    public void applyTemplates(Object object0, XPath xPath0, String s) throws Exception {
    }

    public void applyTemplates(List list0) throws Exception {
    }

    public void applyTemplates(List list0, String s) throws Exception {
        for(Object object0: list0) {
            Node node0 = (Node)object0;
            if((node0 instanceof Element)) {
                this.applyTemplates(((Element)node0), s);
                continue;
            }
            if(!(node0 instanceof Document)) {
                continue;
            }
            this.applyTemplates(((Document)node0), s);
        }
    }

    public void applyTemplates(Document document0) throws Exception {
        this.applyTemplates(document0, this.modeName);
    }

    public void applyTemplates(Document document0, String s) throws Exception {
    }

    public void applyTemplates(Element element0) throws Exception {
    }

    public void applyTemplates(Element element0, String s) throws Exception {
    }

    public void applyTemplates(Node node0) throws Exception {
    }

    public void applyTemplates(Node node0, String s) throws Exception {
    }

    public void clear() {
        this.ruleManager.clear();
    }

    public String getModeName() {
        return this.modeName;
    }

    public Action getValueOfAction() {
        return this.ruleManager.getValueOfAction();
    }

    public void removeRule(Rule rule0) {
        this.ruleManager.removeRule(rule0);
    }

    public void run(List list0) throws Exception {
    }

    public void run(List list0, String s) throws Exception {
        for(Object object0: list0) {
            this.run(((Node)object0), s);
        }
    }

    public void run(Node node0) throws Exception {
        this.run(node0, this.modeName);
    }

    public void run(Node node0, String s) throws Exception {
    }

    public void setModeName(String s) {
    }

    public void setValueOfAction(Action action0) {
    }
}

