package dji.publics.widget.djiviewpager;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager.LayoutParams;
import androidx.viewpager.widget.ViewPager;
import com.nineoldandroids.view.ViewHelper;
import java.util.HashMap;

public class DJIViewPager extends ViewPager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class State extends Enum {
        public static final enum State lBB;
        public static final enum State lBC;
        public static final enum State lBD;
        private static final State[] lBE;

        static {
        }

        private State(String s, int v) {
            super(s, v);
        }

        public static State valueOf(String s) {
        }

        public static State[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TransitionEffect extends Enum {
        public static final enum TransitionEffect Accordion;
        public static final enum TransitionEffect CubeIn;
        public static final enum TransitionEffect CubeOut;
        public static final enum TransitionEffect FlipHorizontal;
        public static final enum TransitionEffect FlipVertical;
        public static final enum TransitionEffect RotateDown;
        public static final enum TransitionEffect RotateUp;
        public static final enum TransitionEffect Stack;
        public static final enum TransitionEffect Standard;
        public static final enum TransitionEffect Tablet;
        public static final enum TransitionEffect ZoomIn;
        public static final enum TransitionEffect ZoomOut;
        private static final TransitionEffect[] lBF;

        static {
        }

        private TransitionEffect(String s, int v) {
            super(s, v);
        }

        public static TransitionEffect valueOf(String s) {
        }

        public static TransitionEffect[] values() {
            return (TransitionEffect[])TransitionEffect.lBF.clone();
        }
    }

    public static final String TAG;
    private boolean hVc;
    private boolean hVd;
    public static int hVe;
    private HashMap hVg;
    private static final float hVh;
    private static final float hVi;
    private static final float hVj;
    private static final boolean hVk;
    private int hVm;
    private View hVn;
    private View hVo;
    private float hVp;
    private float hVq;
    private Camera hVr;
    private float[] hVs;
    private TransitionEffect lBx;
    private int lBy;
    private State lBz;
    private Matrix mMatrix;
    private float mScale;
    private boolean oQ;

    static {
    }

    public DJIViewPager(Context context0) {
    }

    public DJIViewPager(Context context0, AttributeSet attributeSet0) {
    }

    public View Au(int v) {
        Object object0 = this.hVg.get(Integer.valueOf(v));
        if(object0 == null) {
            return null;
        }
        PagerAdapter pagerAdapter0 = this.getAdapter();
        for(int v1 = 0; v1 < this.getChildCount(); ++v1) {
            View view0 = this.getChildAt(v1);
            if(pagerAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, object0)) {
                return view0;
            }
        }
        return null;
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(View view0, boolean z) {
    }

    protected void Wwwwww(int v, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(View view0, String s) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f, boolean z) {
    }

    protected float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v, int v1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f, int v) {
        if(this.lBz != State.lBB) {
            if(view1 != null) {
                this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(view1, true);
                this.mScale = f * 0.5f + 0.5f;
                this.hVq = (float)(-this.getWidth() - this.getPageMargin() + v);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwwwww(view1, this.mScale);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwwww(view1, this.mScale);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view1, this.hVq);
            }
            if(view0 != null) {
                view0.bringToFront();
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f) {
        if(this.lBz != State.lBB) {
            if(view0 != null) {
                this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(view0, true);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwww(view0, ((float)view0.getMeasuredWidth()));
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwww(view0, 0.0f);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwwwww(view0, 1.0f - f);
            }
            if(view1 != null) {
                this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(view1, true);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwww(view1, 0.0f);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwww(view1, 0.0f);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwwwww(view1, f);
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f, boolean z) {
        if(this.lBz != State.lBB) {
            if(view0 != null) {
                this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(view0, true);
                float f1 = (1.0f - f) * 0.5f;
                this.mScale = z ? f1 + 0.5f : 1.5f - f1;
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwww(view0, ((float)view0.getMeasuredWidth()) * 0.5f);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwww(view0, ((float)view0.getMeasuredHeight()) * 0.5f);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwwwww(view0, this.mScale);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwwww(view0, this.mScale);
            }
            if(view1 != null) {
                this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(view1, true);
                this.mScale = z ? f * 0.5f + 0.5f : 1.5f - f * 0.5f;
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwww(view1, ((float)view1.getMeasuredWidth()) * 0.5f);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwww(view1, ((float)view1.getMeasuredHeight()) * 0.5f);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwwwww(view1, this.mScale);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwwww(view1, this.mScale);
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, LayoutParams viewPager$LayoutParams0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f) {
        if(this.lBz != State.lBB) {
            if(view0 != null) {
                this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(view0, true);
                this.hVp = 30.0f * f;
                this.hVq = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVp, view0.getMeasuredWidth(), view0.getMeasuredHeight());
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwww(view0, ((float)(view0.getMeasuredWidth() / 2)));
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwww(view0, ((float)(view0.getMeasuredHeight() / 2)));
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, this.hVq);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwwwwww(view0, this.hVp);
            }
            if(view1 != null) {
                this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(view1, true);
                this.hVp = (1.0f - f) * -30.0f;
                this.hVq = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVp, view1.getMeasuredWidth(), view1.getMeasuredHeight());
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwww(view1, ((float)view1.getMeasuredWidth()) * 0.5f);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwww(view1, ((float)view1.getMeasuredHeight()) * 0.5f);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view1, this.hVq);
                ViewHelper.Wwwwwwwwwwwwwwwwwwwwwwwwww(view1, this.hVp);
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, LayoutParams viewPager$LayoutParams0) {
    }

    private boolean aK(float f) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, int v1) {
    }

    private View bR(View view0) {
        if((this.hVd) && !(view0 instanceof OutlineContainer)) {
            View view1 = new OutlineContainer(this.getContext());
            ((OutlineContainer)view1).setLayoutParams(this.generateDefaultLayoutParams());
            view0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            ((OutlineContainer)view1).addView(view0);
            return view1;
        }
        return view0;
    }

    private void cnF() {
    }

    private void cnG() {
    }

    public boolean getFadeEnabled() {
        return this.hVc;
    }

    @Override  // androidx.viewpager.widget.ViewPager
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // androidx.viewpager.widget.ViewPager
    public void onPageScrolled(int v, float f, int v1) {
        if(this.lBz == State.lBB && ((f > 0.0f))) {
            this.hVm = this.getCurrentItem();
            this.lBz = v == this.hVm ? State.lBD : State.lBC;
        }
        int v2 = v == this.hVm ? 1 : 0;
        if(this.lBz == State.lBD && v2 == 0) {
            this.lBz = State.lBC;
        }
        else if(this.lBz == State.lBC && v2 != 0) {
            this.lBz = State.lBD;
        }
        float f1 = this.aK(f) ? 0.0f : f;
        this.hVn = this.Au(v);
        this.hVo = this.Au(v + 1);
        if(this.hVc) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVn, this.hVo, f1);
        }
        if(this.hVd) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVn, this.hVo);
        }
        switch(dji.publics.widget.djiviewpager.DJIViewPager.1.lBA[this.lBx.ordinal()]) {
            case 1: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVn, this.hVo, f1, v1);
                break;
            }
            case 2: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVn, this.hVo, f1, false);
                break;
            }
            case 4: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVn, this.hVo, f1);
                break;
            }
            case 5: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVn, this.hVo, f1, true);
                break;
            }
            case 6: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVn, this.hVo, f1, false);
                break;
            }
            case 7: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVn, this.hVo, f, v1);
                break;
            }
            case 8: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVn, this.hVo, f1, v1);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVn, this.hVo, f1, v1);
                break;
            }
            case 9: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVn, this.hVo, f1, true);
                break;
            }
            case 10: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVn, this.hVo, f1, true);
                break;
            }
            case 11: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVn, this.hVo, f1, false);
                break;
            }
            case 12: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVn, this.hVo, f1);
            }
        }
        super.onPageScrolled(v, f, v1);
        if(f1 == 0.0f) {
            this.cnG();
            this.lBz = State.lBB;
        }
    }

    public void setFadeEnabled(boolean z) {
    }

    public void setOutlineColor(int v) {
    }

    public void setOutlineEnabled(boolean z) {
    }

    public void setPagingEnabled(boolean z) {
    }

    public void setTransitionEffect(TransitionEffect dJIViewPager$TransitionEffect0) {
    }

    class dji.publics.widget.djiviewpager.DJIViewPager.1 {
        static final int[] lBA;

        static {
            dji.publics.widget.djiviewpager.DJIViewPager.1.lBA = new int[TransitionEffect.values().length];
            try {
                dji.publics.widget.djiviewpager.DJIViewPager.1.lBA[TransitionEffect.Stack.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.publics.widget.djiviewpager.DJIViewPager.1.lBA[TransitionEffect.ZoomOut.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.publics.widget.djiviewpager.DJIViewPager.1.lBA[TransitionEffect.Standard.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.publics.widget.djiviewpager.DJIViewPager.1.lBA[TransitionEffect.Tablet.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.publics.widget.djiviewpager.DJIViewPager.1.lBA[TransitionEffect.CubeIn.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.publics.widget.djiviewpager.DJIViewPager.1.lBA[TransitionEffect.CubeOut.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.publics.widget.djiviewpager.DJIViewPager.1.lBA[TransitionEffect.FlipVertical.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.publics.widget.djiviewpager.DJIViewPager.1.lBA[TransitionEffect.FlipHorizontal.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.publics.widget.djiviewpager.DJIViewPager.1.lBA[TransitionEffect.ZoomIn.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.publics.widget.djiviewpager.DJIViewPager.1.lBA[TransitionEffect.RotateUp.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.publics.widget.djiviewpager.DJIViewPager.1.lBA[TransitionEffect.RotateDown.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.publics.widget.djiviewpager.DJIViewPager.1.lBA[TransitionEffect.Accordion.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

