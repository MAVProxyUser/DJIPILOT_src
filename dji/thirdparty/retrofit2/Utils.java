package dji.thirdparty.retrofit2;

import dji.thirdparty.okhttp3.ResponseBody;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

final class Utils {
    static final class GenericArrayTypeImpl implements GenericArrayType {
        private final Type componentType;

        GenericArrayTypeImpl(Type type0) {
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
            return this.ownerType;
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
            StringBuilder stringBuilder0 = new StringBuilder((this.typeArguments.length + 1) * 30);
            stringBuilder0.append(Utils.typeToString(this.rawType));
            if(this.typeArguments.length == 0) {
                return stringBuilder0.toString();
            }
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
            if(arr_type1.length <= 1) {
                if(arr_type.length == 1) {
                    if(arr_type1.length == 1) {
                        if(arr_type1[0] != null) {
                            Utils.checkNotPrimitive(arr_type1[0]);
                            if(arr_type[0] == Object.class) {
                                this.lowerBound = arr_type1[0];
                                this.upperBound = Object.class;
                                return;
                            }
                            throw new IllegalArgumentException();
                        }
                        throw new NullPointerException();
                    }
                    if(arr_type[0] != null) {
                        Utils.checkNotPrimitive(arr_type[0]);
                        this.lowerBound = null;
                        this.upperBound = arr_type[0];
                        return;
                    }
                    throw new NullPointerException();
                }
                throw new IllegalArgumentException();
            }
            throw new IllegalArgumentException();
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public Type[] getLowerBounds() {
            return this.lowerBound == null ? Utils.EMPTY_TYPE_ARRAY : new Type[]{this.lowerBound};
        }

        @Override
        public Type[] getUpperBounds() {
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
    }

    static ResponseBody buffer(ResponseBody responseBody0) throws IOException {
    }

    static Object checkNotNull(Object object0, String s) {
    }

    static void checkNotPrimitive(Type type0) {
    }

    private static Class declaringClassOf(TypeVariable typeVariable0) {
        GenericDeclaration genericDeclaration0 = typeVariable0.getGenericDeclaration();
        return (genericDeclaration0 instanceof Class) ? ((Class)genericDeclaration0) : null;
    }

    private static boolean equal(Object object0, Object object1) {
    }

    static boolean equals(Type type0, Type type1) {
    }

    static Type getCallResponseType(Type type0) {
    }

    static Type getGenericSupertype(Type type0, Class class0, Class class1) {
    }

    static Type getParameterUpperBound(int v, ParameterizedType parameterizedType0) {
    }

    static Class getRawType(Type type0) {
    }

    static Type getSupertype(Type type0, Class class0, Class class1) {
    }

    static boolean hasUnresolvableType(Type type0) {
    }

    static int hashCodeOrZero(Object object0) {
    }

    private static int indexOf(Object[] arr_object, Object object0) {
    }

    static boolean isAnnotationPresent(Annotation[] arr_annotation, Class class0) {
    }

    static Type resolve(Type type0, Class class0, Type type1) {
    }

    private static Type resolveTypeVariable(Type type0, Class class0, TypeVariable typeVariable0) {
    }

    static String typeToString(Type type0) {
        return (type0 instanceof Class) ? ((Class)type0).getName() : type0.toString();
    }

    static void validateServiceInterface(Class class0) {
    }
}

