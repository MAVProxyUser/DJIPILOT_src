package com.amazonaws.auth.policy.conditions;

import com.amazonaws.auth.policy.Condition;
import java.util.Date;

public class DateCondition extends Condition {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DateComparisonType extends Enum {
        private static final DateComparisonType[] $VALUES;
        public static final enum DateComparisonType DateEquals;
        public static final enum DateComparisonType DateGreaterThan;
        public static final enum DateComparisonType DateGreaterThanEquals;
        public static final enum DateComparisonType DateLessThan;
        public static final enum DateComparisonType DateLessThanEquals;
        public static final enum DateComparisonType DateNotEquals;

        static {
            DateComparisonType.DateEquals = new DateComparisonType("DateEquals", 0);
            DateComparisonType.DateGreaterThan = new DateComparisonType("DateGreaterThan", 1);
            DateComparisonType.DateGreaterThanEquals = new DateComparisonType("DateGreaterThanEquals", 2);
            DateComparisonType.DateLessThan = new DateComparisonType("DateLessThan", 3);
            DateComparisonType.DateLessThanEquals = new DateComparisonType("DateLessThanEquals", 4);
            DateComparisonType.DateNotEquals = new DateComparisonType("DateNotEquals", 5);
            DateComparisonType.$VALUES = new DateComparisonType[]{DateComparisonType.DateEquals, DateComparisonType.DateGreaterThan, DateComparisonType.DateGreaterThanEquals, DateComparisonType.DateLessThan, DateComparisonType.DateLessThanEquals, DateComparisonType.DateNotEquals};
        }

        private DateComparisonType(String s, int v) {
        }

        public static DateComparisonType valueOf(String s) {
        }

        public static DateComparisonType[] values() {
        }
    }

    public DateCondition(DateComparisonType dateCondition$DateComparisonType0, Date date0) {
    }
}

