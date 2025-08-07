package com.amazonaws.services.s3.model.analytics;

public final class AnalyticsPrefixPredicate extends AnalyticsFilterPredicate {
    private final String prefix;

    public AnalyticsPrefixPredicate(String s) {
    }

    @Override  // com.amazonaws.services.s3.model.analytics.AnalyticsFilterPredicate
    public void accept(AnalyticsPredicateVisitor analyticsPredicateVisitor0) {
    }

    public String getPrefix() {
        return this.prefix;
    }
}

