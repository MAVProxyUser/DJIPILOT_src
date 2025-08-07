package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

public class S3KeyFilter implements Serializable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FilterRuleName extends Enum {
        private static final FilterRuleName[] $VALUES;
        public static final enum FilterRuleName Prefix;
        public static final enum FilterRuleName Suffix;

        static {
            FilterRuleName.Prefix = new FilterRuleName("Prefix", 0);
            FilterRuleName.Suffix = new FilterRuleName("Suffix", 1);
            FilterRuleName.$VALUES = new FilterRuleName[]{FilterRuleName.Prefix, FilterRuleName.Suffix};
        }

        private FilterRuleName(String s, int v) {
        }

        public FilterRule newRule() {
            return new FilterRule().withName(this.toString());
        }

        public FilterRule newRule(String s) {
        }

        public static FilterRuleName valueOf(String s) {
        }

        public static FilterRuleName[] values() {
        }
    }

    private List filterRules;

    public void addFilterRule(FilterRule filterRule0) {
    }

    public List getFilterRules() {
    }

    public void setFilterRules(List list0) {
    }

    public S3KeyFilter withFilterRules(List list0) {
    }

    public S3KeyFilter withFilterRules(FilterRule[] arr_filterRule) {
        this.setFilterRules(Arrays.asList(arr_filterRule));
        return this;
    }
}

