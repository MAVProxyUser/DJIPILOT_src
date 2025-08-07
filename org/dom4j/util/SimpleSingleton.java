package org.dom4j.util;

public class SimpleSingleton implements SingletonStrategy {
    private String singletonClassName;
    private Object singletonInstance;

    public SimpleSingleton() {
        this.singletonClassName = null;
        this.singletonInstance = null;
    }

    @Override  // org.dom4j.util.SingletonStrategy
    public Object instance() {
    }

    @Override  // org.dom4j.util.SingletonStrategy
    public void reset() {
        if(this.singletonClassName != null) {
            try {
                String s = this.singletonClassName;
                this.singletonInstance = Thread.currentThread().getContextClassLoader().loadClass(s).newInstance();
            }
            catch(Exception unused_ex) {
                try {
                    this.singletonInstance = Class.forName(this.singletonClassName).newInstance();
                }
                catch(Exception unused_ex) {
                }
            }
            return;
        }
    }

    @Override  // org.dom4j.util.SingletonStrategy
    public void setSingletonClassName(String s) {
    }
}

