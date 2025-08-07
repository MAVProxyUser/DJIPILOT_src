package org.parboiled.support;

import org.parboiled.Node;
import org.parboiled.common.Predicate;
import org.parboiled.common.StringUtils;

public class LabelPrefixPredicate implements Predicate {
    private final String labelPrefix;

    public LabelPrefixPredicate(String s) {
    }

    @Override  // org.parboiled.common.Predicate
    public boolean apply(Object object0) {
    }

    public boolean apply(Node node0) {
        return node0 != null && (StringUtils.startsWith(node0.getLabel(), this.labelPrefix));
    }
}

