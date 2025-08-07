package io.reactivex.annotations;

public @interface SchedulerSupport {
    public static final String COMPUTATION;
    public static final String CUSTOM;
    public static final String IO;
    public static final String NEW_THREAD;
    public static final String NONE;
    public static final String SINGLE;
    public static final String TRAMPOLINE;

    String value();
}

