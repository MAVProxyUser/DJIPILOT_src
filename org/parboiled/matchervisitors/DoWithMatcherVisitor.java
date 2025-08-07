package org.parboiled.matchervisitors;

import java.util.List;
import java.util.Set;
import org.parboiled.matchers.AbstractMatcher;
import org.parboiled.matchers.FirstOfMatcher;
import org.parboiled.matchers.Matcher;
import org.parboiled.matchers.OneOrMoreMatcher;
import org.parboiled.matchers.OptionalMatcher;
import org.parboiled.matchers.SequenceMatcher;
import org.parboiled.matchers.TestMatcher;
import org.parboiled.matchers.TestNotMatcher;
import org.parboiled.matchers.ZeroOrMoreMatcher;

public class DoWithMatcherVisitor extends DefaultMatcherVisitor {
    public interface Action {
        void process(Matcher arg1);
    }

    private final Action action;
    private final Set visited;

    public DoWithMatcherVisitor(Action doWithMatcherVisitor$Action0) {
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object defaultValue(AbstractMatcher abstractMatcher0) {
    }

    public Void defaultValue(AbstractMatcher abstractMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(FirstOfMatcher firstOfMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(OneOrMoreMatcher oneOrMoreMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(OptionalMatcher optionalMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(SequenceMatcher sequenceMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(TestMatcher testMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(TestNotMatcher testNotMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
    public Object visit(ZeroOrMoreMatcher zeroOrMoreMatcher0) {
    }

    public Void visit(FirstOfMatcher firstOfMatcher0) {
        if(!this.visited.contains(firstOfMatcher0)) {
            this.visited.add(firstOfMatcher0);
            List list0 = firstOfMatcher0.getChildren();
            int v1 = list0.size();
            for(int v = 0; v < v1; ++v) {
                ((Matcher)list0.get(v)).accept(this);
            }
            this.action.process(firstOfMatcher0);
        }
        return null;
    }

    public Void visit(OneOrMoreMatcher oneOrMoreMatcher0) {
    }

    public Void visit(OptionalMatcher optionalMatcher0) {
    }

    public Void visit(SequenceMatcher sequenceMatcher0) {
    }

    public Void visit(TestMatcher testMatcher0) {
    }

    public Void visit(TestNotMatcher testNotMatcher0) {
    }

    public Void visit(ZeroOrMoreMatcher zeroOrMoreMatcher0) {
        if(!this.visited.contains(zeroOrMoreMatcher0)) {
            this.visited.add(zeroOrMoreMatcher0);
            zeroOrMoreMatcher0.subMatcher.accept(this);
            this.action.process(zeroOrMoreMatcher0);
        }
        return null;
    }
}

