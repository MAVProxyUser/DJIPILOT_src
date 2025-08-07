package javax.annotation;

import java.lang.annotation.Annotation;
import javax.annotation.meta.TypeQualifierValidator;
import javax.annotation.meta.When;

public @interface Nonnull {
    public static class Checker implements TypeQualifierValidator {
        @Override  // javax.annotation.meta.TypeQualifierValidator
        public When Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0, Object object0) {
        }

        public When Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Nonnull nonnull0, Object object0) {
        }
    }

    When when();
}

