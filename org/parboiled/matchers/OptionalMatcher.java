package org.parboiled.matchers;

import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.matchervisitors.MatcherVisitor;

public class OptionalMatcher extends CustomDefaultLabelMatcher {
    public final Matcher subMatcher;

    public OptionalMatcher(Rule rule0) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public Object accept(MatcherVisitor matcherVisitor0) {
    }

    @Override  // org.parboiled.matchers.CustomDefaultLabelMatcher
    public String getLabel() {
    }

    @Override  // org.parboiled.matchers.CustomDefaultLabelMatcher
    public boolean hasCustomLabel() {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean match(MatcherContext matcherContext0) {
        this.subMatcher.getSubContext(matcherContext0).runMatcher();
        matcherContext0.createNode();
        return true;
    }
}

