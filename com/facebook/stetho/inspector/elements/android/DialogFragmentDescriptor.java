package com.facebook.stetho.inspector.elements.android;

import android.graphics.Rect;
import android.view.View;
import com.facebook.stetho.common.Accumulator;
import com.facebook.stetho.common.android.DialogFragmentAccessor;
import com.facebook.stetho.common.android.FragmentCompat;
import com.facebook.stetho.inspector.elements.AttributeAccumulator;
import com.facebook.stetho.inspector.elements.ChainedDescriptor;
import com.facebook.stetho.inspector.elements.ComputedStyleAccumulator;
import com.facebook.stetho.inspector.elements.Descriptor;
import com.facebook.stetho.inspector.elements.DescriptorMap;
import com.facebook.stetho.inspector.elements.NodeType;
import com.facebook.stetho.inspector.elements.StyleAccumulator;
import com.facebook.stetho.inspector.elements.StyleRuleNameAccumulator;

final class DialogFragmentDescriptor extends Descriptor implements ChainedDescriptor, HighlightableDescriptor {
    private final DialogFragmentAccessor mAccessor;
    private Descriptor mSuper;

    private DialogFragmentDescriptor(FragmentCompat fragmentCompat0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void getAttributes(Object object0, AttributeAccumulator attributeAccumulator0) {
        this.mSuper.getAttributes(object0, attributeAccumulator0);
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void getChildren(Object object0, Accumulator accumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void getComputedStyles(Object object0, ComputedStyleAccumulator computedStyleAccumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.android.HighlightableDescriptor
    public Object getElementToHighlightAtPosition(Object object0, int v, int v1, Rect rect0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public String getLocalName(Object object0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public String getNodeName(Object object0) {
        return this.mSuper.getNodeName(object0);
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public NodeType getNodeType(Object object0) {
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

    @Override  // com.facebook.stetho.inspector.elements.android.HighlightableDescriptor
    public View getViewAndBoundsForHighlighting(Object object0, Rect rect0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void hook(Object object0) {
        this.mSuper.hook(object0);
    }

    private static void maybeRegister(DescriptorMap descriptorMap0, FragmentCompat fragmentCompat0) {
    }

    public static DescriptorMap register(DescriptorMap descriptorMap0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void setAttributesAsText(Object object0, String s) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void setStyle(Object object0, String s, String s1, String s2) {
    }

    @Override  // com.facebook.stetho.inspector.elements.ChainedDescriptor
    public void setSuper(Descriptor descriptor0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.NodeDescriptor
    public void unhook(Object object0) {
    }
}

