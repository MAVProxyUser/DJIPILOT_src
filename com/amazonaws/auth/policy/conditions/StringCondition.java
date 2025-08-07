package com.amazonaws.auth.policy.conditions;

import com.amazonaws.auth.policy.Condition;

public class StringCondition extends Condition {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class StringComparisonType extends Enum {
        private static final StringComparisonType[] $VALUES;
        public static final enum StringComparisonType StringEquals;
        public static final enum StringComparisonType StringEqualsIgnoreCase;
        public static final enum StringComparisonType StringLike;
        public static final enum StringComparisonType StringNotEquals;
        public static final enum StringComparisonType StringNotEqualsIgnoreCase;
        public static final enum StringComparisonType StringNotLike;

        static {
        }

        private StringComparisonType(String s, int v) {
        }

        public static StringComparisonType valueOf(String s) {
        }

        public static StringComparisonType[] values() {
        }
    }

    public StringCondition(StringComparisonType stringCondition$StringComparisonType0, String s, String s1) {
    }
}

