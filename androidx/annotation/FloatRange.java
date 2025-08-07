package androidx.annotation;

public @interface FloatRange {
    double from();

    boolean fromInclusive();

    double to();

    boolean toInclusive();
}

