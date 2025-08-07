package io.victoralbertos.jolyglot;

import java.io.File;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public interface JolyglotGenerics extends Jolyglot {
    Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File arg1, Type arg2) throws RuntimeException;

    ParameterizedType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type arg1, Type[] arg2);

    GenericArrayType arrayOf(Type arg1);

    Object fromJson(String arg1, Type arg2) throws RuntimeException;

    String toJson(Object arg1, Type arg2);
}

