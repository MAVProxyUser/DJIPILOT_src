package com.amazonaws.auth.policy.conditions;

import com.amazonaws.auth.policy.Condition;

public class NumericCondition extends Condition {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NumericComparisonType extends Enum {
        private static final NumericComparisonType[] $VALUES;
        public static final enum NumericComparisonType NumericEquals;
        public static final enum NumericComparisonType NumericGreaterThan;
        public static final enum NumericComparisonType NumericGreaterThanEquals;
        public static final enum NumericComparisonType NumericLessThan;
        public static final enum NumericComparisonType NumericLessThanEquals;
        public static final enum NumericComparisonType NumericNotEquals;

        static {
        }

        private NumericComparisonType(String s, int v) {
        }

        public static NumericComparisonType valueOf(String s) {
            return (NumericComparisonType)Enum.valueOf(NumericComparisonType.class, s);
        }

        public static NumericComparisonType[] values() {
        }
    }

    public NumericCondition(NumericComparisonType numericCondition$NumericComparisonType0, String s, String s1) {
    }
}

