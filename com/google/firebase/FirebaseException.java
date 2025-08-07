package com.google.firebase;

import com.google.android.gms.common.internal.Preconditions;

public class FirebaseException extends Exception {
    @Deprecated
    protected FirebaseException() {
    }

    public FirebaseException(String s) {
        super(Preconditions.checkNotEmpty(s, "Detail message must not be empty"));
    }

    public FirebaseException(String s, Throwable throwable0) {
    }
}

