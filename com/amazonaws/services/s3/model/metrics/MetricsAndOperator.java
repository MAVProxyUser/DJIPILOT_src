package com.amazonaws.services.s3.model.metrics;

import java.util.List;

public final class MetricsAndOperator extends MetricsNAryOperator {
    public MetricsAndOperator(List list0) {
    }

    @Override  // com.amazonaws.services.s3.model.metrics.MetricsFilterPredicate
    public void accept(MetricsPredicateVisitor metricsPredicateVisitor0) {
    }

    @Override  // com.amazonaws.services.s3.model.metrics.MetricsNAryOperator
    public List getOperands() {
    }
}

