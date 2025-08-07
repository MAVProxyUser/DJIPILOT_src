package com.facebook.stetho.common;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Util {
    public static void awaitUninterruptibly(CountDownLatch countDownLatch0) {
    }

    public static void close(Closeable closeable0, boolean z) throws IOException {
    }

    public static void copy(InputStream inputStream0, OutputStream outputStream0, byte[] arr_b) throws IOException {
    }

    public static Object getUninterruptibly(Future future0) throws ExecutionException {
    }

    public static Object getUninterruptibly(Future future0, long v, TimeUnit timeUnit0) throws TimeoutException, ExecutionException {
    }

    public static void joinUninterruptibly(Thread thread0) {
    }

    public static String readAsUTF8(InputStream inputStream0) throws IOException {
    }

    public static void sleepUninterruptibly(long v) {
    }

    public static void throwIf(boolean z) {
        if(!z) {
            return;
        }
        throw new IllegalStateException();
    }

    public static void throwIfNot(boolean z) {
    }

    public static void throwIfNot(boolean z, String s, Object[] arr_object) {
        if(z) {
            return;
        }
        throw new IllegalStateException(String.format(s, arr_object));
    }

    public static void throwIfNotNull(Object object0) {
    }

    public static Object throwIfNull(Object object0) {
        if(object0 != null) {
            return object0;
        }
        throw new NullPointerException();
    }

    public static void throwIfNull(Object object0, Object object1) {
    }

    public static void throwIfNull(Object object0, Object object1, Object object2) {
    }
}

