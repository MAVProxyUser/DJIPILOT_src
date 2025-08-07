package com.amazonaws.services.s3.model.lifecycle;

import java.util.List;

abstract class LifecycleNAryOperator extends LifecycleFilterPredicate {
    private final List operands;

    public LifecycleNAryOperator(List list0) {
    }

    public List getOperands() {
        return this.operands;
    }
}

