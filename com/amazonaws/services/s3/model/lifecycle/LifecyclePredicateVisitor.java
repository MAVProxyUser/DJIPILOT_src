package com.amazonaws.services.s3.model.lifecycle;

public interface LifecyclePredicateVisitor {
    void visit(LifecycleAndOperator arg1);

    void visit(LifecyclePrefixPredicate arg1);

    void visit(LifecycleTagPredicate arg1);
}

