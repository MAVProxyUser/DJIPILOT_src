package com.mikepenz.iconics.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView.BufferType;
import androidx.appcompat.widget.AppCompatButton;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.iconics.animation.IconicsAnimationExtensionsKt;
import com.mikepenz.iconics.internal.CompoundIconicsDrawables;
import com.mikepenz.iconics.internal.CompoundIconsBundle;
import kotlin.jvm.internal.DefaultConstructorMarker;

public class IconicsButton extends AppCompatButton implements CompoundIconicsDrawables {
    private final CompoundIconsBundle iwv;

    public IconicsButton(Context context0) {
    }

    public IconicsButton(Context context0, AttributeSet attributeSet0) {
    }

    public IconicsButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    public IconicsButton(Context context0, AttributeSet attributeSet0, int v, int v1, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    private final void cEy() {
        this.iwv.Wwwwwwwwwww(this);
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public IconicsDrawable getIconicsDrawableBottom() {
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public IconicsDrawable getIconicsDrawableEnd() {
        return this.iwv.cEk();
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public IconicsDrawable getIconicsDrawableStart() {
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public IconicsDrawable getIconicsDrawableTop() {
        return this.iwv.cEk();
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public void setDrawableForAll(IconicsDrawable iconicsDrawable0) {
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public void setIconicsDrawableBottom(IconicsDrawable iconicsDrawable0) {
        IconicsDrawable iconicsDrawable1 = IconicsAnimationExtensionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, iconicsDrawable0);
        this.iwv.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1);
        this.cEy();
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public void setIconicsDrawableEnd(IconicsDrawable iconicsDrawable0) {
        IconicsDrawable iconicsDrawable1 = IconicsAnimationExtensionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, iconicsDrawable0);
        this.iwv.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1);
        this.cEy();
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public void setIconicsDrawableStart(IconicsDrawable iconicsDrawable0) {
        IconicsDrawable iconicsDrawable1 = IconicsAnimationExtensionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, iconicsDrawable0);
        this.iwv.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1);
        this.cEy();
    }

    @Override  // com.mikepenz.iconics.internal.CompoundIconicsDrawables
    public void setIconicsDrawableTop(IconicsDrawable iconicsDrawable0) {
        IconicsDrawable iconicsDrawable1 = IconicsAnimationExtensionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, iconicsDrawable0);
        this.iwv.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1);
        this.cEy();
    }

    @Override  // android.widget.TextView
    public void setText(CharSequence charSequence0, TextView.BufferType textView$BufferType0) {
    }
}

