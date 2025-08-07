package org.greenrobot.greendao.annotation;

public @interface Index {
    String name();

    boolean unique();

    String value();
}

