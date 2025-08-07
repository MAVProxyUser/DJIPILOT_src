package com.google.gson.reflect;

import com.google.gson.internal..Gson.Types;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;

public class TypeToken {
    final int hashCode;
    final Class rawType;
    final Type type;

    protected TypeToken() {
    }

    TypeToken(Type type0) {
    }

    private static AssertionError buildUnexpectedTypeError(Type type0, Class[] arr_class) {
    }

    @Override
    public final boolean equals(Object object0) {
    }

    public static TypeToken get(Class class0) {
    }

    public static TypeToken get(Type type0) {
    }

    public static TypeToken getArray(Type type0) {
    }

    public static TypeToken getParameterized(Type type0, Type[] arr_type) {
        return new TypeToken(.Gson.Types.newParameterizedTypeWithOwner(null, type0, arr_type));
    }

    public final Class getRawType() {
        return this.rawType;
    }

    static Type getSuperclassTypeParameter(Class class0) {
    }

    public final Type getType() {
    }

    @Override
    public final int hashCode() {
    }

    private static boolean isAssignableFrom(Type type0, GenericArrayType genericArrayType0) {
    }

    private static boolean isAssignableFrom(Type type0, ParameterizedType parameterizedType0, Map map0) {
    }

    @Deprecated
    public boolean isAssignableFrom(TypeToken typeToken0) {
        return this.isAssignableFrom(typeToken0.getType());
    }

    public boolean isAssignableFrom(Class class0) {
    }

    public boolean isAssignableFrom(Type type0) {
    }

    private static boolean matches(Type type0, Type type1, Map map0) {
    }

    @Override
    public final String toString() {
    }

    private static boolean typeEquals(ParameterizedType parameterizedType0, ParameterizedType parameterizedType1, Map map0) {
    }
}

