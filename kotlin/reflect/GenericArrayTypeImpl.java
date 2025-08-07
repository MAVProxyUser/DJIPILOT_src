package kotlin.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

final class GenericArrayTypeImpl implements GenericArrayType, TypeImpl {
    private final Type nAw;

    public GenericArrayTypeImpl(Type type0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(type0, "elementType");
        super();
        this.nAw = type0;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public Type getGenericComponentType() {
    }

    @Override  // kotlin.reflect.TypeImpl
    public String getTypeName() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return this.getTypeName();
    }
}

