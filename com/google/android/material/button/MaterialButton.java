package com.google.android.material.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatButton;

public class MaterialButton extends AppCompatButton {
    public @interface IconGravity {
    }

    public static final int ICON_GRAVITY_START;
    public static final int ICON_GRAVITY_TEXT_START;
    private static final String LOG_TAG;
    private Drawable icon;
    private int iconGravity;
    private int iconLeft;
    private int iconPadding;
    private int iconSize;
    private ColorStateList iconTint;
    private PorterDuff.Mode iconTintMode;
    private final MaterialButtonHelper materialButtonHelper;

    public MaterialButton(Context context0) {
    }

    public MaterialButton(Context context0, AttributeSet attributeSet0) {
    }

    public MaterialButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View
    public ColorStateList getBackgroundTintList() {
    }

    @Override  // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
    }

    public int getCornerRadius() {
    }

    public Drawable getIcon() {
    }

    public int getIconGravity() {
    }

    public int getIconPadding() {
    }

    public int getIconSize() {
    }

    public ColorStateList getIconTint() {
    }

    public PorterDuff.Mode getIconTintMode() {
    }

    public ColorStateList getRippleColor() {
    }

    public ColorStateList getStrokeColor() {
    }

    public int getStrokeWidth() {
    }

    @Override  // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
    }

    @Override  // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
    }

    private boolean isLayoutRTL() {
    }

    private boolean isUsingOriginalBackground() {
    }

    @Override  // android.widget.TextView
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // androidx.appcompat.widget.AppCompatButton
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        if(Build.VERSION.SDK_INT == 21) {
            MaterialButtonHelper materialButtonHelper0 = this.materialButtonHelper;
            if(materialButtonHelper0 != null) {
                materialButtonHelper0.updateMaskBounds(v3 - v1, v2 - v);
            }
        }
    }

    @Override  // android.widget.TextView
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    public void setBackground(Drawable drawable0) {
        this.setBackgroundDrawable(drawable0);
    }

    @Override  // android.view.View
    public void setBackgroundColor(int v) {
    }

    @Override  // androidx.appcompat.widget.AppCompatButton
    public void setBackgroundDrawable(Drawable drawable0) {
        if(this.isUsingOriginalBackground()) {
            if(drawable0 != this.getBackground()) {
                Log.i("MaterialButton", "Setting a custom background is not supported.");
                this.materialButtonHelper.setBackgroundOverwritten();
                super.setBackgroundDrawable(drawable0);
                return;
            }
            this.getBackground().setState(drawable0.getState());
            return;
        }
        super.setBackgroundDrawable(drawable0);
    }

    @Override  // androidx.appcompat.widget.AppCompatButton
    public void setBackgroundResource(int v) {
    }

    @Override  // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList0) {
    }

    @Override  // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    public void setCornerRadius(int v) {
    }

    public void setCornerRadiusResource(int v) {
        if(this.isUsingOriginalBackground()) {
            this.setCornerRadius(this.getResources().getDimensionPixelSize(v));
        }
    }

    public void setIcon(Drawable drawable0) {
        if(this.icon != drawable0) {
            this.icon = drawable0;
            this.updateIcon();
        }
    }

    public void setIconGravity(int v) {
    }

    public void setIconPadding(int v) {
    }

    public void setIconResource(int v) {
    }

    public void setIconSize(int v) {
    }

    public void setIconTint(ColorStateList colorStateList0) {
    }

    public void setIconTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    public void setIconTintResource(int v) {
    }

    void setInternalBackground(Drawable drawable0) {
    }

    public void setRippleColor(ColorStateList colorStateList0) {
    }

    public void setRippleColorResource(int v) {
        if(this.isUsingOriginalBackground()) {
            this.setRippleColor(AppCompatResources.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), v));
        }
    }

    public void setStrokeColor(ColorStateList colorStateList0) {
    }

    public void setStrokeColorResource(int v) {
    }

    public void setStrokeWidth(int v) {
    }

    public void setStrokeWidthResource(int v) {
        if(this.isUsingOriginalBackground()) {
            this.setStrokeWidth(this.getResources().getDimensionPixelSize(v));
        }
    }

    @Override  // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList0) {
    }

    @Override  // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    private void updateIcon() {
    }
}

