package com.facebook.stetho.inspector.elements.android;

import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import com.facebook.stetho.common.Accumulator;
import com.facebook.stetho.inspector.elements.AbstractChainedDescriptor;
import com.facebook.stetho.inspector.elements.Descriptor.Host;
import javax.annotation.Nullable;

final class WindowDescriptor extends AbstractChainedDescriptor implements HighlightableDescriptor {
    @Nullable
    public Object getElementToHighlightAtPosition(Window window0, int v, int v1, Rect rect0) {
        Host descriptor$Host0 = this.getHost();
        if((descriptor$Host0 instanceof AndroidDescriptorHost)) {
            View view0 = window0.peekDecorView();
            HighlightableDescriptor highlightableDescriptor0 = ((AndroidDescriptorHost)descriptor$Host0).getHighlightableDescriptor(view0);
            return highlightableDescriptor0 == null ? null : highlightableDescriptor0.getElementToHighlightAtPosition(view0, v, v1, rect0);
        }
        return null;
    }

    @Override  // com.facebook.stetho.inspector.elements.android.HighlightableDescriptor
    public Object getElementToHighlightAtPosition(Object object0, int v, int v1, Rect rect0) {
    }

    public View getViewAndBoundsForHighlighting(Window window0, Rect rect0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.android.HighlightableDescriptor
    public View getViewAndBoundsForHighlighting(Object object0, Rect rect0) {
    }

    protected void onGetChildren(Window window0, Accumulator accumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onGetChildren(Object object0, Accumulator accumulator0) {
    }
}

