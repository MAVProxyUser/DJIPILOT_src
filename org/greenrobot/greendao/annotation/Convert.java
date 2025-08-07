package org.greenrobot.greendao.annotation;

public @interface Convert {
    Class columnType();

    Class converter();
}

