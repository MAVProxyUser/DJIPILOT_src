package com.mikepenz.iconics.view;

import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.widget.Checkable;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.iconics.animation.IconicsAnimationExtensionsKt;
import com.mikepenz.iconics.internal.CheckedCompoundIconicsDrawables;
import com.mikepenz.iconics.internal.CompoundIconsBundle;
import com.mikepenz.iconics.utils.IconicsUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public class IconicsCheckableTextView extends IconicsTextView implements Checkable, CheckedCompoundIconicsDrawables {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }
    }

    public interface OnCheckedChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsCheckableTextView arg1, boolean arg2);
    }

    private static final int[] CHECKED_STATE_SET;
    private OnCheckedChangeListener iwA;
    public static final Companion iwB;
    private final CompoundIconsBundle iww;
    private boolean iwx;
    private boolean iwy;
    private boolean iwz;

    static {
    }

    public IconicsCheckableTextView(Context context0) {
    }

    public IconicsCheckableTextView(Context context0, AttributeSet attributeSet0) {
    }

    public IconicsCheckableTextView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public IconicsCheckableTextView(Context context0, AttributeSet attributeSet0, int v, int v1, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    public static final int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
    }

    private final StateListDrawable cEA() {
        Context context0 = this.getContext();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(context0, "context");
        return IconicsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, this.getIconsBundle$iconics_views().cEl(), this.iww.cEl(), this.iwx);
    }

    private final StateListDrawable cEB() {
    }

    private final StateListDrawable cEC() {
    }

    private final void cEy() {
    }

    private final StateListDrawable cEz() {
    }

    @Override  // android.widget.TextView
    public CharSequence getAccessibilityClassName() {
        String s = IconicsCheckableTextView.class.getName();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(s, "IconicsCheckableTextView::class.java.name");
        return s;
    }

    @Override  // com.mikepenz.iconics.internal.CheckedCompoundIconicsDrawables
    public IconicsDrawable getCheckedIconicsDrawableBottom() {
    }

    @Override  // com.mikepenz.iconics.internal.CheckedCompoundIconicsDrawables
    public IconicsDrawable getCheckedIconicsDrawableEnd() {
    }

    @Override  // com.mikepenz.iconics.internal.CheckedCompoundIconicsDrawables
    public IconicsDrawable getCheckedIconicsDrawableStart() {
    }

    @Override  // com.mikepenz.iconics.internal.CheckedCompoundIconicsDrawables
    public IconicsDrawable getCheckedIconicsDrawableTop() {
        return this.iww.cEl();
    }

    @Override  // android.widget.Checkable
    public boolean isChecked() {
    }

    @Override  // android.widget.TextView
    protected int[] onCreateDrawableState(int v) {
        int[] arr_v = super.onCreateDrawableState(v + 1);
        if(this.iwy) {
            IconicsCheckableTextView.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, IconicsCheckableTextView.CHECKED_STATE_SET);
        }
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, "drawableState");
        return arr_v;
    }

    @Override  // android.view.View
    public boolean performClick() {
    }

    @Override  // android.widget.Checkable
    public void setChecked(boolean z) {
        if(this.iwy != z) {
            this.iwy = z;
            this.refreshDrawableState();
            if(this.iwz) {
                return;
            }
            this.iwz = true;
            OnCheckedChangeListener iconicsCheckableTextView$OnCheckedChangeListener0 = this.iwA;
            if(iconicsCheckableTextView$OnCheckedChangeListener0 != null) {
                iconicsCheckableTextView$OnCheckedChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.iwy);
            }
            this.iwz = false;
        }
    }

    @Override  // com.mikepenz.iconics.internal.CheckedCompoundIconicsDrawables
    public void setCheckedDrawableForAll(IconicsDrawable iconicsDrawable0) {
    }

    @Override  // com.mikepenz.iconics.internal.CheckedCompoundIconicsDrawables
    public void setCheckedIconicsDrawableBottom(IconicsDrawable iconicsDrawable0) {
    }

    @Override  // com.mikepenz.iconics.internal.CheckedCompoundIconicsDrawables
    public void setCheckedIconicsDrawableEnd(IconicsDrawable iconicsDrawable0) {
        IconicsDrawable iconicsDrawable1 = IconicsAnimationExtensionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, iconicsDrawable0);
        this.iww.Wwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1);
        this.cEy();
    }

    @Override  // com.mikepenz.iconics.internal.CheckedCompoundIconicsDrawables
    public void setCheckedIconicsDrawableStart(IconicsDrawable iconicsDrawable0) {
    }

    @Override  // com.mikepenz.iconics.internal.CheckedCompoundIconicsDrawables
    public void setCheckedIconicsDrawableTop(IconicsDrawable iconicsDrawable0) {
    }

    public final void setOnCheckedChangeListener(OnCheckedChangeListener iconicsCheckableTextView$OnCheckedChangeListener0) {
    }

    @Override  // android.widget.Checkable
    public void toggle() {
    }
}

