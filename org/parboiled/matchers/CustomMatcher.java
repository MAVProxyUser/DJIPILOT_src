package org.parboiled.matchers;

import org.parboiled.Rule;
import org.parboiled.matchervisitors.MatcherVisitor;

public abstract class CustomMatcher extends AbstractMatcher {
    protected CustomMatcher(String s) {
    }

    protected CustomMatcher(Rule rule0, String s) {
    }

    protected CustomMatcher(Rule[] arr_rule, String s) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public Object accept(MatcherVisitor matcherVisitor0) {
    }

    public abstract boolean canMatchEmpty();

    public abstract char getStarterChar();

    public abstract boolean isSingleCharMatcher();

    public abstract boolean isStarterChar(char arg1);
}

