package org.parboiled.matchers;

import java.util.List;
import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.matchervisitors.MatcherVisitor;

public class MemoMismatchesMatcher implements Matcher {
    private final Matcher inner;

    public MemoMismatchesMatcher(Rule rule0) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public Object accept(MatcherVisitor matcherVisitor0) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean areMismatchesMemoed() {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean areSubnodesSuppressed() {
    }

    @Override  // org.parboiled.trees.GraphNode
    public List getChildren() {
        return this.inner.getChildren();
    }

    @Override  // org.parboiled.matchers.Matcher
    public String getLabel() {
        return this.inner.getLabel();
    }

    @Override  // org.parboiled.matchers.Matcher
    public MatcherContext getSubContext(MatcherContext matcherContext0) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public Object getTag() {
        return this.inner.getTag();
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean hasCustomLabel() {
        return this.inner.hasCustomLabel();
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean isNodeSkipped() {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean isNodeSuppressed() {
        return this.inner.isNodeSuppressed();
    }

    @Override  // org.parboiled.Rule
    public Rule label(String s) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean match(MatcherContext matcherContext0) {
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

    @Override
    public String toString() {
        return this.inner.toString();
    }

    public static Matcher unwrap(Matcher matcher0) {
    }
}

