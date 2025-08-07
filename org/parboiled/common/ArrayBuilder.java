package org.parboiled.common;

import java.lang.reflect.Array;

public class ArrayBuilder {
    private Object[] array;

    public ArrayBuilder() {
    }

    public ArrayBuilder(Object[] arr_object) {
    }

    public ArrayBuilder add(Object[] arr_object) {
    }

    public ArrayBuilder addNonNulls(Object[] arr_object) {
        if(arr_object == null) {
            return this;
        }
        if(this.array == null) {
            this.array = arr_object;
            return this;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < arr_object.length; ++v1) {
            if(arr_object[v1] != null) {
                ++v2;
            }
        }
        if(v2 == 0) {
            return this;
        }
        Object[] arr_object1 = (Object[])Array.newInstance(this.array.getClass().getComponentType(), this.array.length + v2);
        System.arraycopy(this.array, 0, arr_object1, 0, this.array.length);
        int v3 = this.array.length;
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            if(object0 != null) {
                arr_object1[v3] = object0;
                ++v3;
            }
        }
        this.array = arr_object1;
        return this;
    }

    public Object[] get() {
    }
}

