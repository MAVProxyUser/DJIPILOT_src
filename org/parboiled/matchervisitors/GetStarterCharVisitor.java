package org.parboiled.matchervisitors;

import org.parboiled.matchers.AnyMatcher;
import org.parboiled.matchers.AnyOfMatcher;
import org.parboiled.matchers.CharIgnoreCaseMatcher;
import org.parboiled.matchers.CharMatcher;
import org.parboiled.matchers.CharRangeMatcher;
import org.parboiled.matchers.CustomMatcher;

public class GetStarterCharVisitor extends DefaultMatcherVisitor {
    public Character visit(AnyMatcher anyMatcher0) {
    }

    public Character visit(AnyOfMatcher anyOfMatcher0) {
    }

    public Character visit(CharIgnoreCaseMatcher charIgnoreCaseMatcher0) {
    }

    public Character visit(CharMatcher charMatcher0) {
    }

    public Character visit(CharRangeMatcher charRangeMatcher0) {
    }

    public Character visit(CustomMatcher customMatcher0) {
        return Character.valueOf(customMatcher0.getStarterChar());
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(AnyMatcher anyMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(AnyOfMatcher anyOfMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(CharIgnoreCaseMatcher charIgnoreCaseMatcher0) {
        return this.visit(charIgnoreCaseMatcher0);
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(CharMatcher charMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(CharRangeMatcher charRangeMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(CustomMatcher customMatcher0) {
    }
}

