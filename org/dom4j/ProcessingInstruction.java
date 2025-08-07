package org.dom4j;

import java.util.Map;

public interface ProcessingInstruction extends Node {
    String getTarget();

    @Override  // org.dom4j.Node
    String getText();

    String getValue(String arg1);

    Map getValues();

    boolean removeValue(String arg1);

    void setTarget(String arg1);

    void setValue(String arg1, String arg2);

    void setValues(Map arg1);
}

