package com.amazonaws.auth.policy.conditions;

import com.amazonaws.auth.policy.Condition;

public class ArnCondition extends Condition {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ArnComparisonType extends Enum {
        private static final ArnComparisonType[] $VALUES;
        public static final enum ArnComparisonType ArnEquals;
        public static final enum ArnComparisonType ArnLike;
        public static final enum ArnComparisonType ArnNotEquals;
        public static final enum ArnComparisonType ArnNotLike;

        static {
        }

        private ArnComparisonType(String s, int v) {
        }

        public static ArnComparisonType valueOf(String s) {
        }

        public static ArnComparisonType[] values() {
        }
    }

    public ArnCondition(ArnComparisonType arnCondition$ArnComparisonType0, String s, String s1) {
    }
}

