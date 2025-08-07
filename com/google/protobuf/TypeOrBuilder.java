package com.google.protobuf;

import java.util.List;

public interface TypeOrBuilder extends MessageOrBuilder {
    Field getFields(int arg1);

    int getFieldsCount();

    List getFieldsList();

    FieldOrBuilder getFieldsOrBuilder(int arg1);

    List getFieldsOrBuilderList();

    String getName();

    ByteString getNameBytes();

    String getOneofs(int arg1);

    ByteString getOneofsBytes(int arg1);

    int getOneofsCount();

    List getOneofsList();

    Option getOptions(int arg1);

    int getOptionsCount();

    List getOptionsList();

    OptionOrBuilder getOptionsOrBuilder(int arg1);

    List getOptionsOrBuilderList();

    SourceContext getSourceContext();

    SourceContextOrBuilder getSourceContextOrBuilder();

    Syntax getSyntax();

    int getSyntaxValue();

    boolean hasSourceContext();
}

