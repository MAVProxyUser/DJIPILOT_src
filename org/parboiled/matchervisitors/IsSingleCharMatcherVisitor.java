package org.parboiled.matchervisitors;

import org.parboiled.matchers.ActionMatcher;
import org.parboiled.matchers.AnyMatcher;
import org.parboiled.matchers.AnyOfMatcher;
import org.parboiled.matchers.CharIgnoreCaseMatcher;
import org.parboiled.matchers.CharMatcher;
import org.parboiled.matchers.CharRangeMatcher;
import org.parboiled.matchers.CustomMatcher;
import org.parboiled.matchers.EmptyMatcher;
import org.parboiled.matchers.FirstOfMatcher;
import org.parboiled.matchers.NothingMatcher;
import org.parboiled.matchers.OneOrMoreMatcher;
import org.parboiled.matchers.OptionalMatcher;
import org.parboiled.matchers.SequenceMatcher;
import org.parboiled.matchers.TestMatcher;
import org.parboiled.matchers.TestNotMatcher;
import org.parboiled.matchers.ZeroOrMoreMatcher;

public class IsSingleCharMatcherVisitor implements MatcherVisitor {
    public Boolean visit(ActionMatcher actionMatcher0) {
    }

    public Boolean visit(AnyMatcher anyMatcher0) {
    }

    public Boolean visit(AnyOfMatcher anyOfMatcher0) {
    }

    public Boolean visit(CharIgnoreCaseMatcher charIgnoreCaseMatcher0) {
    }

    public Boolean visit(CharMatcher charMatcher0) {
    }

    public Boolean visit(CharRangeMatcher charRangeMatcher0) {
    }

    public Boolean visit(CustomMatcher customMatcher0) {
    }

    public Boolean visit(EmptyMatcher emptyMatcher0) {
    }

    public Boolean visit(FirstOfMatcher firstOfMatcher0) {
    }

    public Boolean visit(NothingMatcher nothingMatcher0) {
        return Boolean.valueOf(false);
    }

    public Boolean visit(OneOrMoreMatcher oneOrMoreMatcher0) {
    }

    public Boolean visit(OptionalMatcher optionalMatcher0) {
    }

    public Boolean visit(SequenceMatcher sequenceMatcher0) {
    }

    public Boolean visit(TestMatcher testMatcher0) {
    }

    public Boolean visit(TestNotMatcher testNotMatcher0) {
    }

    public Boolean visit(ZeroOrMoreMatcher zeroOrMoreMatcher0) {
        return Boolean.valueOf(false);
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(ActionMatcher actionMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(AnyMatcher anyMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(AnyOfMatcher anyOfMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(CharIgnoreCaseMatcher charIgnoreCaseMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(CharMatcher charMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(CharRangeMatcher charRangeMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(CustomMatcher customMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(EmptyMatcher emptyMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(FirstOfMatcher firstOfMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(NothingMatcher nothingMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(OneOrMoreMatcher oneOrMoreMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(OptionalMatcher optionalMatcher0) {
        return this.visit(optionalMatcher0);
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(SequenceMatcher sequenceMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(TestMatcher testMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(TestNotMatcher testNotMatcher0) {
    }

    @Override  // org.parboiled.matchervisitors.MatcherVisitor
    public Object visit(ZeroOrMoreMatcher zeroOrMoreMatcher0) {
    }
}

