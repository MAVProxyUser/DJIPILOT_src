package org.parboiled.matchers;

import org.parboiled.MatcherContext;
import org.parboiled.common.Preconditions;
import org.parboiled.matchervisitors.MatcherVisitor;
import org.parboiled.support.Characters;

public class AnyOfMatcher extends AbstractMatcher {
    public final Characters characters;

    public AnyOfMatcher(Characters characters0) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public Object accept(MatcherVisitor matcherVisitor0) {
        Preconditions.checkArgNotNull(matcherVisitor0, "visitor");
        return matcherVisitor0.visit(this);
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean match(MatcherContext matcherContext0) {
        if(!this.characters.contains(matcherContext0.getCurrentChar())) {
            return false;
        }
        matcherContext0.advanceIndex(1);
        matcherContext0.createNode();
        return true;
    }
}

