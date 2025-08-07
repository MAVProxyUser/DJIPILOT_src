package org.parboiled.matchers;

import java.util.List;
import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.matchervisitors.MatcherVisitor;
import org.parboiled.support.Var;

public class VarFramingMatcher implements Matcher {
    private final Matcher inner;
    private final Var[] variables;

    public VarFramingMatcher(Rule rule0, Var[] arr_var) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public Object accept(MatcherVisitor matcherVisitor0) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean areMismatchesMemoed() {
        return this.inner.areMismatchesMemoed();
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
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean isNodeSkipped() {
        return this.inner.isNodeSkipped();
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean isNodeSuppressed() {
        return this.inner.isNodeSuppressed();
    }

    @Override  // org.parboiled.Rule
    public Rule label(String s) {
        return new VarFramingMatcher(this.inner.label(s), this.variables);
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean match(MatcherContext matcherContext0) {
    }

    @Override  // org.parboiled.Rule
    public Rule memoMismatches() {
        return new VarFramingMatcher(this.inner.memoMismatches(), this.variables);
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
    }

    public static Matcher unwrap(Matcher matcher0) {
    }
}

