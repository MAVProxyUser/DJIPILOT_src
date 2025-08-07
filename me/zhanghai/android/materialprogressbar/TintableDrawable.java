package me.zhanghai.android.materialprogressbar;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;

public interface TintableDrawable {
    void setTint(int arg1);

    void setTintList(ColorStateList arg1);

    void setTintMode(PorterDuff.Mode arg1);
}

