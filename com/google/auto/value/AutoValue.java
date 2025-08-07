package com.google.auto.value;

public @interface AutoValue {
    public @interface Builder {
    }

    public @interface CopyAnnotations {
        Class[] exclude();
    }

}

