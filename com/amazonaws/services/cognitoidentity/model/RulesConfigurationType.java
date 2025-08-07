package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

public class RulesConfigurationType implements Serializable {
    private List rules;

    @Override
    public boolean equals(Object object0) {
    }

    public List getRules() {
    }

    @Override
    public int hashCode() {
        return this.getRules() == null ? 0x1F : 0x1F + this.getRules().hashCode();
    }

    public void setRules(Collection collection0) {
    }

    @Override
    public String toString() {
    }

    public RulesConfigurationType withRules(Collection collection0) {
        this.setRules(collection0);
        return this;
    }

    public RulesConfigurationType withRules(MappingRule[] arr_mappingRule) {
    }
}

