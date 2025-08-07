package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import okhttp3.ResponseBody;

final class Utils {
    static final class GenericArrayTypeImpl implements GenericArrayType {
        private final Type componentType;

        GenericArrayTypeImpl(Type type0) {
            this.componentType = type0;
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public Type getGenericComponentType() {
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
        private final Type[] typeArguments;

        ParameterizedTypeImpl(Type type0, Type type1, Type[] arr_type) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public Type[] getActualTypeArguments() {
        }

        @Override
        public Type getOwnerType() {
        }

        @Override
        public Type getRawType() {
            return this.rawType;
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
            Type[] arr_type = this.typeArguments;
            if(arr_type.length == 0) {
                return Utils.typeToString(this.rawType);
            }
            StringBuilder stringBuilder0 = new StringBuilder((arr_type.length + 1) * 30);
            stringBuilder0.append(Utils.typeToString(this.rawType));
            stringBuilder0.append("<");
            stringBuilder0.append(Utils.typeToString(this.typeArguments[0]));
            for(int v = 1; v < this.typeArguments.length; ++v) {
                stringBuilder0.append(", ");
                stringBuilder0.append(Utils.typeToString(this.typeArguments[v]));
            }
            stringBuilder0.append(">");
            return stringBuilder0.toString();
        }
    }

    static final class WildcardTypeImpl implements WildcardType {
        private final Type lowerBound;
        private final Type upperBound;

        WildcardTypeImpl(Type[] arr_type, Type[] arr_type1) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public Type[] getLowerBounds() {
        }

        @Override
        public Type[] getUpperBounds() {
            return new Type[]{this.upperBound};
        }

        @Override
        public int hashCode() {
            return this.lowerBound == null ? 1 ^ this.upperBound.hashCode() + 0x1F : this.lowerBound.hashCode() + 0x1F ^ this.upperBound.hashCode() + 0x1F;
        }

        @Override
        public String toString() {
        }
    }

    static final Type[] EMPTY_TYPE_ARRAY;

    static {
        Utils.EMPTY_TYPE_ARRAY = new Type[0];
    }

    static ResponseBody buffer(ResponseBody responseBody0) throws IOException {
    }

    static Object checkNotNull(Object object0, String s) {
    }

    static void checkNotPrimitive(Type type0) {
    }

    private static Class declaringClassOf(TypeVariable typeVariable0) {
    }

    static boolean equals(Type type0, Type type1) {
    }

    static Type getCallResponseType(Type type0) {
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
                    return Utils.getGenericSupertype(class0.getGenericInterfaces()[v], arr_class[v], class1);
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
                    return Utils.getGenericSupertype(class0.getGenericSuperclass(), class2, class1);
                }
                class0 = class2;
            }
        }
        return class1;
    }

    static Type getParameterUpperBound(int v, ParameterizedType parameterizedType0) {
        Type[] arr_type = parameterizedType0.getActualTypeArguments();
        if(v >= 0 && v < arr_type.length) {
            Type type0 = arr_type[v];
            return (type0 instanceof WildcardType) ? ((WildcardType)type0).getUpperBounds()[0] : type0;
        }
        throw new IllegalArgumentException("Index " + v + " not in range [0," + arr_type.length + ") for " + parameterizedType0);
    }

    static Class getRawType(Type type0) {
    }

    static Type getSupertype(Type type0, Class class0, Class class1) {
    }

    static boolean hasUnresolvableType(Type type0) {
    }

    private static int indexOf(Object[] arr_object, Object object0) {
    }

    static boolean isAnnotationPresent(Annotation[] arr_annotation, Class class0) {
    }

    static Type resolve(Type type0, Class class0, Type type1) {
    }

    private static Type resolveTypeVariable(Type type0, Class class0, TypeVariable typeVariable0) {
    }

    static void throwIfFatal(Throwable throwable0) {
    }

    static String typeToString(Type type0) {
    }

    static void validateServiceInterface(Class class0) {
    }
}

