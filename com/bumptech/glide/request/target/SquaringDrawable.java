package com.bumptech.glide.request.target;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;

public class SquaringDrawable extends GlideDrawable {
    static class State extends Drawable.ConstantState {
        private final int bBA;
        private final Drawable.ConstantState bBz;

        State(Drawable.ConstantState drawable$ConstantState0, int v) {
        }

        State(State squaringDrawable$State0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State squaringDrawable$State0) {
        }

        static Drawable.ConstantState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State squaringDrawable$State0) {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public int getChangingConfigurations() {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable() {
            return this.newDrawable(null);
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable(Resources resources0) {
        }
    }

    private GlideDrawable bBx;
    private State bBy;
    private boolean byl;

    public SquaringDrawable(GlideDrawable glideDrawable0, int v) {
    }

    SquaringDrawable(State squaringDrawable$State0, GlideDrawable glideDrawable0, Resources resources0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void clearColorFilter() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    @Override  // com.bumptech.glide.load.resource.drawable.GlideDrawable
    public void ec(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.bBx.getAlpha();
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable.Callback getCallback() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void invalidateSelf() {
    }

    @Override  // com.bumptech.glide.load.resource.drawable.GlideDrawable
    public boolean isAnimated() {
    }

    @Override  // android.graphics.drawable.Animatable
    public boolean isRunning() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable mutate() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable0, long v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setBounds(int v, int v1, int v2, int v3) {
        super.setBounds(v, v1, v2, v3);
        this.bBx.setBounds(v, v1, v2, v3);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setBounds(Rect rect0) {
        super.setBounds(rect0);
        this.bBx.setBounds(rect0);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(int v, PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z1) {
    }

    @Override  // android.graphics.drawable.Animatable
    public void start() {
    }

    @Override  // android.graphics.drawable.Animatable
    public void stop() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable0) {
    }
}

