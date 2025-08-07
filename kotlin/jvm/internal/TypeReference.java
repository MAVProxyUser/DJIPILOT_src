package kotlin.jvm.internal;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;

public final class TypeReference implements KType {
    private final List arguments;
    private final KClassifier nzC;
    private final boolean nzD;

    public TypeReference(KClassifier kClassifier0, List list0, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(kClassifier0, "classifier");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "arguments");
        super();
        this.nzC = kClassifier0;
        this.arguments = list0;
        this.nzD = z;
    }

    private final String Illllll(Class class0) {
        if(Intrinsics.areEqual(class0, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if(Intrinsics.areEqual(class0, char[].class)) {
            return "kotlin.CharArray";
        }
        if(Intrinsics.areEqual(class0, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if(Intrinsics.areEqual(class0, short[].class)) {
            return "kotlin.ShortArray";
        }
        if(Intrinsics.areEqual(class0, int[].class)) {
            return "kotlin.IntArray";
        }
        if(Intrinsics.areEqual(class0, float[].class)) {
            return "kotlin.FloatArray";
        }
        if(Intrinsics.areEqual(class0, long[].class)) {
            return "kotlin.LongArray";
        }
        return Intrinsics.areEqual(class0, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeReference typeReference0, KTypeProjection kTypeProjection0) {
    }

    private final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KTypeProjection kTypeProjection0) {
        String s;
        if(kTypeProjection0.erF() == null) {
            return "*";
        }
        KType kType0 = (kTypeProjection0.esG() instanceof TypeReference) ? kTypeProjection0.esG() : null;
        if(((TypeReference)kType0) == null) {
            s = String.valueOf(kTypeProjection0.esG());
        }
        else {
            s = ((TypeReference)kType0).asString();
            if(s == null) {
                s = String.valueOf(kTypeProjection0.esG());
            }
        }
        KVariance kVariance0 = kTypeProjection0.erF();
        if(kVariance0 != null) {
            switch(TypeReference.WhenMappings.fWt[kVariance0.ordinal()]) {
                case 1: {
                    return s;
                }
                case 2: {
                    return "in " + s;
                }
                case 3: {
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return "out " + s;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String asString() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // kotlin.reflect.KType
    public KClassifier erH() {
        return this.nzC;
    }

    @Override  // kotlin.reflect.KType
    public List erI() {
        return this.arguments;
    }

    @Override  // kotlin.reflect.KType
    public boolean erJ() {
        return this.nzD;
    }

    @Override  // kotlin.reflect.KAnnotatedElement
    public List getAnnotations() {
        return CollectionsKt.emptyList();
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

