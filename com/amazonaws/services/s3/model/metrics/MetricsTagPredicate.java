package com.amazonaws.services.s3.model.metrics;

import com.amazonaws.services.s3.model.Tag;

public final class MetricsTagPredicate extends MetricsFilterPredicate {
    private final Tag tag;

    public MetricsTagPredicate(Tag tag0) {
        this.tag = tag0;
    }

    @Override  // com.amazonaws.services.s3.model.metrics.MetricsFilterPredicate
    public void accept(MetricsPredicateVisitor metricsPredicateVisitor0) {
    }

    public Tag getTag() {
        return this.tag;
    }
}

