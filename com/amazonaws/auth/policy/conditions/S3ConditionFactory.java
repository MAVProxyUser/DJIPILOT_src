package com.amazonaws.auth.policy.conditions;

import com.amazonaws.auth.policy.Condition;
import com.amazonaws.services.s3.model.CannedAccessControlList;

public final class S3ConditionFactory {
    public static final String CANNED_ACL_CONDITION_KEY;
    public static final String COPY_SOURCE_CONDITION_KEY;
    public static final String DELIMITER_CONDITION_KEY;
    public static final String LOCATION_CONSTRAINT_CONDITION_KEY;
    public static final String MAX_KEYS_CONDITION_KEY;
    public static final String METADATA_DIRECTIVE_CONDITION_KEY;
    public static final String PREFIX_CONDITION_KEY;
    public static final String VERSION_ID_CONDITION_KEY;

    public static Condition newCannedACLCondition(CannedAccessControlList cannedAccessControlList0) {
    }
}

