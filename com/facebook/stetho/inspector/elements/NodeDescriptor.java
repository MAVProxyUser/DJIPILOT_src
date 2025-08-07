package com.facebook.stetho.inspector.elements;

import com.facebook.stetho.common.Accumulator;
import com.facebook.stetho.common.ThreadBound;

public interface NodeDescriptor extends ThreadBound {
    void getAttributes(Object arg1, AttributeAccumulator arg2);

    void getChildren(Object arg1, Accumulator arg2);

    void getComputedStyles(Object arg1, ComputedStyleAccumulator arg2);

    String getLocalName(Object arg1);

    String getNodeName(Object arg1);

    NodeType getNodeType(Object arg1);

    String getNodeValue(Object arg1);

    void getStyleRuleNames(Object arg1, StyleRuleNameAccumulator arg2);

    void getStyles(Object arg1, String arg2, StyleAccumulator arg3);

    void hook(Object arg1);

    void setAttributesAsText(Object arg1, String arg2);

    void setStyle(Object arg1, String arg2, String arg3, String arg4);

    void unhook(Object arg1);
}

