package com.mikepenz.iconics.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView.BufferType;
import androidx.appcompat.widget.AppCompatTextView;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.iconics.internal.CompoundIconicsDrawables;
import com.mikepenz.iconics.internal.CompoundIconsBundle;
import kotlin.jvm.internal.DefaultConstructorMarker;

public class IconicsTextView extends AppCompatTextView implements CompoundIconicsDrawables {
    private final CompoundIconsBundle iwv;

    public IconicsTextView(Context context0) {
    }

    public IconicsTextView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public IconicsTextView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public IconicsTextView(Context context0, AttributeSet attributeSet0, int v, int v1, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    private final void cEy() {
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public IconicsDrawable getIconicsDrawableBottom() {
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public IconicsDrawable getIconicsDrawableEnd() {
        return this.iwv.cEm();
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public IconicsDrawable getIconicsDrawableStart() {
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public IconicsDrawable getIconicsDrawableTop() {
    }

    public final CompoundIconsBundle getIconsBundle$iconics_views() {
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public void setDrawableForAll(IconicsDrawable iconicsDrawable0) {
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public void setIconicsDrawableBottom(IconicsDrawable iconicsDrawable0) {
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public void setIconicsDrawableEnd(IconicsDrawable iconicsDrawable0) {
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public void setIconicsDrawableStart(IconicsDrawable iconicsDrawable0) {
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public void setIconicsDrawableTop(IconicsDrawable iconicsDrawable0) {
    }

    @Override  // android.widget.TextView
    public void setText(CharSequence charSequence0, TextView.BufferType textView$BufferType0) {
    }
}

