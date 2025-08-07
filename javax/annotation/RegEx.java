package javax.annotation;

import java.lang.annotation.Annotation;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.meta.TypeQualifierValidator;
import javax.annotation.meta.When;

public @interface RegEx {
    public static class Checker implements TypeQualifierValidator {
        @Override  // javax.annotation.meta.TypeQualifierValidator
        public When Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0, Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((RegEx)annotation0), object0);
        }

        public When Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RegEx regEx0, Object object0) {
            if(!(object0 instanceof String)) {
                return When.NEVER;
            }
            try {
                Pattern.compile(((String)object0));
                return When.ALWAYS;
            }
            catch(PatternSyntaxException unused_ex) {
                return When.NEVER;
            }
        }
    }

    When when();
}

