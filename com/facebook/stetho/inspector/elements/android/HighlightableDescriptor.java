package com.facebook.stetho.inspector.elements.android;

import android.graphics.Rect;
import android.view.View;
import javax.annotation.Nullable;

public interface HighlightableDescriptor {
    @Nullable
    Object getElementToHighlightAtPosition(Object arg1, int arg2, int arg3, Rect arg4);

    View getViewAndBoundsForHighlighting(Object arg1, Rect arg2);
}

