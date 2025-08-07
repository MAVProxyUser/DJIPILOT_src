package org.dom4j;

import java.util.List;
import java.util.Map;
import org.jaxen.FunctionContext;
import org.jaxen.NamespaceContext;
import org.jaxen.VariableContext;

public interface XPath extends NodeFilter {
    boolean booleanValueOf(Object arg1);

    Object evaluate(Object arg1);

    FunctionContext getFunctionContext();

    NamespaceContext getNamespaceContext();

    String getText();

    VariableContext getVariableContext();

    @Override  // org.dom4j.NodeFilter
    boolean matches(Node arg1);

    Number numberValueOf(Object arg1);

    List selectNodes(Object arg1);

    List selectNodes(Object arg1, XPath arg2);

    List selectNodes(Object arg1, XPath arg2, boolean arg3);

    Object selectObject(Object arg1);

    Node selectSingleNode(Object arg1);

    void setFunctionContext(FunctionContext arg1);

    void setNamespaceContext(NamespaceContext arg1);

    void setNamespaceURIs(Map arg1);

    void setVariableContext(VariableContext arg1);

    void sort(List arg1);

    void sort(List arg1, boolean arg2);

    String valueOf(Object arg1);
}

