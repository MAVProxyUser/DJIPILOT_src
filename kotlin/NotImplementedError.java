package kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;

public final class NotImplementedError extends Error {
    public NotImplementedError() {
    }

    public NotImplementedError(String s) {
    }

    public NotImplementedError(String s, int v, DefaultConstructorMarker defaultConstructorMarker0) {
        if((v & 1) != 0) {
            s = "An operation is not implemented.";
        }
        this(s);
    }
}

