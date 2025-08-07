package com.amazonaws.services.s3.model.analytics;

import com.amazonaws.services.s3.model.Tag;

public final class AnalyticsTagPredicate extends AnalyticsFilterPredicate {
    private final Tag tag;

    public AnalyticsTagPredicate(Tag tag0) {
    }

    @Override  // com.amazonaws.services.s3.model.analytics.AnalyticsFilterPredicate
    public void accept(AnalyticsPredicateVisitor analyticsPredicateVisitor0) {
    }

    public Tag getTag() {
    }
}

