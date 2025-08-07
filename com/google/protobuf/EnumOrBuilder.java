package com.google.protobuf;

import java.util.List;

public interface EnumOrBuilder extends MessageOrBuilder {
    EnumValue getEnumvalue(int arg1);

    int getEnumvalueCount();

    List getEnumvalueList();

    EnumValueOrBuilder getEnumvalueOrBuilder(int arg1);

    List getEnumvalueOrBuilderList();

    String getName();

    ByteString getNameBytes();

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

