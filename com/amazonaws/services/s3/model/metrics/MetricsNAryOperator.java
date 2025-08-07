package com.amazonaws.services.s3.model.metrics;

import java.util.List;

abstract class MetricsNAryOperator extends MetricsFilterPredicate {
    private final List operands;

    public MetricsNAryOperator(List list0) {
    }

    public List getOperands() {
    }
}

