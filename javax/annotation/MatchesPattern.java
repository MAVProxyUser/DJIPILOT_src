package javax.annotation;

import java.lang.annotation.Annotation;
import javax.annotation.meta.TypeQualifierValidator;
import javax.annotation.meta.When;

public @interface MatchesPattern {
    public static class Checker implements TypeQualifierValidator {
        @Override  // javax.annotation.meta.TypeQualifierValidator
        public When Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0, Object object0) {
        }

        public When Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MatchesPattern matchesPattern0, Object object0) {
        }
    }

    int flags();

    @RegEx
    String value();
}

