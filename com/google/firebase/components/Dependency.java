package com.google.firebase.components;

public final class Dependency {
    private final Class anInterface;
    private final int injection;
    private final int type;

    private Dependency(Class class0, int v, int v1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Class getInterface() {
    }

    @Override
    public int hashCode() {
        return ((this.anInterface.hashCode() ^ 1000003) * 1000003 ^ this.type) * 1000003 ^ this.injection;
    }

    public boolean isDirectInjection() {
    }

    public boolean isRequired() {
    }

    public boolean isSet() {
    }

    public static Dependency optional(Class class0) {
        return new Dependency(class0, 0, 0);
    }

    public static Dependency optionalProvider(Class class0) {
        return new Dependency(class0, 0, 1);
    }

    public static Dependency required(Class class0) {
    }

    public static Dependency requiredProvider(Class class0) {
    }

    public static Dependency setOf(Class class0) {
    }

    public static Dependency setOfProvider(Class class0) {
        return new Dependency(class0, 2, 1);
    }

    @Override
    public String toString() {
    }
}

