package org.jetbrains.annotations;

public @interface Contract {
    String mutates();

    boolean pure();

    String value();
}

