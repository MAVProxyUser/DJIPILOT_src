package com.mikepenz.iconics;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

public final class IconicsSizeRes extends IconicsSize {
    private final int iuG;

    public IconicsSizeRes(int v) {
    }

    @Override  // com.mikepenz.iconics.IconicsSize
    public int cf(Context context0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "context");
        return context0.getResources().getDimensionPixelSize(this.iuG);
    }

    @Override  // com.mikepenz.iconics.IconicsSize
    public float cg(Context context0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "context");
        return (float)this.cf(context0);
    }
}

