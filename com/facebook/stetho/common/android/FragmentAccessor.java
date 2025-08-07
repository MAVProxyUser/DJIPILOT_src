package com.facebook.stetho.common.android;

import android.content.res.Resources;
import android.view.View;
import javax.annotation.Nullable;

public interface FragmentAccessor {
    public static final int NO_ID;

    Object getChildFragmentManager(Object arg1);

    @Nullable
    Object getFragmentManager(Object arg1);

    int getId(Object arg1);

    Resources getResources(Object arg1);

    String getTag(Object arg1);

    @Nullable
    View getView(Object arg1);
}

