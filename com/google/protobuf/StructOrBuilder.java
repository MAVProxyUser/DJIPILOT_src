package com.google.protobuf;

import java.util.Map;

public interface StructOrBuilder extends MessageOrBuilder {
    boolean containsFields(String arg1);

    Map getFields();

    int getFieldsCount();

    Map getFieldsMap();

    Value getFieldsOrDefault(String arg1, Value arg2);

    Value getFieldsOrThrow(String arg1);
}

