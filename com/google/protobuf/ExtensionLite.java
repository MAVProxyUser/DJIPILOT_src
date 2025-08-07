package com.google.protobuf;

public abstract class ExtensionLite {
    public abstract Object getDefaultValue();

    public abstract FieldType getLiteType();

    public abstract MessageLite getMessageDefaultInstance();

    public abstract int getNumber();

    boolean isLite() {
    }

    public abstract boolean isRepeated();
}

