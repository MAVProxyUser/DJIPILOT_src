package org.parboiled.matchers;

import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.common.Preconditions;
import org.parboiled.errors.GrammarException;
import org.parboiled.matchervisitors.MatcherVisitor;

public class OneOrMoreMatcher extends CustomDefaultLabelMatcher {
    public final Matcher subMatcher;

    public OneOrMoreMatcher(Rule rule0) {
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
        if(!this.subMatcher.getSubContext(matcherContext0).runMatcher()) {
            return false;
        }
        int v = matcherContext0.getCurrentIndex();
        while(this.subMatcher.getSubContext(matcherContext0).runMatcher()) {
            int v1 = matcherContext0.getCurrentIndex();
            if(v1 != v) {
                v = v1;
                continue;
            }
            throw new GrammarException("The inner rule of OneOrMore rule \'%s\' must not allow empty matches", new Object[]{matcherContext0.getPath()});
        }
        matcherContext0.createNode();
        return true;
    }
}

