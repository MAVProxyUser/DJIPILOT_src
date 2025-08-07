package com.amazonaws.services.cognitoidentity.model;

import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MappingRuleMatchType extends Enum {
    private static final MappingRuleMatchType[] $VALUES;
    public static final enum MappingRuleMatchType Contains;
    public static final enum MappingRuleMatchType Equals;
    public static final enum MappingRuleMatchType NotEqual;
    public static final enum MappingRuleMatchType StartsWith;
    private static final Map enumMap;
    private String value;

    static {
    }

    private MappingRuleMatchType(String s, int v, String s1) {
    }

    public static MappingRuleMatchType fromValue(String s) {
        if(s != null && !s.isEmpty()) {
            if(MappingRuleMatchType.enumMap.containsKey(s)) {
                return (MappingRuleMatchType)MappingRuleMatchType.enumMap.get(s);
            }
            throw new IllegalArgumentException("Cannot create enum from " + s + " value!");
        }
        throw new IllegalArgumentException("Value cannot be null or empty!");
    }

    @Override
    public String toString() {
        return this.value;
    }

    public static MappingRuleMatchType valueOf(String s) {
    }

    public static MappingRuleMatchType[] values() {
    }
}

