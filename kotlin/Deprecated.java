package kotlin;

public @interface Deprecated {
    DeprecationLevel level();

    String message();

    ReplaceWith replaceWith();
}

