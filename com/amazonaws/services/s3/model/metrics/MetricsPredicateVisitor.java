package com.amazonaws.services.s3.model.metrics;

public interface MetricsPredicateVisitor {
    void visit(MetricsAndOperator arg1);

    void visit(MetricsPrefixPredicate arg1);

    void visit(MetricsTagPredicate arg1);
}

