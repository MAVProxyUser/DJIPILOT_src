package org.parboiled.matchers;

import java.util.List;
import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.matchervisitors.MatcherVisitor;

public class ProxyMatcher implements Cloneable, Matcher {
    private boolean dirty;
    private String label;
    private boolean memoMismatches;
    private boolean nodeSkipped;
    private boolean nodeSuppressed;
    private boolean subnodesSuppressed;
    private Matcher target;

    @Override  // org.parboiled.matchers.Matcher
    public Object accept(MatcherVisitor matcherVisitor0) {
    }

    private void apply() {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean areMismatchesMemoed() {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean areSubnodesSuppressed() {
    }

    public void arm(Matcher matcher0) {
    }

    private ProxyMatcher createClone() {
    }

    @Override  // org.parboiled.trees.GraphNode
    public List getChildren() {
    }

    @Override  // org.parboiled.matchers.Matcher
    public String getLabel() {
    }

    @Override  // org.parboiled.matchers.Matcher
    public MatcherContext getSubContext(MatcherContext matcherContext0) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public Object getTag() {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean hasCustomLabel() {
        if(this.dirty) {
            this.apply();
        }
        return this.target.hasCustomLabel();
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean isNodeSkipped() {
        if(this.dirty) {
            this.apply();
        }
        return this.target.isNodeSkipped();
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean isNodeSuppressed() {
    }

    @Override  // org.parboiled.Rule
    public Rule label(String s) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public boolean match(MatcherContext matcherContext0) {
    }

    @Override  // org.parboiled.Rule
    public Rule memoMismatches() {
        Matcher matcher0 = this.target;
        if(matcher0 == null) {
            this.setMemoMismatches(true);
            return this;
        }
        this.target = (Matcher)ProxyMatcher.unwrap(matcher0).memoMismatches();
        this.setMemoMismatches(false);
        return this.target;
    }

    public void setLabel(String s) {
    }

    private void setMemoMismatches(boolean z) {
    }

    private void setNodeSkipped(boolean z) {
    }

    private void setNodeSuppressed(boolean z) {
    }

    private void setSubnodesSuppressed(boolean z) {
    }

    @Override  // org.parboiled.matchers.Matcher
    public void setTag(Object object0) {
    }

    @Override  // org.parboiled.Rule
    public Rule skipNode() {
    }

    @Override  // org.parboiled.Rule
    public Rule suppressNode() {
        Matcher matcher0 = this.target;
        if(matcher0 == null) {
            this.setNodeSuppressed(true);
            return this;
        }
        this.target = (Matcher)ProxyMatcher.unwrap(matcher0).suppressNode();
        this.setNodeSuppressed(false);
        return this.target;
    }

    @Override  // org.parboiled.Rule
    public Rule suppressSubnodes() {
    }

    @Override
    public String toString() {
    }

    public static Matcher unwrap(Matcher matcher0) {
        if((matcher0 instanceof ProxyMatcher)) {
            if(((ProxyMatcher)matcher0).dirty) {
                ((ProxyMatcher)matcher0).apply();
            }
            return ((ProxyMatcher)matcher0).target;
        }
        return matcher0;
    }

    private void updateDirtyFlag() {
    }
}

