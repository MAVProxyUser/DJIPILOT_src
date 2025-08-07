package kotlin.internal;

import kotlin.DeprecationLevel;

public @interface RequireKotlin {
    int errorCode();

    DeprecationLevel level();

    String message();

    String version();

    RequireKotlinVersionKind versionKind();
}

