package androidx.appcompat.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode.Callback;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.core.graphics.drawable.DrawableCompat;

public class SwitchCompat extends CompoundButton {
    private static final int[] CHECKED_STATE_SET;
    private int mMinFlingVelocity;
    private final Rect mTempRect;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private static final int nB;
    private static final int nC;
    private static final int nD;
    private static final int sA;
    private static final int sB;
    private static final int sD;
    private static final String sE;
    private static final Property sF;
    private Drawable sG;
    private ColorStateList sH;
    private PorterDuff.Mode sI;
    private boolean sJ;
    private boolean sK;
    private Drawable sL;
    private ColorStateList sM;
    private PorterDuff.Mode sN;
    private boolean sO;
    private boolean sP;
    private int sQ;
    private int sS;
    private int sT;
    private boolean sU;
    private CharSequence sV;
    private CharSequence sW;
    private static final int sz;
    private boolean ta;
    private int tb;
    private float td;
    private float te;
    float tf;
    private int tg;
    private int th;
    private int ti;
    private int tj;
    private int tk;
    private int tl;
    private int tm;
    private final TextPaint tn;
    private ColorStateList tp;
    private Layout tq;
    private Layout tr;
    private TransformationMethod ts;
    ObjectAnimator tt;

    static {
    }

    public SwitchCompat(Context context0) {
    }

    public SwitchCompat(Context context0, AttributeSet attributeSet0) {
    }

    public SwitchCompat(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkkkkkkkkkkkkkk(boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(int v, int v1) {
    }

    private Layout Wwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1) {
    }

    private static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    private void as() {
        if(this.sL != null && ((this.sO) || (this.sP))) {
            this.sL = this.sL.mutate();
            if(this.sO) {
                DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.sL, this.sM);
            }
            if(this.sP) {
                DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.sL, this.sN);
            }
            if(this.sL.isStateful()) {
                this.sL.setState(this.getDrawableState());
            }
        }
    }

    private void at() {
    }

    private void au() {
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
    }

    @Override  // android.widget.CompoundButton
    public void drawableHotspotChanged(float f, float f1) {
    }

    @Override  // android.widget.CompoundButton
    protected void drawableStateChanged() {
    }

    @Override  // android.widget.CompoundButton
    public int getCompoundPaddingLeft() {
        if(!ViewUtils.isLayoutRtl(this)) {
            return super.getCompoundPaddingLeft();
        }
        int v = super.getCompoundPaddingLeft() + this.tg;
        return TextUtils.isEmpty(this.getText()) ? v : v + this.sT;
    }

    @Override  // android.widget.CompoundButton
    public int getCompoundPaddingRight() {
    }

    public boolean getShowText() {
    }

    public boolean getSplitTrack() {
    }

    public int getSwitchMinWidth() {
        return this.sS;
    }

    public int getSwitchPadding() {
        return this.sT;
    }

    private boolean getTargetCheckedState() {
        return this.tf > 0.5f;
    }

    public CharSequence getTextOff() {
    }

    public CharSequence getTextOn() {
    }

    public Drawable getThumbDrawable() {
    }

    private int getThumbOffset() {
        return ViewUtils.isLayoutRtl(this) ? ((int)((1.0f - this.tf) * ((float)this.getThumbScrollRange()) + 0.5f)) : ((int)(this.tf * ((float)this.getThumbScrollRange()) + 0.5f));
    }

    private int getThumbScrollRange() {
        Drawable drawable0 = this.sL;
        if(drawable0 != null) {
            Rect rect0 = this.mTempRect;
            drawable0.getPadding(rect0);
            Drawable drawable1 = this.sG;
            if(drawable1 != null) {
                Rect rect1 = DrawableUtils.Wwwwwwwwwwwwwwwwwwwww(drawable1);
                return this.tg - this.ti - rect0.left - rect0.right - rect1.left - rect1.right;
            }
            return this.tg - this.ti - rect0.left - rect0.right - DrawableUtils.oz.left - DrawableUtils.oz.right;
        }
        return 0;
    }

    public int getThumbTextPadding() {
    }

    public ColorStateList getThumbTintList() {
    }

    public PorterDuff.Mode getThumbTintMode() {
    }

    public Drawable getTrackDrawable() {
        return this.sL;
    }

    public ColorStateList getTrackTintList() {
    }

    public PorterDuff.Mode getTrackTintMode() {
    }

    @Override  // android.widget.CompoundButton
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable0 = this.sG;
        if(drawable0 != null) {
            drawable0.jumpToCurrentState();
        }
        Drawable drawable1 = this.sL;
        if(drawable1 != null) {
            drawable1.jumpToCurrentState();
        }
        if(this.tt != null && (this.tt.isStarted())) {
            this.tt.end();
            this.tt = null;
        }
    }

    @Override  // android.widget.CompoundButton
    protected int[] onCreateDrawableState(int v) {
    }

    @Override  // android.widget.CompoundButton
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        super.onInitializeAccessibilityEvent(accessibilityEvent0);
        accessibilityEvent0.setClassName("android.widget.Switch");
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
    }

    @Override  // android.widget.TextView
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.TextView
    public void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
    }

    @Override  // android.widget.TextView
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.widget.CompoundButton
    public void setChecked(boolean z) {
    }

    @Override  // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback actionMode$Callback0) {
    }

    public void setShowText(boolean z) {
    }

    public void setSplitTrack(boolean z) {
        this.sU = z;
        this.invalidate();
    }

    public void setSwitchMinWidth(int v) {
        this.sS = v;
        this.requestLayout();
    }

    public void setSwitchPadding(int v) {
    }

    public void setSwitchTextAppearance(Context context0, int v) {
    }

    public void setSwitchTypeface(Typeface typeface0) {
    }

    public void setSwitchTypeface(Typeface typeface0, int v) {
    }

    public void setTextOff(CharSequence charSequence0) {
    }

    public void setTextOn(CharSequence charSequence0) {
    }

    public void setThumbDrawable(Drawable drawable0) {
    }

    void setThumbPosition(float f) {
        this.tf = f;
        this.invalidate();
    }

    public void setThumbResource(int v) {
    }

    public void setThumbTextPadding(int v) {
    }

    public void setThumbTintList(ColorStateList colorStateList0) {
        this.sH = colorStateList0;
        this.sJ = true;
        this.at();
    }

    public void setThumbTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    public void setTrackDrawable(Drawable drawable0) {
    }

    public void setTrackResource(int v) {
    }

    public void setTrackTintList(ColorStateList colorStateList0) {
    }

    public void setTrackTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // android.widget.CompoundButton
    public void toggle() {
    }

    @Override  // android.widget.CompoundButton
    protected boolean verifyDrawable(Drawable drawable0) {
    }

    final class androidx.appcompat.widget.SwitchCompat.1 extends Property {
        androidx.appcompat.widget.SwitchCompat.1(Class class0, String s) {
        }

        public Float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitchCompat switchCompat0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitchCompat switchCompat0, Float float0) {
        }

        @Override  // android.util.Property
        public Object get(Object object0) {
        }

        @Override  // android.util.Property
        public void set(Object object0, Object object1) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((SwitchCompat)object0), ((Float)object1));
        }
    }

}

