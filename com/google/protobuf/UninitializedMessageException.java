package com.google.protobuf;

import java.util.List;

public class UninitializedMessageException extends RuntimeException {
    private final List missingFields;
    private static final long serialVersionUID;

    public UninitializedMessageException(MessageLite messageLite0) {
    }

    public UninitializedMessageException(List list0) {
    }

    public InvalidProtocolBufferException asInvalidProtocolBufferException() {
    }

    private static String buildDescription(List list0) {
        StringBuilder stringBuilder0 = new StringBuilder("Message missing required fields: ");
        int v = 1;
        for(Object object0: list0) {
            if(v == 0) {
                stringBuilder0.append(", ");
            }
            else {
                v = 0;
            }
            stringBuilder0.append(((String)object0));
        }
        return stringBuilder0.toString();
    }

    public List getMissingFields() {
    }
}

