package org.intellij.lang.annotations;

public @interface MagicConstant {
    long[] flags();

    Class flagsFromClass();

    long[] intValues();

    String[] stringValues();

    Class valuesFromClass();
}

