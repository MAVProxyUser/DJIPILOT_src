package com.google.firebase.components;

final class Component..Lambda.3 implements ComponentFactory {
    private final Object arg$1;

    private Component..Lambda.3(Object object0) {
        this.arg$1 = object0;
    }

    @Override  // com.google.firebase.components.ComponentFactory
    public Object create(ComponentContainer componentContainer0) {
        return Component.lambda$intoSet$2(this.arg$1, componentContainer0);
    }

    public static ComponentFactory lambdaFactory$(Object object0) {
    }
}

