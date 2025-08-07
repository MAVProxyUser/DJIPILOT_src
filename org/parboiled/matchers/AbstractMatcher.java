package org.parboiled.matchers;

import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.trees.ImmutableGraphNode;

public abstract class AbstractMatcher extends ImmutableGraphNode implements Cloneable, Matcher {
    private String label;
    private boolean nodeSkipped;
    private boolean nodeSuppressed;
    private boolean subnodesSuppressed;
    private Object tag;

    public AbstractMatcher(String s) {
    }

    public AbstractMatcher(Rule rule0, String s) {
    }

    public AbstractMatcher(Rule[] arr_rule, String s) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean areMismatchesMemoed() {
        return false;
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean areSubnodesSuppressed() {
        return this.subnodesSuppressed;
    }

    private AbstractMatcher createClone() {
    }

    @Override  // org.parboiled.matchers.Matcher
    public String getLabel() {
    }

    @Override  // org.parboiled.matchers.Matcher
    public MatcherContext getSubContext(MatcherContext matcherContext0) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public Object getTag() {
        return this.tag;
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean hasCustomLabel() {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean isNodeSkipped() {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean isNodeSuppressed() {
    }

    @Override  // org.parboiled.Rule
    public Rule label(String s) {
    }

    public AbstractMatcher label(String s) {
    }

    @Override  // org.parboiled.Rule
    public Rule memoMismatches() {
    }

    @Override  // org.parboiled.matchers.Matcher
    public void setTag(Object object0) {
    }

    @Override  // org.parboiled.Rule
    public Rule skipNode() {
    }

    @Override  // org.parboiled.Rule
    public Rule suppressNode() {
    }

    @Override  // org.parboiled.Rule
    public Rule suppressSubnodes() {
    }

    private static Matcher[] toMatchers(Rule[] arr_rule) {
    }

    @Override
    public String toString() {
    }
}

