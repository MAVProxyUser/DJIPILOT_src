package com.facebook.stetho.inspector.elements.android;

import android.app.Dialog;
import android.graphics.Rect;
import android.view.View;
import com.facebook.stetho.common.Accumulator;
import com.facebook.stetho.inspector.elements.AbstractChainedDescriptor;

final class DialogDescriptor extends AbstractChainedDescriptor implements HighlightableDescriptor {
    public Object getElementToHighlightAtPosition(Dialog dialog0, int v, int v1, Rect rect0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.android.HighlightableDescriptor
    public Object getElementToHighlightAtPosition(Object object0, int v, int v1, Rect rect0) {
    }

    public View getViewAndBoundsForHighlighting(Dialog dialog0, Rect rect0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.android.HighlightableDescriptor
    public View getViewAndBoundsForHighlighting(Object object0, Rect rect0) {
    }

    protected void onGetChildren(Dialog dialog0, Accumulator accumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onGetChildren(Object object0, Accumulator accumulator0) {
    }
}

