package com.mikepenz.iconics;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

public final class IconicsSizePx extends IconicsSize {
    private final Number iuF;

    public IconicsSizePx(Number number0) {
    }

    @Override  // com.mikepenz.iconics.IconicsSize
    public int cf(Context context0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "context");
        return this.iuF.intValue();
    }

    @Override  // com.mikepenz.iconics.IconicsSize
    public float cg(Context context0) {
    }
}

