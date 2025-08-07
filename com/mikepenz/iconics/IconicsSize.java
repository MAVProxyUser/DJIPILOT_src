package com.mikepenz.iconics;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public abstract class IconicsSize implements IconicsExtractor {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        @JvmStatic
        public final IconicsSize CR(int v) {
            return new IconicsSizeRes(v);
        }

        @JvmStatic
        public final IconicsSize Wwwwwwwwwwwwwwww(Number number0) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(number0, "px");
            return new IconicsSizePx(number0);
        }

        @JvmStatic
        public final IconicsSize Wwwwwwwwwwwwwwwww(Number number0) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(number0, "dp");
            return new IconicsSizeDp(number0);
        }
    }

    public static final IconicsSize iuA;
    public static final IconicsSize iuB;
    public static final Companion iuC;

    static {
    }

    private IconicsSize() {
    }

    public IconicsSize(DefaultConstructorMarker defaultConstructorMarker0) {
    }

    public static final IconicsSize CR(int v) {
    }

    @JvmStatic
    public static final IconicsSize Wwwwwwwwwwwwwwww(Number number0) {
        return IconicsSize.iuC.Wwwwwwwwwwwwwwww(number0);
    }

    public static final IconicsSize Wwwwwwwwwwwwwwwww(Number number0) {
    }

    public abstract int cf(Context arg1);

    public abstract float cg(Context arg1);
}

