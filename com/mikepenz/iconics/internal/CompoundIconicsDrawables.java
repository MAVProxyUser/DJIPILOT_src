package com.mikepenz.iconics.internal;

import com.mikepenz.iconics.IconicsDrawable;

public interface CompoundIconicsDrawables {
    IconicsDrawable getIconicsDrawableBottom();

    IconicsDrawable getIconicsDrawableEnd();

    IconicsDrawable getIconicsDrawableStart();

    IconicsDrawable getIconicsDrawableTop();

    void setDrawableForAll(IconicsDrawable arg1);

    void setIconicsDrawableBottom(IconicsDrawable arg1);

    void setIconicsDrawableEnd(IconicsDrawable arg1);

    void setIconicsDrawableStart(IconicsDrawable arg1);

    void setIconicsDrawableTop(IconicsDrawable arg1);
}

