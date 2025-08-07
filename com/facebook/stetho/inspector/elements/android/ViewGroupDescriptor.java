package com.facebook.stetho.inspector.elements.android;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.stetho.common.Accumulator;
import com.facebook.stetho.inspector.elements.AbstractChainedDescriptor;
import java.util.Map;
import javax.annotation.Nullable;

final class ViewGroupDescriptor extends AbstractChainedDescriptor implements HighlightableDescriptor {
    private final Map mViewToElementMap;

    private Object getElement(View view0, Object object0) {
    }

    private Object getElementForView(ViewGroup viewGroup0, View view0) {
    }

    public Object getElementToHighlightAtPosition(ViewGroup viewGroup0, int v, int v1, Rect rect0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.android.HighlightableDescriptor
    public Object getElementToHighlightAtPosition(Object object0, int v, int v1, Rect rect0) {
    }

    public View getViewAndBoundsForHighlighting(ViewGroup viewGroup0, Rect rect0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.android.HighlightableDescriptor
    @Nullable
    public View getViewAndBoundsForHighlighting(Object object0, Rect rect0) {
        return this.getViewAndBoundsForHighlighting(((ViewGroup)object0), rect0);
    }

    private boolean isChildVisible(View view0) {
        return view0 instanceof DocumentHiddenView ^ 1;
    }

    protected void onGetChildren(ViewGroup viewGroup0, Accumulator accumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onGetChildren(Object object0, Accumulator accumulator0) {
    }
}

