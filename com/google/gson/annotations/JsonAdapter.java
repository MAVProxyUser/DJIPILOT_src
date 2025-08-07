package com.google.gson.annotations;

public @interface JsonAdapter {
    boolean nullSafe();

    Class value();
}

