package javax.annotation;

import javax.annotation.meta.When;

public @interface Syntax {
    String value();

    When when();
}

