package javax.annotation;

import java.lang.annotation.Annotation;
import javax.annotation.meta.TypeQualifierValidator;
import javax.annotation.meta.When;

public @interface Nonnegative {
    public static class Checker implements TypeQualifierValidator {
        @Override  // javax.annotation.meta.TypeQualifierValidator
        public When Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0, Object object0) {
        }

        public When Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Nonnegative nonnegative0, Object object0) {
            if(!(object0 instanceof Number)) {
                return When.NEVER;
            }
            if((((Number)object0) instanceof Long)) {
                return ((Number)object0).longValue() < 0L ? When.NEVER : When.ALWAYS;
            }
            if((((Number)object0) instanceof Double)) {
                return ((Number)object0).doubleValue() < 0.0 ? When.NEVER : When.ALWAYS;
            }
            if((((Number)object0) instanceof Float)) {
                return ((Number)object0).floatValue() < 0.0f ? When.NEVER : When.ALWAYS;
            }
            return ((Number)object0).intValue() >= 0 ? When.ALWAYS : When.NEVER;
        }
    }

    When when();
}

