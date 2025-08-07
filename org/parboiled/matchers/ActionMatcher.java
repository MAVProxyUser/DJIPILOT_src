package org.parboiled.matchers;

import java.util.List;
import org.parboiled.Action;
import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.matchervisitors.MatcherVisitor;

public class ActionMatcher extends AbstractMatcher {
    public final Action action;
    public final List contextAwares;
    public final boolean skipInPredicates;

    public ActionMatcher(Action action0) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public Object accept(MatcherVisitor matcherVisitor0) {
    }

    @Override  // org.parboiled.matchers.AbstractMatcher
    public MatcherContext getSubContext(MatcherContext matcherContext0) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean match(MatcherContext matcherContext0) {
    }

    @Override  // org.parboiled.matchers.AbstractMatcher
    public Rule suppressNode() {
    }
}

