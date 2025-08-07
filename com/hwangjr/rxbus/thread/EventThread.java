package com.hwangjr.rxbus.thread;

import io.reactivex.Scheduler;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class EventThread extends Enum {
    public static final enum EventThread COMPUTATION;
    public static final enum EventThread EXECUTOR;
    public static final enum EventThread HANDLER;
    public static final enum EventThread IO;
    public static final enum EventThread MAIN_THREAD;
    public static final enum EventThread NEW_THREAD;
    public static final enum EventThread SINGLE;
    public static final enum EventThread TRAMPOLINE;
    private static final EventThread[] hUX;

    static {
    }

    private EventThread(String s, int v) {
    }

    public static Scheduler getScheduler(EventThread eventThread0) {
    }

    public static EventThread valueOf(String s) {
    }

    public static EventThread[] values() {
    }

    class com.hwangjr.rxbus.thread.EventThread.1 {
        static final int[] hUY;

        static {
        }
    }

}

