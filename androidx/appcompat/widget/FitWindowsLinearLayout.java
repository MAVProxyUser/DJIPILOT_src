package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;

public class FitWindowsLinearLayout extends LinearLayout implements FitWindowsViewGroup {
    private OnFitSystemWindowsListener oS;

    public FitWindowsLinearLayout(Context context0) {
    }

    public FitWindowsLinearLayout(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.view.View
    protected boolean fitSystemWindows(Rect rect0) {
    }

    @Override  // androidx.appcompat.widget.FitWindowsViewGroup
    public void setOnFitSystemWindowsListener(OnFitSystemWindowsListener fitWindowsViewGroup$OnFitSystemWindowsListener0) {
    }
}

