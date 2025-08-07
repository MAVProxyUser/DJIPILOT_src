package com.amazonaws.services.s3.model.lifecycle;

public final class LifecyclePrefixPredicate extends LifecycleFilterPredicate {
    private final String prefix;

    public LifecyclePrefixPredicate(String s) {
    }

    @Override  // com.amazonaws.services.s3.model.lifecycle.LifecycleFilterPredicate
    public void accept(LifecyclePredicateVisitor lifecyclePredicateVisitor0) {
    }

    public String getPrefix() {
    }
}

