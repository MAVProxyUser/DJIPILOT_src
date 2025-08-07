package com.google.firebase.crashlytics.internal.report.model;

import java.io.File;
import java.util.Map;

public interface Report {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        private static final Type[] $VALUES;
        public static final enum Type JAVA;
        public static final enum Type NATIVE;

        static {
            Type.JAVA = new Type("JAVA", 0);
            Type.NATIVE = new Type("NATIVE", 1);
            Type.$VALUES = new Type[]{Type.JAVA, Type.NATIVE};
        }

        private Type(String s, int v) {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    Map getCustomHeaders();

    File getFile();

    String getFileName();

    File[] getFiles();

    String getIdentifier();

    Type getType();

    void remove();
}

