package com.amazonaws.services.s3.model.lifecycle;

import java.util.List;

public final class LifecycleAndOperator extends LifecycleNAryOperator {
    public LifecycleAndOperator(List list0) {
    }

    @Override  // com.amazonaws.services.s3.model.lifecycle.LifecycleFilterPredicate
    public void accept(LifecyclePredicateVisitor lifecyclePredicateVisitor0) {
        lifecyclePredicateVisitor0.visit(this);
    }

    @Override  // com.amazonaws.services.s3.model.lifecycle.LifecycleNAryOperator
    public List getOperands() {
        return super.getOperands();
    }
}

