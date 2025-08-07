package org.parboiled.matchers;

import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.common.Preconditions;
import org.parboiled.matchervisitors.MatcherVisitor;

public class ZeroOrMoreMatcher extends CustomDefaultLabelMatcher {
    public final Matcher subMatcher;

    public ZeroOrMoreMatcher(Rule rule0) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public Object accept(MatcherVisitor matcherVisitor0) {
        Preconditions.checkArgNotNull(matcherVisitor0, "visitor");
        return matcherVisitor0.visit(this);
    }

    @Override  // org.parboiled.matchers.CustomDefaultLabelMatcher
    public String getLabel() {
    }

    @Override  // org.parboiled.matchers.CustomDefaultLabelMatcher
    public boolean hasCustomLabel() {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean match(MatcherContext matcherContext0) {
    }
}

