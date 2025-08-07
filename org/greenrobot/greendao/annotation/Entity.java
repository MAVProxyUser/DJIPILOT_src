package org.greenrobot.greendao.annotation;

public @interface Entity {
    boolean active();

    boolean createInDb();

    boolean generateConstructors();

    boolean generateGettersSetters();

    Index[] indexes();

    String nameInDb();

    Class protobuf();

    String schema();
}

