package com.amazonaws.auth.policy;

import java.util.Collection;
import java.util.List;

public class Policy {
    private static final String DEFAULT_POLICY_VERSION;
    private String id;
    private List statements;
    private String version;

    public Policy() {
    }

    public Policy(String s) {
    }

    public Policy(String s, Collection collection0) {
        this(s);
        this.setStatements(collection0);
    }

    private void assignUniqueStatementIds() {
    }

    public static Policy fromJson(String s) {
    }

    public String getId() {
    }

    public Collection getStatements() {
    }

    public String getVersion() {
    }

    public void setId(String s) {
    }

    public void setStatements(Collection collection0) {
    }

    public String toJson() {
    }

    public Policy withId(String s) {
        this.setId(s);
        return this;
    }

    public Policy withStatements(Statement[] arr_statement) {
    }
}

