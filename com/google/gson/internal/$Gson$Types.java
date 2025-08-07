package com.google.gson.internal;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Collection;

public final class .Gson.Types {
    static final class GenericArrayTypeImpl implements Serializable, GenericArrayType {
        private final Type componentType;
        private static final long serialVersionUID;

        public GenericArrayTypeImpl(Type type0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public Type getGenericComponentType() {
        }

        @Override
        public int hashCode() {
            return this.componentType.hashCode();
        }

        @Override
        public String toString() {
        }
    }

    static final class ParameterizedTypeImpl implements Serializable, ParameterizedType {
        private final Type ownerType;
        private final Type rawType;
        private static final long serialVersionUID;
        private final Type[] typeArguments;

        public ParameterizedTypeImpl(Type type0, Type type1, Type[] arr_type) {
        }

        @Override
        public boolean equals(Object object0) {
            return ((object0 instanceof ParameterizedType)) && (.Gson.Types.equals(this, ((ParameterizedType)object0)));
        }

        @Override
        public Type[] getActualTypeArguments() {
        }

        @Override
        public Type getOwnerType() {
        }

        @Override
        public Type getRawType() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
            if(this.typeArguments.length == 0) {
                return .Gson.Types.typeToString(this.rawType);
            }
            StringBuilder stringBuilder0 = new StringBuilder((this.typeArguments.length + 1) * 30);
            stringBuilder0.append(.Gson.Types.typeToString(this.rawType));
            stringBuilder0.append("<");
            stringBuilder0.append(.Gson.Types.typeToString(this.typeArguments[0]));
            for(int v = 1; v < this.typeArguments.length; ++v) {
                stringBuilder0.append(", ");
                stringBuilder0.append(.Gson.Types.typeToString(this.typeArguments[v]));
            }
            stringBuilder0.append(">");
            return stringBuilder0.toString();
        }
    }

    static final class WildcardTypeImpl implements Serializable, WildcardType {
        private final Type lowerBound;
        private static final long serialVersionUID;
        private final Type upperBound;

        public WildcardTypeImpl(Type[] arr_type, Type[] arr_type1) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public Type[] getLowerBounds() {
        }

        @Override
        public Type[] getUpperBounds() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    static final Type[] EMPTY_TYPE_ARRAY;

    static {
    }

    public static GenericArrayType arrayOf(Type type0) {
    }

    public static Type canonicalize(Type type0) {
    }

    static void checkNotPrimitive(Type type0) {
    }

    private static Class declaringClassOf(TypeVariable typeVariable0) {
    }

    static boolean equal(Object object0, Object object1) {
    }

    public static boolean equals(Type type0, Type type1) {
    }

    public static Type getArrayComponentType(Type type0) {
    }

    public static Type getCollectionElementType(Type type0, Class class0) {
    }

    static Type getGenericSupertype(Type type0, Class class0, Class class1) {
    }

    public static Type[] getMapKeyAndValueTypes(Type type0, Class class0) {
    }

    public static Class getRawType(Type type0) {
    }

    static Type getSupertype(Type type0, Class class0, Class class1) {
    }

    static int hashCodeOrZero(Object object0) {
    }

    private static int indexOf(Object[] arr_object, Object object0) {
    }

    public static ParameterizedType newParameterizedTypeWithOwner(Type type0, Type type1, Type[] arr_type) {
    }

    public static Type resolve(Type type0, Class class0, Type type1) {
    }

    private static Type resolve(Type type0, Class class0, Type type1, Collection collection0) {
    }

    static Type resolveTypeVariable(Type type0, Class class0, TypeVariable typeVariable0) {
        Class class1 = .Gson.Types.declaringClassOf(typeVariable0);
        if(class1 == null) {
            return typeVariable0;
        }
        Type type1 = .Gson.Types.getGenericSupertype(type0, class0, class1);
        if((type1 instanceof ParameterizedType)) {
            Type[] arr_type = ((ParameterizedType)type1).getActualTypeArguments();
            return arr_type[.Gson.Types.indexOf(class1.getTypeParameters(), typeVariable0)];
        }
        return typeVariable0;
    }

    public static WildcardType subtypeOf(Type type0) {
    }

    public static WildcardType supertypeOf(Type type0) {
    }

    public static String typeToString(Type type0) {
    }
}

