package org.greenrobot.eventbus;

public @interface Subscribe {
    int priority();

    boolean sticky();

    ThreadMode threadMode();
}

