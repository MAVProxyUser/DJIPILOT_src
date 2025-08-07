package org.parboiled.matchers;

import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.matchervisitors.MatcherVisitor;

public class TestMatcher extends CustomDefaultLabelMatcher {
    public final Matcher subMatcher;

    public TestMatcher(Rule rule0) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public Object accept(MatcherVisitor matcherVisitor0) {
    }

    @Override  // org.parboiled.matchers.CustomDefaultLabelMatcher
    public String getLabel() {
        return super.getLabel();
    }

    @Override  // org.parboiled.matchers.CustomDefaultLabelMatcher
    public boolean hasCustomLabel() {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean match(MatcherContext matcherContext0) {
    }
}

