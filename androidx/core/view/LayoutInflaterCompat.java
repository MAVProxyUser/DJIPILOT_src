package androidx.core.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater.Factory2;
import android.view.LayoutInflater.Factory;
import android.view.LayoutInflater;
import android.view.View;
import java.lang.reflect.Field;

public final class LayoutInflaterCompat {
    static class Factory2Wrapper implements LayoutInflater.Factory2 {
        final LayoutInflaterFactory XN;

        Factory2Wrapper(LayoutInflaterFactory layoutInflaterFactory0) {
        }

        @Override  // android.view.LayoutInflater$Factory2
        public View onCreateView(View view0, String s, Context context0, AttributeSet attributeSet0) {
        }

        @Override  // android.view.LayoutInflater$Factory
        public View onCreateView(String s, Context context0, AttributeSet attributeSet0) {
        }

        @Override
        public String toString() {
        }
    }

    private static final String TAG;
    private static Field XL;
    private static boolean XM;

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutInflater layoutInflater0, LayoutInflater.Factory2 layoutInflater$Factory20) {
    }

    @Deprecated
    public static LayoutInflaterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutInflater layoutInflater0) {
        LayoutInflater.Factory layoutInflater$Factory0 = layoutInflater0.getFactory();
        return (layoutInflater$Factory0 instanceof Factory2Wrapper) ? ((Factory2Wrapper)layoutInflater$Factory0).XN : null;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutInflater layoutInflater0, LayoutInflater.Factory2 layoutInflater$Factory20) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutInflater layoutInflater0, LayoutInflaterFactory layoutInflaterFactory0) {
    }
}

