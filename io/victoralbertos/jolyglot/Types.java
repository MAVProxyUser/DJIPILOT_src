package io.victoralbertos.jolyglot;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;

public final class Types {
    static final class GenericArrayTypeImpl implements GenericArrayType {
        private final Type componentType;

        public GenericArrayTypeImpl(Type type0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public Type getGenericComponentType() {
            return this.componentType;
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    static final class ParameterizedTypeImpl implements ParameterizedType {
        private final Type ownerType;
        private final Type rawType;
        final Type[] typeArguments;

        ParameterizedTypeImpl(Type type0, Type type1, Type[] arr_type) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public Type[] getActualTypeArguments() {
            return (Type[])this.typeArguments.clone();
        }

        @Override
        public Type getOwnerType() {
            return this.ownerType;
        }

        @Override
        public Type getRawType() {
            return this.rawType;
        }

        @Override
        public int hashCode() {
            return Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode() ^ Types.hashCodeOrZero(this.ownerType);
        }

        @Override
        public String toString() {
        }
    }

    static final class WildcardTypeImpl implements WildcardType {
        private final Type lowerBound;
        private final Type upperBound;

        public WildcardTypeImpl(Type[] arr_type, Type[] arr_type1) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public Type[] getLowerBounds() {
            return this.lowerBound == null ? Types.EMPTY_TYPE_ARRAY : new Type[]{this.lowerBound};
        }

        @Override
        public Type[] getUpperBounds() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
            if(this.lowerBound != null) {
                return "? super " + Types.typeToString(this.lowerBound);
            }
            return this.upperBound == Object.class ? "?" : "? extends " + Types.typeToString(this.upperBound);
        }
    }

    static final Type[] EMPTY_TYPE_ARRAY;

    static {
    }

    static Type Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type type0) {
    }

    static Type[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type type0, Class class0) {
    }

    public static ParameterizedType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type type0, Type[] arr_type) {
    }

    static Type Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type type0) {
    }

    public static Type Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type type0, Class class0) {
        Type type1 = Types.getSupertype(type0, class0, Collection.class);
        if((type1 instanceof WildcardType)) {
            type1 = ((WildcardType)type1).getUpperBounds()[0];
        }
        return (type1 instanceof ParameterizedType) ? ((ParameterizedType)type1).getActualTypeArguments()[0] : Object.class;
    }

    public static GenericArrayType arrayOf(Type type0) {
    }

    static Type canonicalize(Type type0) {
        if((type0 instanceof Class)) {
            return ((Class)type0).isArray() ? new GenericArrayTypeImpl(Types.canonicalize(((Class)type0).getComponentType())) : ((Class)type0);
        }
        if((type0 instanceof ParameterizedType)) {
            return (type0 instanceof ParameterizedTypeImpl) ? type0 : new ParameterizedTypeImpl(((ParameterizedType)type0).getOwnerType(), ((ParameterizedType)type0).getRawType(), ((ParameterizedType)type0).getActualTypeArguments());
        }
        if((type0 instanceof GenericArrayType)) {
            return (type0 instanceof GenericArrayTypeImpl) ? type0 : new GenericArrayTypeImpl(((GenericArrayType)type0).getGenericComponentType());
        }
        if((type0 instanceof WildcardType)) {
            return (type0 instanceof WildcardTypeImpl) ? type0 : new WildcardTypeImpl(((WildcardType)type0).getUpperBounds(), ((WildcardType)type0).getLowerBounds());
        }
        return type0;
    }

    static void checkNotPrimitive(Type type0) {
    }

    private static Class declaringClassOf(TypeVariable typeVariable0) {
    }

    static boolean equal(Object object0, Object object1) {
        return object0 == object1 || object0 != null && (object0.equals(object1));
    }

    static boolean equals(Type type0, Type type1) {
    }

    static Type getGenericSupertype(Type type0, Class class0, Class class1) {
        if(class1 == class0) {
            return type0;
        }
        if(class1.isInterface()) {
            Class[] arr_class = class0.getInterfaces();
            for(int v = 0; v < arr_class.length; ++v) {
                if(arr_class[v] == class1) {
                    return class0.getGenericInterfaces()[v];
                }
                if(class1.isAssignableFrom(arr_class[v])) {
                    return Types.getGenericSupertype(class0.getGenericInterfaces()[v], arr_class[v], class1);
                }
            }
        }
        if(!class0.isInterface()) {
            while(class0 != Object.class) {
                Class class2 = class0.getSuperclass();
                if(class2 == class1) {
                    return class0.getGenericSuperclass();
                }
                if(class1.isAssignableFrom(class2)) {
                    return Types.getGenericSupertype(class0.getGenericSuperclass(), class2, class1);
                }
                class0 = class2;
            }
        }
        return class1;
    }

    public static Class getRawType(Type type0) {
    }

    static Type getSupertype(Type type0, Class class0, Class class1) {
    }

    static int hashCodeOrZero(Object object0) {
        return object0 == null ? 0 : object0.hashCode();
    }

    private static int indexOf(Object[] arr_object, Object object0) {
    }

    static Type resolve(Type type0, Class class0, Type type1) {
    }

    static Type resolveTypeVariable(Type type0, Class class0, TypeVariable typeVariable0) {
    }

    public static WildcardType subtypeOf(Type type0) {
        return new WildcardTypeImpl(new Type[]{type0}, Types.EMPTY_TYPE_ARRAY);
    }

    public static WildcardType supertypeOf(Type type0) {
    }

    static String typeToString(Type type0) {
    }
}

