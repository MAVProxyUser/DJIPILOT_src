package com.amazonaws.auth.policy.conditions;

import com.amazonaws.auth.policy.Condition;

public final class ConditionFactory {
    public static final String CURRENT_TIME_CONDITION_KEY;
    public static final String EPOCH_TIME_CONDITION_KEY;
    public static final String REFERER_CONDITION_KEY;
    public static final String SECURE_TRANSPORT_CONDITION_KEY;
    public static final String SOURCE_ARN_CONDITION_KEY;
    public static final String SOURCE_IP_CONDITION_KEY;
    public static final String USER_AGENT_CONDITION_KEY;

    public static Condition newRefererCondition(StringComparisonType stringCondition$StringComparisonType0, String s) {
    }

    public static Condition newSecureTransportCondition() {
        return new BooleanCondition("aws:SecureTransport", true);
    }

    public static Condition newSourceArnCondition(String s) {
    }

    public static Condition newUserAgentCondition(StringComparisonType stringCondition$StringComparisonType0, String s) {
    }
}

