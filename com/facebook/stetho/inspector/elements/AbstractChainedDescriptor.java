package com.facebook.stetho.inspector.elements;

import com.facebook.stetho.common.Accumulator;

public abstract class AbstractChainedDescriptor extends Descriptor implements ChainedDescriptor {
    private Descriptor mSuper;

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public final void getAttributes(Object object0, AttributeAccumulator attributeAccumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public final void getChildren(Object object0, Accumulator accumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void getComputedStyles(Object object0, ComputedStyleAccumulator computedStyleAccumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public final String getLocalName(Object object0) {
        return this.onGetLocalName(object0);
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public final String getNodeName(Object object0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public final NodeType getNodeType(Object object0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public final String getNodeValue(Object object0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public final void getStyleRuleNames(Object object0, StyleRuleNameAccumulator styleRuleNameAccumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public final void getStyles(Object object0, String s, StyleAccumulator styleAccumulator0) {
    }

    final Descriptor getSuper() {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public final void hook(Object object0) {
    }

    protected void onGetAttributes(Object object0, AttributeAccumulator attributeAccumulator0) {
    }

    protected void onGetChildren(Object object0, Accumulator accumulator0) {
    }

    protected void onGetComputedStyles(Object object0, ComputedStyleAccumulator computedStyleAccumulator0) {
    }

    protected String onGetLocalName(Object object0) {
        return this.mSuper.getLocalName(object0);
    }

    protected String onGetNodeName(Object object0) {
    }

    protected NodeType onGetNodeType(Object object0) {
    }

    public String onGetNodeValue(Object object0) {
    }

    protected void onGetStyleRuleNames(Object object0, StyleRuleNameAccumulator styleRuleNameAccumulator0) {
    }

    protected void onGetStyles(Object object0, String s, StyleAccumulator styleAccumulator0) {
    }

    protected void onHook(Object object0) {
    }

    protected void onSetAttributesAsText(Object object0, String s) {
        this.mSuper.setAttributesAsText(object0, s);
    }

    protected void onSetStyle(Object object0, String s, String s1, String s2) {
    }

    protected void onUnhook(Object object0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public final void setAttributesAsText(Object object0, String s) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public final void setStyle(Object object0, String s, String s1, String s2) {
        this.mSuper.setStyle(object0, s, s1, s2);
    }

    @Override  // com.facebook.stetho.inspector.elements.ChainedDescriptor
    public void setSuper(Descriptor descriptor0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public final void unhook(Object object0) {
    }
}

