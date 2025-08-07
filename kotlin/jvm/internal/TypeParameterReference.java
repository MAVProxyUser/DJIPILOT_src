package kotlin.jvm.internal;

import java.util.List;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVariance;

public final class TypeParameterReference implements KTypeParameter {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KTypeParameter kTypeParameter0) {
        }
    }

    private final String name;
    private final boolean nzA;
    public static final Companion nzB;
    private volatile List nzx;
    private final Object nzy;
    private final KVariance nzz;

    static {
    }

    public TypeParameterReference(Object object0, String s, KVariance kVariance0, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "name");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(kVariance0, "variance");
        super();
        this.nzy = object0;
        this.name = s;
        this.nzz = kVariance0;
        this.nzA = z;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static void erD() {
    }

    @Override  // kotlin.reflect.KTypeParameter
    public List erE() {
    }

    @Override  // kotlin.reflect.KTypeParameter
    public KVariance erF() {
    }

    @Override  // kotlin.reflect.KTypeParameter
    public boolean erG() {
    }

    @Override  // kotlin.reflect.KTypeParameter
    public String getName() {
        return this.name;
    }

    @Override
    public int hashCode() {
    }

    public final void he(List list0) {
    }

    @Override
    public String toString() {
        return TypeParameterReference.nzB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }
}

