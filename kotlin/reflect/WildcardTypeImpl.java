package kotlin.reflect;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import kotlin.jvm.internal.DefaultConstructorMarker;

final class WildcardTypeImpl implements WildcardType, TypeImpl {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final WildcardTypeImpl esW() {
            return WildcardTypeImpl.esV();
        }
    }

    private final Type lowerBound;
    private static final WildcardTypeImpl nAH;
    public static final Companion nAI;
    private final Type upperBound;

    static {
    }

    public WildcardTypeImpl(Type type0, Type type1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static final WildcardTypeImpl esV() {
    }

    @Override
    public Type[] getLowerBounds() {
    }

    @Override  // kotlin.reflect.TypeImpl
    public String getTypeName() {
    }

    @Override
    public Type[] getUpperBounds() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return this.getTypeName();
    }
}

