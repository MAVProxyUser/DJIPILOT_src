package org.greenrobot.greendao.annotation;

public @interface ToMany {
    JoinProperty[] joinProperties();

    String referencedJoinProperty();
}

