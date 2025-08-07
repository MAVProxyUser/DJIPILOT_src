package com.google.protobuf;

import java.util.List;

public interface ApiOrBuilder extends MessageOrBuilder {
    Method getMethods(int arg1);

    int getMethodsCount();

    List getMethodsList();

    MethodOrBuilder getMethodsOrBuilder(int arg1);

    List getMethodsOrBuilderList();

    Mixin getMixins(int arg1);

    int getMixinsCount();

    List getMixinsList();

    MixinOrBuilder getMixinsOrBuilder(int arg1);

    List getMixinsOrBuilderList();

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

    String getVersion();

    ByteString getVersionBytes();

    boolean hasSourceContext();
}

