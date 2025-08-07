package com.google.android.gms.internal.base;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

public final class zae extends Drawable implements Drawable.Callback {
    private int mAlpha;
    private int mFrom;
    private boolean zamz;
    private int zanh;
    private long zani;
    private int zanj;
    private int zank;
    private int zanl;
    private boolean zanm;
    private zai zann;
    private Drawable zano;
    private Drawable zanp;
    private boolean zanq;
    private boolean zanr;
    private boolean zans;
    private int zant;

    public zae(Drawable drawable0, Drawable drawable1) {
        this(null);
        if(drawable0 == null) {
            drawable0 = zag.zacg();
        }
        this.zano = drawable0;
        drawable0.setCallback(this);
        zai zai0 = this.zann;
        int v = zai0.zanw;
        zai0.zanw = drawable0.getChangingConfigurations() | v;
        if(drawable1 == null) {
            drawable1 = zag.zacg();
        }
        this.zanp = drawable1;
        drawable1.setCallback(this);
        zai zai1 = this.zann;
        int v1 = zai1.zanw;
        zai1.zanw = drawable1.getChangingConfigurations() | v1;
    }

    zae(zai zai0) {
    }

    private final boolean canConstantState() {
    }

    @Override  // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas0) {
        int v = 1;
        switch(this.zanh) {
            case 1: {
                this.zani = SystemClock.uptimeMillis();
                this.zanh = 2;
                v = 0;
                break;
            }
            case 2: {
                if(this.zani >= 0L) {
                    float f = ((float)(SystemClock.uptimeMillis() - this.zani)) / ((float)this.zanl);
                    if(f < 1.0f) {
                        v = 0;
                    }
                    if(v != 0) {
                        this.zanh = 0;
                    }
                    this.mAlpha = (int)(((float)this.zanj) * Math.min(f, 1.0f) + 0.0f);
                }
            }
        }
        int v1 = this.mAlpha;
        boolean z = this.zamz;
        Drawable drawable0 = this.zano;
        Drawable drawable1 = this.zanp;
        if(v != 0) {
            if(!z || v1 == 0) {
                drawable0.draw(canvas0);
            }
            int v2 = this.zank;
            if(v1 == v2) {
                drawable1.setAlpha(v2);
                drawable1.draw(canvas0);
            }
            return;
        }
        if(z) {
            drawable0.setAlpha(this.zank - v1);
        }
        drawable0.draw(canvas0);
        if(z) {
            drawable0.setAlpha(this.zank);
        }
        if(v1 > 0) {
            drawable1.setAlpha(v1);
            drawable1.draw(canvas0);
            drawable1.setAlpha(this.zank);
        }
        this.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
    }

    @Override  // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
    }

    @Override  // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
    }

    @Override  // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
    }

    @Override  // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if(!this.zans) {
            this.zant = Drawable.resolveOpacity(this.zano.getOpacity(), this.zanp.getOpacity());
            this.zans = true;
        }
        return this.zant;
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public final void invalidateDrawable(Drawable drawable0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public final Drawable mutate() {
    }

    @Override  // android.graphics.drawable.Drawable
    protected final void onBoundsChange(Rect rect0) {
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public final void scheduleDrawable(Drawable drawable0, Runnable runnable0, long v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public final void setAlpha(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter0) {
    }

    public final void startTransition(int v) {
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public final void unscheduleDrawable(Drawable drawable0, Runnable runnable0) {
    }

    public final Drawable zacf() {
        return this.zanp;
    }
}

