package com.amap.api.mapcore.util;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater.Factory;
import android.view.LayoutInflater;
import android.view.View;
import java.util.HashMap;
import java.util.HashSet;

public class fr extends ContextThemeWrapper {
    public class a {
        public HashSet a;
        public HashMap b;
        final fr c;

        public a(fr fr0) {
        }
    }

    private Resources a;
    private LayoutInflater b;
    private ClassLoader c;
    private static final String[] d;
    private a e;
    private LayoutInflater.Factory f;

    static {
    }

    public fr(Context context0, int v, ClassLoader classLoader0) {
    }

    static View a(fr fr0, String s, Context context0, AttributeSet attributeSet0) {
    }

    private final View a(String s, Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.view.ContextThemeWrapper
    public Resources getResources() {
    }

    @Override  // android.view.ContextThemeWrapper
    public Object getSystemService(String s) {
    }

    class com.amap.api.mapcore.util.fr.1 implements LayoutInflater.Factory {
        final fr a;

        com.amap.api.mapcore.util.fr.1(fr fr0) {
        }

        @Override  // android.view.LayoutInflater$Factory
        public View onCreateView(String s, Context context0, AttributeSet attributeSet0) {
        }
    }

}

