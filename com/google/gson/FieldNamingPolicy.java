package com.google.gson;

import java.lang.reflect.Field;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public abstract class FieldNamingPolicy extends Enum implements FieldNamingStrategy {
    private static final FieldNamingPolicy[] $VALUES;
    public static final enum FieldNamingPolicy IDENTITY;
    public static final enum FieldNamingPolicy LOWER_CASE_WITH_DASHES;
    public static final enum FieldNamingPolicy LOWER_CASE_WITH_DOTS;
    public static final enum FieldNamingPolicy LOWER_CASE_WITH_UNDERSCORES;
    public static final enum FieldNamingPolicy UPPER_CAMEL_CASE;
    public static final enum FieldNamingPolicy UPPER_CAMEL_CASE_WITH_SPACES;

    static {
    }

    private FieldNamingPolicy(String s, int v) {
        super(s, v);
    }

    FieldNamingPolicy(String s, int v, com.google.gson.FieldNamingPolicy.1 fieldNamingPolicy$10) {
    }

    static String separateCamelCase(String s, String s1) {
    }

    static String upperCaseFirstLetter(String s) {
    }

    public static FieldNamingPolicy valueOf(String s) {
        return (FieldNamingPolicy)Enum.valueOf(FieldNamingPolicy.class, s);
    }

    public static FieldNamingPolicy[] values() {
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.gson.FieldNamingPolicy.1 extends FieldNamingPolicy {
        com.google.gson.FieldNamingPolicy.1(String s, int v) {
        }

        @Override  // com.google.gson.FieldNamingStrategy
        public String translateName(Field field0) {
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.gson.FieldNamingPolicy.2 extends FieldNamingPolicy {
        com.google.gson.FieldNamingPolicy.2(String s, int v) {
        }

        @Override  // com.google.gson.FieldNamingStrategy
        public String translateName(Field field0) {
            return com.google.gson.FieldNamingPolicy.2.upperCaseFirstLetter(field0.getName());
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.gson.FieldNamingPolicy.3 extends FieldNamingPolicy {
        com.google.gson.FieldNamingPolicy.3(String s, int v) {
        }

        @Override  // com.google.gson.FieldNamingStrategy
        public String translateName(Field field0) {
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.gson.FieldNamingPolicy.4 extends FieldNamingPolicy {
        com.google.gson.FieldNamingPolicy.4(String s, int v) {
        }

        @Override  // com.google.gson.FieldNamingStrategy
        public String translateName(Field field0) {
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.gson.FieldNamingPolicy.5 extends FieldNamingPolicy {
        com.google.gson.FieldNamingPolicy.5(String s, int v) {
        }

        @Override  // com.google.gson.FieldNamingStrategy
        public String translateName(Field field0) {
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.gson.FieldNamingPolicy.6 extends FieldNamingPolicy {
        com.google.gson.FieldNamingPolicy.6(String s, int v) {
            super(s, v, null);
        }

        @Override  // com.google.gson.FieldNamingStrategy
        public String translateName(Field field0) {
        }
    }

}

