package com.mikepenz.iconics.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView.BufferType;
import androidx.core.widget.CompoundButtonCompat;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.iconics.animation.IconicsAnimationExtensionsKt;
import com.mikepenz.iconics.internal.CheckableIconBundle;
import com.mikepenz.iconics.internal.IconicsViewsAttrsApplier;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public class IconicsCompoundButton extends CompoundButton {
    private final CheckableIconBundle iwC;

    public IconicsCompoundButton(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public IconicsCompoundButton(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public IconicsCompoundButton(Context context0, AttributeSet attributeSet0, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "context");
        super(context0, attributeSet0, v);
        this.iwC = new CheckableIconBundle();
        this.iwC.ci(context0);
        IconicsViewsAttrsApplier.ivG.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0, this.iwC);
        boolean z = IconicsViewsAttrsApplier.ivG.Wwwwwwwwwwwwwwwwwww(context0, attributeSet0);
        this.iwC.oO(z);
        IconicsAnimationExtensionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, new IconicsDrawable[]{this.iwC.getCheckedIcon(), this.iwC.getUncheckedIcon()});
        this.setButtonDrawable(this.iwC.cj(context0));
        Drawable drawable0 = CompoundButtonCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        if(drawable0 != null) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(drawable0, "it");
            this.setMinWidth(drawable0.getMinimumWidth());
            this.setMinHeight(drawable0.getMinimumHeight());
        }
    }

    public IconicsCompoundButton(Context context0, AttributeSet attributeSet0, int v, int v1, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    @Override  // android.widget.CompoundButton
    public CharSequence getAccessibilityClassName() {
    }

    public final IconicsDrawable getCheckedIcon() {
    }

    public final IconicsDrawable getUncheckedIcon() {
    }

    public final void setCheckedIcon(IconicsDrawable iconicsDrawable0) {
    }

    @Override  // android.widget.TextView
    public void setText(CharSequence charSequence0, TextView.BufferType textView$BufferType0) {
    }

    public final void setUncheckedIcon(IconicsDrawable iconicsDrawable0) {
    }
}

