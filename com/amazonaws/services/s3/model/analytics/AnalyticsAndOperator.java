package com.amazonaws.services.s3.model.analytics;

import java.util.List;

public class AnalyticsAndOperator extends AnalyticsNAryOperator {
    public AnalyticsAndOperator(List list0) {
        super(list0);
    }

    @Override  // com.amazonaws.services.s3.model.analytics.AnalyticsFilterPredicate
    public void accept(AnalyticsPredicateVisitor analyticsPredicateVisitor0) {
    }

    @Override  // com.amazonaws.services.s3.model.analytics.AnalyticsNAryOperator
    public List getOperands() {
        return super.getOperands();
    }
}

