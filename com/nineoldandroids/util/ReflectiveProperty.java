package com.nineoldandroids.util;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

class ReflectiveProperty extends Property {
    private Method ixQ;
    private Method ixR;
    private static final String iyF;
    private static final String iyG;
    private static final String iyH;
    private Field mField;

    public ReflectiveProperty(Class class0, Class class1, String s) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwww(Class class0, Class class1) {
        if(class1 != class0) {
            return class1.isPrimitive() ? class1 == Float.TYPE && class0 == Float.class || class1 == Integer.TYPE && class0 == Integer.class || class1 == Boolean.TYPE && class0 == Boolean.class || class1 == Long.TYPE && class0 == Long.class || class1 == Double.TYPE && class0 == Double.class || class1 == Short.TYPE && class0 == Short.class || class1 == Byte.TYPE && class0 == Byte.class || class1 == Character.TYPE && class0 == Character.class : false;
        }
        return true;
    }

    @Override  // com.nineoldandroids.util.Property
    public Object get(Object object0) {
    }

    @Override  // com.nineoldandroids.util.Property
    public boolean isReadOnly() {
    }

    @Override  // com.nineoldandroids.util.Property
    public void set(Object object0, Object object1) {
    }
}

