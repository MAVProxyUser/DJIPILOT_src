package com.amazonaws.services.s3.model.analytics;

public interface AnalyticsPredicateVisitor {
    void visit(AnalyticsAndOperator arg1);

    void visit(AnalyticsPrefixPredicate arg1);

    void visit(AnalyticsTagPredicate arg1);
}

