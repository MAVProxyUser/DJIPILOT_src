package com.google.protobuf;

import java.util.List;

public interface ListValueOrBuilder extends MessageOrBuilder {
    Value getValues(int arg1);

    int getValuesCount();

    List getValuesList();

    ValueOrBuilder getValuesOrBuilder(int arg1);

    List getValuesOrBuilderList();
}

