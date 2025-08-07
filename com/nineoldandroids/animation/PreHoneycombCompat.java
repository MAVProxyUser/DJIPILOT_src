package com.nineoldandroids.animation;

import android.view.View;
import com.nineoldandroids.util.FloatProperty;
import com.nineoldandroids.util.IntProperty;
import com.nineoldandroids.util.Property;
import com.nineoldandroids.view.animation.AnimatorProxy;

final class PreHoneycombCompat {
    static Property ixC;
    static Property ixD;
    static Property ixE;
    static Property ixF;
    static Property ixG;
    static Property ixH;
    static Property ixI;
    static Property ixJ;
    static Property ixK;
    static Property ixL;
    static Property ixM;
    static Property ixN;
    static Property ixO;
    static Property ixP;

    static {
        PreHoneycombCompat.ixC = new FloatProperty("alpha") {
            public void Wwwwwwwwwwwwwww(View view0, float f) {
                AnimatorProxy.cb(view0).setAlpha(f);
            }

            @Override  // com.nineoldandroids.util.Property
            public Object get(Object object0) {
            }

            public Float m(View view0) {
            }

            @Override  // com.nineoldandroids.util.FloatProperty
            public void setValue(Object object0, float f) {
            }
        };
        PreHoneycombCompat.ixD = new FloatProperty("pivotX") {
            public void Wwwwwwwwwwwwwww(View view0, float f) {
            }

            @Override  // com.nineoldandroids.util.Property
            public Object get(Object object0) {
                return this.m(((View)object0));
            }

            public Float m(View view0) {
            }

            @Override  // com.nineoldandroids.util.FloatProperty
            public void setValue(Object object0, float f) {
            }
        };
        PreHoneycombCompat.ixE = new FloatProperty("pivotY") {
            public void Wwwwwwwwwwwwwww(View view0, float f) {
            }

            @Override  // com.nineoldandroids.util.Property
            public Object get(Object object0) {
            }

            public Float m(View view0) {
            }

            @Override  // com.nineoldandroids.util.FloatProperty
            public void setValue(Object object0, float f) {
                this.Wwwwwwwwwwwwwww(((View)object0), f);
            }
        };
        PreHoneycombCompat.ixF = new FloatProperty("translationX") {
            public void Wwwwwwwwwwwwwww(View view0, float f) {
            }

            @Override  // com.nineoldandroids.util.Property
            public Object get(Object object0) {
            }

            public Float m(View view0) {
                return AnimatorProxy.cb(view0).getTranslationX();
            }

            @Override  // com.nineoldandroids.util.FloatProperty
            public void setValue(Object object0, float f) {
            }
        };
        PreHoneycombCompat.ixG = new FloatProperty("translationY") {
            {
                super(s);
            }

            public void Wwwwwwwwwwwwwww(View view0, float f) {
                AnimatorProxy.cb(view0).setTranslationY(f);
            }

            @Override  // com.nineoldandroids.util.Property
            public Object get(Object object0) {
            }

            public Float m(View view0) {
                return AnimatorProxy.cb(view0).getTranslationY();
            }

            @Override  // com.nineoldandroids.util.FloatProperty
            public void setValue(Object object0, float f) {
            }
        };
        PreHoneycombCompat.ixH = new FloatProperty("rotation") {
            {
                super(s);
            }

            public void Wwwwwwwwwwwwwww(View view0, float f) {
                AnimatorProxy.cb(view0).setRotation(f);
            }

            @Override  // com.nineoldandroids.util.Property
            public Object get(Object object0) {
            }

            public Float m(View view0) {
                return AnimatorProxy.cb(view0).getRotation();
            }

            @Override  // com.nineoldandroids.util.FloatProperty
            public void setValue(Object object0, float f) {
            }
        };
        PreHoneycombCompat.ixI = new FloatProperty("rotationX") {
            {
                super(s);
            }

            public void Wwwwwwwwwwwwwww(View view0, float f) {
            }

            @Override  // com.nineoldandroids.util.Property
            public Object get(Object object0) {
            }

            public Float m(View view0) {
            }

            @Override  // com.nineoldandroids.util.FloatProperty
            public void setValue(Object object0, float f) {
            }
        };
        PreHoneycombCompat.ixJ = new FloatProperty("rotationY") {
            public void Wwwwwwwwwwwwwww(View view0, float f) {
            }

            @Override  // com.nineoldandroids.util.Property
            public Object get(Object object0) {
                return this.m(((View)object0));
            }

            public Float m(View view0) {
                return AnimatorProxy.cb(view0).getRotationY();
            }

            @Override  // com.nineoldandroids.util.FloatProperty
            public void setValue(Object object0, float f) {
            }
        };
        PreHoneycombCompat.ixK = new FloatProperty("scaleX") {
            public void Wwwwwwwwwwwwwww(View view0, float f) {
            }

            @Override  // com.nineoldandroids.util.Property
            public Object get(Object object0) {
            }

            public Float m(View view0) {
            }

            @Override  // com.nineoldandroids.util.FloatProperty
            public void setValue(Object object0, float f) {
            }
        };
        PreHoneycombCompat.ixL = new FloatProperty("scaleY") {
            public void Wwwwwwwwwwwwwww(View view0, float f) {
            }

            @Override  // com.nineoldandroids.util.Property
            public Object get(Object object0) {
                return this.m(((View)object0));
            }

            public Float m(View view0) {
            }

            @Override  // com.nineoldandroids.util.FloatProperty
            public void setValue(Object object0, float f) {
            }
        };
        PreHoneycombCompat.ixM = new IntProperty("scrollX") {
            {
                super(s);
            }

            public void Illlllllllllllllllllllll(View view0, int v) {
                AnimatorProxy.cb(view0).setScrollX(v);
            }

            public Integer bX(View view0) {
            }

            @Override  // com.nineoldandroids.util.Property
            public Object get(Object object0) {
            }

            @Override  // com.nineoldandroids.util.IntProperty
            public void setValue(Object object0, int v) {
            }
        };
        PreHoneycombCompat.ixN = new IntProperty("scrollY") {
            public void Illlllllllllllllllllllll(View view0, int v) {
            }

            public Integer bX(View view0) {
                return AnimatorProxy.cb(view0).getScrollY();
            }

            @Override  // com.nineoldandroids.util.Property
            public Object get(Object object0) {
            }

            @Override  // com.nineoldandroids.util.IntProperty
            public void setValue(Object object0, int v) {
            }
        };
        PreHoneycombCompat.ixO = new FloatProperty("x") {
            public void Wwwwwwwwwwwwwww(View view0, float f) {
            }

            @Override  // com.nineoldandroids.util.Property
            public Object get(Object object0) {
                return this.m(((View)object0));
            }

            public Float m(View view0) {
            }

            @Override  // com.nineoldandroids.util.FloatProperty
            public void setValue(Object object0, float f) {
            }
        };
        PreHoneycombCompat.ixP = new FloatProperty("y") {
            public void Wwwwwwwwwwwwwww(View view0, float f) {
            }

            @Override  // com.nineoldandroids.util.Property
            public Object get(Object object0) {
                return this.m(((View)object0));
            }

            public Float m(View view0) {
            }

            @Override  // com.nineoldandroids.util.FloatProperty
            public void setValue(Object object0, float f) {
            }
        };
    }
}

