package com.mikepenz.iconics.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;

public interface IconicsLogger {
    public static final class Companion {
        static final Companion iwi;

        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }
    }

    public static final class DefaultImpls {
        public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsLogger iconicsLogger0, int v, String s, String s1, Throwable throwable0, int v1, Object object0) {
            if(object0 == null) {
                if((v1 & 8) != 0) {
                    throwable0 = (Throwable)0;
                }
                iconicsLogger0.log(v, s, s1, throwable0);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
    }

    public static final IconicsLogger iwg;
    public static final Companion iwh;

    static {
    }

    void log(int arg1, String arg2, String arg3, Throwable arg4);
}

