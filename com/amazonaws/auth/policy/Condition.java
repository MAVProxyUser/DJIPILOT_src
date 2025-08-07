package com.amazonaws.auth.policy;

import java.util.List;

public class Condition {
    protected String conditionKey;
    protected String type;
    protected List values;

    public String getConditionKey() {
    }

    public String getType() {
        return this.type;
    }

    public List getValues() {
    }

    public void setConditionKey(String s) {
    }

    public void setType(String s) {
    }

    public void setValues(List list0) {
    }

    public Condition withConditionKey(String s) {
    }

    public Condition withType(String s) {
    }

    public Condition withValues(List list0) {
        this.setValues(list0);
        return this;
    }

    public Condition withValues(String[] arr_s) {
    }
}

