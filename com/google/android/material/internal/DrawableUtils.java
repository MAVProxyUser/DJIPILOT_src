package com.google.android.material.internal;

import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.DrawableContainer;
import java.lang.reflect.Method;

public class DrawableUtils {
    private static final String LOG_TAG;
    private static Method setConstantStateMethod;
    private static boolean setConstantStateMethodFetched;

    public static boolean setContainerConstantState(DrawableContainer drawableContainer0, Drawable.ConstantState drawable$ConstantState0) {
        return DrawableUtils.setContainerConstantStateV9(drawableContainer0, drawable$ConstantState0);
    }

    private static boolean setContainerConstantStateV9(DrawableContainer drawableContainer0, Drawable.ConstantState drawable$ConstantState0) {
    }
}

