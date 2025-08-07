package com.google.protobuf;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FieldType extends Enum {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class Collection extends Enum {
        private static final Collection[] $VALUES;
        public static final enum Collection MAP;
        public static final enum Collection PACKED_VECTOR;
        public static final enum Collection SCALAR;
        public static final enum Collection VECTOR;
        private final boolean isList;

        static {
        }

        private Collection(String s, int v, boolean z) {
        }

        public boolean isList() {
        }

        public static Collection valueOf(String s) {
        }

        public static Collection[] values() {
        }
    }

    private static final FieldType[] $VALUES;
    public static final enum FieldType BOOL;
    public static final enum FieldType BOOL_LIST;
    public static final enum FieldType BOOL_LIST_PACKED;
    public static final enum FieldType BYTES;
    public static final enum FieldType BYTES_LIST;
    public static final enum FieldType DOUBLE;
    public static final enum FieldType DOUBLE_LIST;
    public static final enum FieldType DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final enum FieldType ENUM;
    public static final enum FieldType ENUM_LIST;
    public static final enum FieldType ENUM_LIST_PACKED;
    public static final enum FieldType FIXED32;
    public static final enum FieldType FIXED32_LIST;
    public static final enum FieldType FIXED32_LIST_PACKED;
    public static final enum FieldType FIXED64;
    public static final enum FieldType FIXED64_LIST;
    public static final enum FieldType FIXED64_LIST_PACKED;
    public static final enum FieldType FLOAT;
    public static final enum FieldType FLOAT_LIST;
    public static final enum FieldType FLOAT_LIST_PACKED;
    public static final enum FieldType GROUP;
    public static final enum FieldType GROUP_LIST;
    public static final enum FieldType INT32;
    public static final enum FieldType INT32_LIST;
    public static final enum FieldType INT32_LIST_PACKED;
    public static final enum FieldType INT64;
    public static final enum FieldType INT64_LIST;
    public static final enum FieldType INT64_LIST_PACKED;
    public static final enum FieldType MAP;
    public static final enum FieldType MESSAGE;
    public static final enum FieldType MESSAGE_LIST;
    public static final enum FieldType SFIXED32;
    public static final enum FieldType SFIXED32_LIST;
    public static final enum FieldType SFIXED32_LIST_PACKED;
    public static final enum FieldType SFIXED64;
    public static final enum FieldType SFIXED64_LIST;
    public static final enum FieldType SFIXED64_LIST_PACKED;
    public static final enum FieldType SINT32;
    public static final enum FieldType SINT32_LIST;
    public static final enum FieldType SINT32_LIST_PACKED;
    public static final enum FieldType SINT64;
    public static final enum FieldType SINT64_LIST;
    public static final enum FieldType SINT64_LIST_PACKED;
    public static final enum FieldType STRING;
    public static final enum FieldType STRING_LIST;
    public static final enum FieldType UINT32;
    public static final enum FieldType UINT32_LIST;
    public static final enum FieldType UINT32_LIST_PACKED;
    public static final enum FieldType UINT64;
    public static final enum FieldType UINT64_LIST;
    public static final enum FieldType UINT64_LIST_PACKED;
    private static final FieldType[] VALUES;
    private final Collection collection;
    private final Class elementType;
    private final int id;
    private final JavaType javaType;
    private final boolean primitiveScalar;

    static {
    }

    private FieldType(String s, int v, int v1, Collection fieldType$Collection0, JavaType javaType0) {
    }

    public static FieldType forId(int v) {
    }

    private static Type getGenericSuperList(Class class0) {
        Type[] arr_type = class0.getGenericInterfaces();
        for(int v = 0; v < arr_type.length; ++v) {
            Type type0 = arr_type[v];
            if((type0 instanceof ParameterizedType)) {
                Class class1 = (Class)((ParameterizedType)type0).getRawType();
                if(List.class.isAssignableFrom(class1)) {
                    return type0;
                }
            }
        }
        Type type1 = class0.getGenericSuperclass();
        if((type1 instanceof ParameterizedType)) {
            Class class2 = (Class)((ParameterizedType)type1).getRawType();
            return List.class.isAssignableFrom(class2) ? type1 : null;
        }
        return null;
    }

    public JavaType getJavaType() {
    }

    private static Type getListParameter(Class class0, Type[] arr_type) {
    }

    public int id() {
    }

    public boolean isList() {
    }

    public boolean isMap() {
        return this.collection == Collection.MAP;
    }

    public boolean isPacked() {
    }

    public boolean isPrimitiveScalar() {
    }

    public boolean isScalar() {
    }

    public boolean isValidForField(Field field0) {
        return Collection.VECTOR.equals(this.collection) ? this.isValidForList(field0) : this.javaType.getType().isAssignableFrom(field0.getType());
    }

    private boolean isValidForList(Field field0) {
        Class class0 = field0.getType();
        if(!this.javaType.getType().isAssignableFrom(class0)) {
            return false;
        }
        Type type0 = FieldType.getListParameter(class0, ((field0.getGenericType() instanceof ParameterizedType) ? ((ParameterizedType)field0.getGenericType()).getActualTypeArguments() : FieldType.EMPTY_TYPES));
        return (type0 instanceof Class) ? this.elementType.isAssignableFrom(((Class)type0)) : true;
    }

    public static FieldType valueOf(String s) {
        return (FieldType)Enum.valueOf(FieldType.class, s);
    }

    public static FieldType[] values() {
    }

    class com.google.protobuf.FieldType.1 {
        static final int[] $SwitchMap$com$google$protobuf$FieldType$Collection;
        static final int[] $SwitchMap$com$google$protobuf$JavaType;

        static {
        }
    }

}

