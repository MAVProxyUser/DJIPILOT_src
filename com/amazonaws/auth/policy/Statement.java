package com.amazonaws.auth.policy;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Statement {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Effect extends Enum {
        private static final Effect[] $VALUES;
        public static final enum Effect Allow;
        public static final enum Effect Deny;

        static {
        }

        private Effect(String s, int v) {
            super(s, v);
        }

        public static Effect valueOf(String s) {
        }

        public static Effect[] values() {
        }
    }

    private List actions;
    private List conditions;
    private Effect effect;
    private String id;
    private List principals;
    private List resources;

    public Statement(Effect statement$Effect0) {
    }

    public List getActions() {
        return this.actions;
    }

    public List getConditions() {
    }

    public Effect getEffect() {
        return this.effect;
    }

    public String getId() {
    }

    public List getPrincipals() {
    }

    public List getResources() {
        return this.resources;
    }

    public void setActions(Collection collection0) {
        this.actions = new ArrayList(collection0);
    }

    public void setConditions(List list0) {
    }

    public void setEffect(Effect statement$Effect0) {
        this.effect = statement$Effect0;
    }

    public void setId(String s) {
    }

    public void setPrincipals(Collection collection0) {
    }

    public void setPrincipals(Principal[] arr_principal) {
    }

    public void setResources(Collection collection0) {
        this.resources = new ArrayList(collection0);
    }

    public Statement withActions(Action[] arr_action) {
    }

    public Statement withConditions(Condition[] arr_condition) {
    }

    public Statement withId(String s) {
    }

    public Statement withPrincipals(Principal[] arr_principal) {
    }

    public Statement withResources(Resource[] arr_resource) {
    }
}

