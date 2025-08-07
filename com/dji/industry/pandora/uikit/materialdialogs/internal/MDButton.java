package com.dji.industry.pandora.uikit.materialdialogs.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.materialdialogs.GravityEnum;
import com.dji.industry.pandora.uikit.materialdialogs.util.DialogUtils;

public class MDButton extends TextView {
    private int clA;
    private Drawable clB;
    private Drawable clC;
    private boolean cly;
    private GravityEnum clz;

    public MDButton(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.cly = false;
        this.init(context0);
    }

    public MDButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
        if(this.cly != z || (z1)) {
            this.setGravity((z ? this.clz.getGravityInt() | 16 : 17));
            if(Build.VERSION.SDK_INT >= 17) {
                this.setTextAlignment((z ? this.clz.getTextAlignment() : 4));
            }
            DialogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, (z ? this.clB : this.clC));
            if(z) {
                this.setPadding(this.clA, this.getPaddingTop(), this.clA, this.getPaddingBottom());
            }
            this.cly = z;
        }
    }

    private void init(Context context0) {
    }

    public void setAllCapsCompat(boolean z) {
    }

    public void setDefaultSelector(Drawable drawable0) {
    }

    public void setStackedGravity(GravityEnum gravityEnum0) {
        this.clz = gravityEnum0;
    }

    public void setStackedSelector(Drawable drawable0) {
    }
}

