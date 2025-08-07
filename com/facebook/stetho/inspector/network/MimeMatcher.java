package com.facebook.stetho.inspector.network;

import java.util.ArrayList;

public class MimeMatcher {
    class MimeMatcherRule {
        private final boolean mHasWildcard;
        private final String mMatchPrefix;
        private final Object mResultIfMatched;

        public MimeMatcherRule(MimeMatcher mimeMatcher0, String s, Object object0) {
        }

        public Object getResultIfMatched() {
        }

        public boolean match(String s) {
        }
    }

    private final ArrayList mRuleMap;

    public void addRule(String s, Object object0) {
    }

    public void clear() {
        this.mRuleMap.clear();
    }

    public Object match(String s) {
    }
}

