package com.google.firebase.components;

import java.util.Set;

public final class Component {
    public static class Builder {
        private final Set dependencies;
        private ComponentFactory factory;
        private int instantiation;
        private final Set providedInterfaces;
        private Set publishedEvents;
        private int type;

        private Builder(Class class0, Class[] arr_class) {
        }

        Builder(Class class0, Class[] arr_class, com.google.firebase.components.Component.1 component$10) {
        }

        static Builder access$100(Builder component$Builder0) {
        }

        public Builder add(Dependency dependency0) {
        }

        public Builder alwaysEager() {
        }

        public Component build() {
        }

        public Builder eagerInDefaultApp() {
        }

        public Builder factory(ComponentFactory componentFactory0) {
        }

        private Builder intoSet() {
        }

        public Builder publishes(Class class0) {
        }

        private Builder setInstantiation(int v) {
        }

        private void validateInterface(Class class0) {
        }
    }

    private final Set dependencies;
    private final ComponentFactory factory;
    private final int instantiation;
    private final Set providedInterfaces;
    private final Set publishedEvents;
    private final int type;

    private Component(Set set0, Set set1, int v, int v1, ComponentFactory componentFactory0, Set set2) {
    }

    Component(Set set0, Set set1, int v, int v1, ComponentFactory componentFactory0, Set set2, com.google.firebase.components.Component.1 component$10) {
    }

    public static Builder builder(Class class0) {
    }

    public static Builder builder(Class class0, Class[] arr_class) {
    }

    public Set getDependencies() {
    }

    public ComponentFactory getFactory() {
    }

    public Set getProvidedInterfaces() {
    }

    public Set getPublishedEvents() {
        return this.publishedEvents;
    }

    public static Component intoSet(Object object0, Class class0) {
    }

    public static Builder intoSetBuilder(Class class0) {
    }

    public boolean isAlwaysEager() {
        return this.instantiation == 1;
    }

    public boolean isEagerInDefaultApp() {
    }

    public boolean isLazy() {
    }

    public boolean isValue() {
    }

    static Object lambda$intoSet$2(Object object0, ComponentContainer componentContainer0) {
    }

    static Object lambda$of$0(Object object0, ComponentContainer componentContainer0) {
        return object0;
    }

    static Object lambda$of$1(Object object0, ComponentContainer componentContainer0) {
    }

    public static Component of(Class class0, Object object0) {
    }

    @SafeVarargs
    public static Component of(Object object0, Class class0, Class[] arr_class) {
        return Component.builder(class0, arr_class).factory(Component..Lambda.2.lambdaFactory$(object0)).build();
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.components.Component.1 {
    }

}

