package com.mikepenz.iconics.internal;

import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import com.mikepenz.iconics.IconicsDrawable;

public final class CheckableIconBundle {
    private IconicsDrawable ivA;
    private IconicsDrawable ivB;
    private boolean ivz;

    public final boolean cEj() {
        return this.ivz;
    }

    public final void ci(Context context0) {
    }

    public final StateListDrawable cj(Context context0) {
    }

    public final IconicsDrawable getCheckedIcon() {
        return this.ivA;
    }

    public final IconicsDrawable getUncheckedIcon() {
    }

    public final void oO(boolean z) {
    }

    public final void setCheckedIcon(IconicsDrawable iconicsDrawable0) {
    }

    public final void setUncheckedIcon(IconicsDrawable iconicsDrawable0) {
        this.ivB = iconicsDrawable0;
    }
}

