package org.greenrobot.greendao.annotation;

public @interface JoinEntity {
    Class entity();

    String sourceProperty();

    String targetProperty();
}

