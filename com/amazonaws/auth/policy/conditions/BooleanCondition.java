package com.amazonaws.auth.policy.conditions;

import com.amazonaws.auth.policy.Condition;
import java.util.Arrays;

public class BooleanCondition extends Condition {
    public BooleanCondition(String s, boolean z) {
        this.type = "Bool";
        this.conditionKey = s;
        this.values = Arrays.asList(new String[]{Boolean.toString(z)});
    }
}

