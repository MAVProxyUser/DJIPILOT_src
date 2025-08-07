package org.parboiled.matchers;

import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.matchervisitors.MatcherVisitor;

public class TestNotMatcher extends CustomDefaultLabelMatcher {
    public final Matcher subMatcher;

    public TestNotMatcher(Rule rule0) {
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
        int v = matcherContext0.getCurrentIndex();
        Object object0 = matcherContext0.getValueStack().takeSnapshot();
        if(this.subMatcher.getSubContext(matcherContext0).runMatcher()) {
            return false;
        }
        matcherContext0.setCurrentIndex(v);
        matcherContext0.getValueStack().restoreSnapshot(object0);
        return true;
    }
}

