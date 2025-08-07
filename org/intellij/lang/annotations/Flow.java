package org.intellij.lang.annotations;

public @interface Flow {
    public static final String DEFAULT_SOURCE;
    public static final String DEFAULT_TARGET;
    public static final String RETURN_METHOD_TARGET;
    public static final String THIS_SOURCE;
    public static final String THIS_TARGET;

    String source();

    boolean sourceIsContainer();

    String target();

    boolean targetIsContainer();
}

