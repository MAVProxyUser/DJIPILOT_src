package com.mikepenz.iconics.context;

import android.content.Context;
import android.content.ContextWrapper;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

public final class IconicsContextWrapper extends ContextWrapper {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final ContextWrapper ch(Context context0) {
        }
    }

    static final KProperty[] $$delegatedProperties;
    private final Lazy ivl;
    public static final Companion ivm;

    static {
    }

    private IconicsContextWrapper(Context context0) {
    }

    public IconicsContextWrapper(Context context0, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    private final InternalLayoutInflater cDM() {
    }

    public static final ContextWrapper ch(Context context0) {
    }

    @Override  // android.content.ContextWrapper
    public Object getSystemService(String s) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(s, "name");
        return Intrinsics.areEqual("layout_inflater", s) ? this.cDM() : super.getSystemService(s);
    }
}

