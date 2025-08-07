package com.google.firebase.components;

import com.google.firebase.inject.Provider;

public class Lazy implements Provider {
    private static final Object UNINITIALIZED;
    private volatile Object instance;
    private volatile Provider provider;

    static {
    }

    public Lazy(Provider provider0) {
    }

    Lazy(Object object0) {
    }

    @Override  // com.google.firebase.inject.Provider
    public Object get() {
    }

    boolean isInitialized() {
    }
}

