package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class Result implements Serializable {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        private final Object ay(Throwable throwable0) {
        }

        private final Object gn(Object object0) {
        }
    }

    public static final class Failure implements Serializable {
        public final Throwable exception;

        public Failure(Throwable throwable0) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwww(throwable0, "exception");
            super();
            this.exception = throwable0;
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
            return "Failure(" + this.exception + ')';
        }
    }

    public static final Companion Companion;
    private final Object value;

    static {
    }

    private Result(Object object0) {
    }

    public static final Result box-impl(Object object0) {
    }

    public static Object constructor-impl(Object object0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static boolean equals-impl(Object object0, Object object1) {
    }

    public static final boolean equals-impl0(Object object0, Object object1) {
    }

    public static final Throwable exceptionOrNull-impl(Object object0) {
    }

    public static void getValue$annotations() {
    }

    private static final Object gm(Object object0) {
        return Result.isFailure-impl(object0) ? null : object0;
    }

    @Override
    public int hashCode() {
        return Result.hashCode-impl(this.value);
    }

    public static int hashCode-impl(Object object0) {
    }

    public static final boolean isFailure-impl(Object object0) {
    }

    public static final boolean isSuccess-impl(Object object0) {
    }

    @Override
    public String toString() {
        return Result.toString-impl(this.value);
    }

    public static String toString-impl(Object object0) {
    }

    public final Object unbox-impl() {
    }
}

