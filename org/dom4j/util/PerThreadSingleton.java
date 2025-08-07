package org.dom4j.util;

public class PerThreadSingleton implements SingletonStrategy {
    private ThreadLocal perThreadCache;
    private String singletonClassName;

    @Override  // org.dom4j.util.SingletonStrategy
    public Object instance() {
    }

    @Override  // org.dom4j.util.SingletonStrategy
    public void reset() {
        this.perThreadCache = new ThreadLocal();
    }

    @Override  // org.dom4j.util.SingletonStrategy
    public void setSingletonClassName(String s) {
    }
}

