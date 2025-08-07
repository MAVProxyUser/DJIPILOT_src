package com.facebook.stetho.inspector.elements.android;

import android.graphics.Rect;
import android.view.View;
import com.facebook.stetho.common.Accumulator;
import com.facebook.stetho.common.android.FragmentAccessor;
import com.facebook.stetho.common.android.FragmentCompat;
import com.facebook.stetho.common.android.ResourcesUtil;
import com.facebook.stetho.inspector.elements.AbstractChainedDescriptor;
import com.facebook.stetho.inspector.elements.AttributeAccumulator;
import com.facebook.stetho.inspector.elements.DescriptorMap;

final class FragmentDescriptor extends AbstractChainedDescriptor implements HighlightableDescriptor {
    private static final String ID_ATTRIBUTE_NAME;
    private static final String TAG_ATTRIBUTE_NAME;
    private final FragmentAccessor mAccessor;

    private FragmentDescriptor(FragmentCompat fragmentCompat0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.android.HighlightableDescriptor
    public Object getElementToHighlightAtPosition(Object object0, int v, int v1, Rect rect0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.android.HighlightableDescriptor
    public View getViewAndBoundsForHighlighting(Object object0, Rect rect0) {
    }

    private static void maybeRegister(DescriptorMap descriptorMap0, FragmentCompat fragmentCompat0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onGetAttributes(Object object0, AttributeAccumulator attributeAccumulator0) {
        int v = this.mAccessor.getId(object0);
        if(v != 0) {
            attributeAccumulator0.store("id", ResourcesUtil.getIdStringQuietly(object0, this.mAccessor.getResources(object0), v));
        }
        String s = this.mAccessor.getTag(object0);
        if(s != null && s.length() > 0) {
            attributeAccumulator0.store("tag", s);
        }
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onGetChildren(Object object0, Accumulator accumulator0) {
        View view0 = this.mAccessor.getView(object0);
        if(view0 != null) {
            accumulator0.store(view0);
        }
    }

    public static DescriptorMap register(DescriptorMap descriptorMap0) {
    }
}

