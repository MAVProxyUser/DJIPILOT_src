package com.mikepenz.iconics.animation;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.iconics.typeface.IIcon;
import com.mikepenz.iconics.typeface.ITypeface;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public class IconicsAnimatedDrawable extends IconicsDrawable {
    public static final class Runner {
        private IconicsAnimatedDrawable drawable;
        private WeakReference hYA;
        private boolean iuI;
        private final IconicsAnimatedDrawable.Runner.listener.1 iuJ;

        public static final IconicsAnimatedDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runner iconicsAnimatedDrawable$Runner0) {
        }

        public static final WeakReference Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runner iconicsAnimatedDrawable$Runner0) {
        }

        public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runner iconicsAnimatedDrawable$Runner0, IconicsAnimatedDrawable iconicsAnimatedDrawable0) {
            iconicsAnimatedDrawable$Runner0.drawable = iconicsAnimatedDrawable0;
        }

        public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runner iconicsAnimatedDrawable$Runner0, WeakReference weakReference0) {
        }

        public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runner iconicsAnimatedDrawable$Runner0, boolean z) {
        }

        public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runner iconicsAnimatedDrawable$Runner0) {
            return iconicsAnimatedDrawable$Runner0.iuI;
        }

        public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, IconicsAnimatedDrawable iconicsAnimatedDrawable0) {
        }

        public final void cDH() {
        }
    }

    private final ArrayList iuH;

    public IconicsAnimatedDrawable(Context context0) {
    }

    public IconicsAnimatedDrawable(Context context0, char c) {
    }

    public IconicsAnimatedDrawable(Context context0, IIcon iIcon0) {
    }

    protected IconicsAnimatedDrawable(Context context0, ITypeface iTypeface0, IIcon iIcon0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "context");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(iTypeface0, "typeface");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(iIcon0, "icon");
        super(context0, iTypeface0, iIcon0);
        this.iuH = new ArrayList();
    }

    public IconicsAnimatedDrawable(Context context0, String s) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "context");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(s, "icon");
        super(context0, s);
        this.iuH = new ArrayList();
    }

    public final IconicsAnimatedDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsAnimationProcessor iconicsAnimationProcessor0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(iconicsAnimationProcessor0, "processor");
        iconicsAnimationProcessor0.setDrawable$iconics_core(this);
        this.iuH.add(iconicsAnimationProcessor0);
        return this;
    }

    public final IconicsAnimatedDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsAnimationProcessor[] arr_iconicsAnimationProcessor) {
    }

    public final Runner bV(View view0) {
    }

    @Override  // com.mikepenz.iconics.IconicsDrawable
    public void draw(Canvas canvas0) {
    }
}

