package com.amazonaws.services.s3.model.analytics;

import java.util.List;

abstract class AnalyticsNAryOperator extends AnalyticsFilterPredicate {
    private final List operands;

    public AnalyticsNAryOperator(List list0) {
    }

    public List getOperands() {
    }
}

