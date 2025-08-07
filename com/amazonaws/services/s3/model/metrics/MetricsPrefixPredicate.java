package com.amazonaws.services.s3.model.metrics;

public final class MetricsPrefixPredicate extends MetricsFilterPredicate {
    private final String prefix;

    public MetricsPrefixPredicate(String s) {
    }

    @Override  // com.amazonaws.services.s3.model.metrics.MetricsFilterPredicate
    public void accept(MetricsPredicateVisitor metricsPredicateVisitor0) {
    }

    public String getPrefix() {
        return this.prefix;
    }
}

