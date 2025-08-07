package com.facebook.stetho.inspector.elements;

import com.facebook.stetho.common.Accumulator;

public final class ObjectDescriptor extends Descriptor {
    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void getAttributes(Object object0, AttributeAccumulator attributeAccumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void getChildren(Object object0, Accumulator accumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void getComputedStyles(Object object0, ComputedStyleAccumulator computedStyleAccumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public String getLocalName(Object object0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public String getNodeName(Object object0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public NodeType getNodeType(Object object0) {
        return NodeType.ELEMENT_NODE;
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public String getNodeValue(Object object0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void getStyleRuleNames(Object object0, StyleRuleNameAccumulator styleRuleNameAccumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void getStyles(Object object0, String s, StyleAccumulator styleAccumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void hook(Object object0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void setAttributesAsText(Object object0, String s) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void setStyle(Object object0, String s, String s1, String s2) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void unhook(Object object0) {
    }
}

