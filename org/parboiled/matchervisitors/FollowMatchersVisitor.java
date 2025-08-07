package org.parboiled.matchervisitors;

import java.util.ArrayList;
import java.util.List;
import org.parboiled.MatcherContext;
import org.parboiled.matchers.AbstractMatcher;
import org.parboiled.matchers.OneOrMoreMatcher;
import org.parboiled.matchers.SequenceMatcher;
import org.parboiled.matchers.ZeroOrMoreMatcher;

public class FollowMatchersVisitor extends DefaultMatcherVisitor {
    private final CanMatchEmptyVisitor canMatchEmptyVisitor;
    private MatcherContext context;
    private final List followMatchers;

    public FollowMatchersVisitor() {
        this.canMatchEmptyVisitor = new CanMatchEmptyVisitor();
        this.followMatchers = new ArrayList();
    }

    public Boolean defaultValue(AbstractMatcher abstractMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object defaultValue(AbstractMatcher abstractMatcher0) {
    }

    public List getFollowMatchers(MatcherContext matcherContext0) {
    }

    public Boolean visit(OneOrMoreMatcher oneOrMoreMatcher0) {
    }

    public Boolean visit(SequenceMatcher sequenceMatcher0) {
    }

    public Boolean visit(ZeroOrMoreMatcher zeroOrMoreMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(OneOrMoreMatcher oneOrMoreMatcher0) {
        return this.visit(oneOrMoreMatcher0);
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(SequenceMatcher sequenceMatcher0) {
        return this.visit(sequenceMatcher0);
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(ZeroOrMoreMatcher zeroOrMoreMatcher0) {
    }
}

