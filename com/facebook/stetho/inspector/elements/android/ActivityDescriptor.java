package com.facebook.stetho.inspector.elements.android;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import com.facebook.stetho.common.Accumulator;
import com.facebook.stetho.common.android.FragmentCompat;
import com.facebook.stetho.inspector.elements.AbstractChainedDescriptor;

final class ActivityDescriptor extends AbstractChainedDescriptor implements HighlightableDescriptor {
    private static void getDialogFragments(FragmentCompat fragmentCompat0, Activity activity0, Accumulator accumulator0) {
    }

    public Object getElementToHighlightAtPosition(Activity activity0, int v, int v1, Rect rect0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.android.HighlightableDescriptor
    public Object getElementToHighlightAtPosition(Object object0, int v, int v1, Rect rect0) {
    }

    public View getViewAndBoundsForHighlighting(Activity activity0, Rect rect0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.android.HighlightableDescriptor
    public View getViewAndBoundsForHighlighting(Object object0, Rect rect0) {
    }

    protected void onGetChildren(Activity activity0, Accumulator accumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onGetChildren(Object object0, Accumulator accumulator0) {
        this.onGetChildren(((Activity)object0), accumulator0);
    }

    protected String onGetNodeName(Activity activity0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public String onGetNodeName(Object object0) {
    }
}

