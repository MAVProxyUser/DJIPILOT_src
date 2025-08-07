package org.dom4j.xpath;

import org.dom4j.Node;
import org.dom4j.XPathException;
import org.dom4j.rule.Pattern;
import org.jaxen.Context;
import org.jaxen.ContextSupport;
import org.jaxen.JaxenException;
import org.jaxen.NamespaceContext;
import org.jaxen.SimpleNamespaceContext;
import org.jaxen.SimpleVariableContext;
import org.jaxen.VariableContext;
import org.jaxen.XPathFunctionContext;
import org.jaxen.dom4j.DocumentNavigator;

public class XPathPattern implements Pattern {
    private Context context;
    private org.jaxen.pattern.Pattern pattern;
    private String text;

    public XPathPattern(String s) {
    }

    public XPathPattern(org.jaxen.pattern.Pattern pattern0) {
    }

    protected ContextSupport getContextSupport() {
        return new ContextSupport(((NamespaceContext)new SimpleNamespaceContext()), XPathFunctionContext.getInstance(), ((VariableContext)new SimpleVariableContext()), DocumentNavigator.getInstance());
    }

    @Override  // org.dom4j.rule.Pattern
    public short getMatchType() {
    }

    @Override  // org.dom4j.rule.Pattern
    public String getMatchesNodeName() {
        return this.pattern.getMatchesNodeName();
    }

    @Override  // org.dom4j.rule.Pattern
    public double getPriority() {
    }

    public String getText() {
    }

    @Override  // org.dom4j.rule.Pattern
    public Pattern[] getUnionPatterns() {
    }

    protected void handleJaxenException(JaxenException jaxenException0) throws XPathException {
    }

    @Override  // org.dom4j.rule.Pattern
    public boolean matches(Node node0) {
    }

    public void setVariableContext(VariableContext variableContext0) {
    }

    @Override
    public String toString() {
    }
}

