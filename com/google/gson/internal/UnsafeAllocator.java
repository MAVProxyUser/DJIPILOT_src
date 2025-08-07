package com.google.gson.internal;

import java.lang.reflect.Method;

public abstract class UnsafeAllocator {
    static void assertInstantiable(Class class0) {
    }

    public static UnsafeAllocator create() {

        class com.google.gson.internal.UnsafeAllocator.1 extends UnsafeAllocator {
            final Method val$allocateInstance;
            final Object val$unsafe;

            com.google.gson.internal.UnsafeAllocator.1(Method method0, Object object0) {
            }

            @Override  // com.google.gson.internal.UnsafeAllocator
            public Object newInstance(Class class0) throws Exception {
            }
        }


        class com.google.gson.internal.UnsafeAllocator.2 extends UnsafeAllocator {
            final int val$constructorId;
            final Method val$newInstance;

            com.google.gson.internal.UnsafeAllocator.2(Method method0, int v) {
            }

            @Override  // com.google.gson.internal.UnsafeAllocator
            public Object newInstance(Class class0) throws Exception {
            }
        }


        class com.google.gson.internal.UnsafeAllocator.3 extends UnsafeAllocator {
            final Method val$newInstance;

            com.google.gson.internal.UnsafeAllocator.3(Method method0) {
            }

            @Override  // com.google.gson.internal.UnsafeAllocator
            public Object newInstance(Class class0) throws Exception {
            }
        }


        class com.google.gson.internal.UnsafeAllocator.4 extends UnsafeAllocator {
            @Override  // com.google.gson.internal.UnsafeAllocator
            public Object newInstance(Class class0) {
            }
        }

    }

    public abstract Object newInstance(Class arg1) throws Exception;
}

