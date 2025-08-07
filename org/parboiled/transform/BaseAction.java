package org.parboiled.transform;

import org.parboiled.SkippableAction;
import org.parboiled.common.Preconditions;

public abstract class BaseAction extends BaseGroupClass implements SkippableAction {
    private boolean skipInPredicates;

    protected BaseAction(String s) {
        super(((String)Preconditions.checkArgNotNull(s, "name")));
    }

    public void setSkipInPredicates() {
    }

    @Override  // org.parboiled.SkippableAction
    public boolean skipInPredicates() {
    }

    @Override  // org.parboiled.transform.BaseGroupClass
    public String toString() {
    }
}

