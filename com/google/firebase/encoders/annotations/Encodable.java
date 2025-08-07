package com.google.firebase.encoders.annotations;

public @interface Encodable {
    public @interface Field {
        boolean inline();

        String name();
    }

    public @interface Ignore {
    }

}

