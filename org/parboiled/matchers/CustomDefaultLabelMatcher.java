package org.parboiled.matchers;

import org.parboiled.Rule;

abstract class CustomDefaultLabelMatcher extends AbstractMatcher {
    private String defaultLabel;

    protected CustomDefaultLabelMatcher(Rule rule0, String s) {
    }

    protected CustomDefaultLabelMatcher(Rule[] arr_rule, String s) {
    }

    public CustomDefaultLabelMatcher defaultLabel(String s) {
    }

    @Override  // org.parboiled.matchers.AbstractMatcher
    public String getLabel() {
    }

    @Override  // org.parboiled.matchers.AbstractMatcher
    public boolean hasCustomLabel() {
    }
}

