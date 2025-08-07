package com.google.android.material.expandable;

import android.os.Bundle;
import android.view.View;

public final class ExpandableWidgetHelper {
    private boolean expanded;
    private int expandedComponentIdHint;
    private final View widget;

    public ExpandableWidgetHelper(ExpandableWidget expandableWidget0) {
    }

    private void dispatchExpandedStateChanged() {
    }

    public int getExpandedComponentIdHint() {
    }

    public boolean isExpanded() {
    }

    public void onRestoreInstanceState(Bundle bundle0) {
    }

    public Bundle onSaveInstanceState() {
    }

    public boolean setExpanded(boolean z) {
        if(this.expanded != z) {
            this.expanded = z;
            this.dispatchExpandedStateChanged();
            return true;
        }
        return false;
    }

    public void setExpandedComponentIdHint(int v) {
        this.expandedComponentIdHint = v;
    }
}

