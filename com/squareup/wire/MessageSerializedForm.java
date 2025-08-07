package com.squareup.wire;

import java.io.ObjectStreamException;
import java.io.Serializable;

final class MessageSerializedForm implements Serializable {
    private final byte[] bytes;
    private final Class messageClass;
    private static final long serialVersionUID;

    public MessageSerializedForm(byte[] arr_b, Class class0) {
        this.bytes = arr_b;
        this.messageClass = class0;
    }

    Object readResolve() throws ObjectStreamException {
    }
}

