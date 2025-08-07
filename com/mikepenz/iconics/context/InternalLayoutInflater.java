package com.mikepenz.iconics.context;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater.Factory2;
import android.view.LayoutInflater.Factory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;

public final class InternalLayoutInflater extends LayoutInflater {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }
    }

    static final class PrivateWrapperFactory2 extends WrapperFactory2 {
        private final InternalLayoutInflater ivt;

        public PrivateWrapperFactory2(LayoutInflater.Factory2 layoutInflater$Factory20, InternalLayoutInflater internalLayoutInflater0) {
        }

        @Override  // com.mikepenz.iconics.context.InternalLayoutInflater$WrapperFactory2
        public View onCreateView(View view0, String s, Context context0, AttributeSet attributeSet0) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(s, "name");
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "context");
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(attributeSet0, "attrs");
            View view1 = this.getFactory2().onCreateView(view0, s, context0, attributeSet0);
            return IconicsFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ivt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view1, s, context0, attributeSet0), context0, attributeSet0);
        }
    }

    static class WrapperFactory2 implements LayoutInflater.Factory2 {
        private final LayoutInflater.Factory2 ivv;

        public WrapperFactory2(LayoutInflater.Factory2 layoutInflater$Factory20) {
        }

        protected final LayoutInflater.Factory2 getFactory2() {
        }

        @Override  // android.view.LayoutInflater$Factory2
        public View onCreateView(View view0, String s, Context context0, AttributeSet attributeSet0) {
        }

        @Override  // android.view.LayoutInflater$Factory
        public View onCreateView(String s, Context context0, AttributeSet attributeSet0) {
        }
    }

    static final class WrapperFactory implements LayoutInflater.Factory {
        private final LayoutInflater.Factory ivu;

        public WrapperFactory(LayoutInflater.Factory layoutInflater$Factory0) {
        }

        @Override  // android.view.LayoutInflater$Factory
        public View onCreateView(String s, Context context0, AttributeSet attributeSet0) {
        }
    }

    private boolean ivp;
    private Field ivq;
    private static final String[] ivr;
    public static final Companion ivs;

    static {
    }

    protected InternalLayoutInflater(Context context0) {
    }

    public InternalLayoutInflater(LayoutInflater layoutInflater0, Context context0, boolean z) {
    }

    private final View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, String s, Context context0, AttributeSet attributeSet0) {
    }

    private final void cDO() {
    }

    @Override  // android.view.LayoutInflater
    public LayoutInflater cloneInContext(Context context0) {
    }

    @Override  // android.view.LayoutInflater
    public View inflate(XmlPullParser xmlPullParser0, ViewGroup viewGroup0, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(xmlPullParser0, "parser");
        this.cDO();
        View view0 = super.inflate(xmlPullParser0, viewGroup0, z);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(view0, "super.inflate(parser, root, attachToRoot)");
        return view0;
    }

    private final void oJ(boolean z) {
        if(z) {
            return;
        }
        if(this.getFactory2() != null && !(this.getFactory2() instanceof WrapperFactory2)) {
            this.setFactory2(this.getFactory2());
        }
    }

    @Override  // android.view.LayoutInflater
    protected View onCreateView(View view0, String s, AttributeSet attributeSet0) throws ClassNotFoundException {
    }

    @Override  // android.view.LayoutInflater
    protected View onCreateView(String s, AttributeSet attributeSet0) throws ClassNotFoundException {
    }

    @Override  // android.view.LayoutInflater
    public void setFactory(LayoutInflater.Factory layoutInflater$Factory0) {
    }

    @Override  // android.view.LayoutInflater
    public void setFactory2(LayoutInflater.Factory2 layoutInflater$Factory20) {
    }
}

