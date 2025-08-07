package org.parboiled;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.parboiled.matchers.ActionMatcher;
import org.parboiled.matchers.AnyMatcher;
import org.parboiled.matchers.AnyOfMatcher;
import org.parboiled.matchers.CharIgnoreCaseMatcher;
import org.parboiled.matchers.CharMatcher;
import org.parboiled.matchers.CharRangeMatcher;
import org.parboiled.matchers.CustomMatcher;
import org.parboiled.matchers.EmptyMatcher;
import org.parboiled.matchers.FirstOfMatcher;
import org.parboiled.matchers.Matcher;
import org.parboiled.matchers.NothingMatcher;
import org.parboiled.matchers.OneOrMoreMatcher;
import org.parboiled.matchers.OptionalMatcher;
import org.parboiled.matchers.SequenceMatcher;
import org.parboiled.matchers.TestMatcher;
import org.parboiled.matchers.TestNotMatcher;
import org.parboiled.matchers.ZeroOrMoreMatcher;
import org.parboiled.matchervisitors.MatcherVisitor;

public class ParserStatistics implements MatcherVisitor {
    private final Set actionClasses;
    private final Set actions;
    private final Set anyMatchers;
    private final Set anyOfMatchers;
    private final Set charIgnoreCaseMatchers;
    private final Set charMatchers;
    private final Set charRangeMatchers;
    private final Set customMatchers;
    private final Set emptyMatchers;
    private final Set firstOfMatchers;
    private final Set firstOfStringMatchers;
    private final Set memoMismatchesMatchers;
    private final Set nothingMatchers;
    private final Set oneOrMoreMatchers;
    private final Set optionalMatchers;
    private final Set proxyMatchers;
    private final Matcher root;
    private final Set sequenceMatchers;
    private final Set stringMatchers;
    private final Set testMatchers;
    private final Set testNotMatchers;
    private int totalRules;
    private final Set varFramingMatchers;
    private final Set zeroOrMoreMatchers;

    private ParserStatistics(Matcher matcher0) {
    }

    private void countSpecials(Matcher matcher0) {
    }

    public static ParserStatistics generateFor(Rule rule0) {
    }

    public Set getActionClasses() {
        return this.actionClasses;
    }

    public Set getActions() {
    }

    public Set getAnyMatchers() {
    }

    public Set getAnyOfMatchers() {
    }

    public Set getCharIgnoreCaseMatchers() {
    }

    public Set getCharMatchers() {
    }

    public Set getCharRangeMatchers() {
        return this.charRangeMatchers;
    }

    public Set getCustomMatchers() {
    }

    public Set getEmptyMatchers() {
    }

    public Set getFirstOfMatchers() {
    }

    public Set getFirstOfStringMatchers() {
    }

    public Set getMemoMismatchesMatchers() {
    }

    public Set getNothingMatchers() {
    }

    public Set getOneOrMoreMatchers() {
    }

    public Set getOptionalMatchers() {
    }

    public Set getProxyMatchers() {
        return this.proxyMatchers;
    }

    public Rule getRootRule() {
    }

    public Set getSequenceMatchers() {
    }

    public Set getStringMatchers() {
    }

    public Set getTestMatchers() {
        return this.testMatchers;
    }

    public Set getTestNotMatchers() {
    }

    public int getTotalRules() {
        return this.totalRules;
    }

    public Set getVarFramingMatchers() {
        return this.varFramingMatchers;
    }

    public Set getZeroOrMoreMatchers() {
    }

    private List printActionClassInstances(Class class0) {
        List list0 = new ArrayList();
        for(Object object0: this.actions) {
            Action action0 = (Action)object0;
            if(!action0.getClass().equals(class0)) {
                continue;
            }
            list0.add(action0.toString());
        }
        Collections.sort(list0);
        return list0;
    }

    public String printActionClassInstances() {
    }

    private List printActionClassLines() {
    }

    @Override
    public String toString() {
    }

    private ParserStatistics visit(Matcher matcher0, Set set0) {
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
        return this.visit(zeroOrMoreMatcher0);
    }

    public ParserStatistics visit(ActionMatcher actionMatcher0) {
    }

    public ParserStatistics visit(AnyMatcher anyMatcher0) {
    }

    public ParserStatistics visit(AnyOfMatcher anyOfMatcher0) {
    }

    public ParserStatistics visit(CharIgnoreCaseMatcher charIgnoreCaseMatcher0) {
    }

    public ParserStatistics visit(CharMatcher charMatcher0) {
    }

    public ParserStatistics visit(CharRangeMatcher charRangeMatcher0) {
    }

    public ParserStatistics visit(CustomMatcher customMatcher0) {
    }

    public ParserStatistics visit(EmptyMatcher emptyMatcher0) {
    }

    public ParserStatistics visit(FirstOfMatcher firstOfMatcher0) {
    }

    public ParserStatistics visit(NothingMatcher nothingMatcher0) {
    }

    public ParserStatistics visit(OneOrMoreMatcher oneOrMoreMatcher0) {
    }

    public ParserStatistics visit(OptionalMatcher optionalMatcher0) {
    }

    public ParserStatistics visit(SequenceMatcher sequenceMatcher0) {
    }

    public ParserStatistics visit(TestMatcher testMatcher0) {
    }

    public ParserStatistics visit(TestNotMatcher testNotMatcher0) {
    }

    public ParserStatistics visit(ZeroOrMoreMatcher zeroOrMoreMatcher0) {
        return this.visit(zeroOrMoreMatcher0, this.zeroOrMoreMatchers);
    }
}

