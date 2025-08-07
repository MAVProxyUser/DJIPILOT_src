package dji.internal.util;

import dji.common.util.CommonCallbacks.CompletionCallback;

public abstract class CompletionTester {
    public static final class KeyHolder {
        private int index;
        private String key;

        public KeyHolder(String s, int v) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }
    }

    public CompletionCallback completionCallback;
    public KeyHolder keyHolder;
    public long timeOut;

    public CompletionTester(CompletionCallback commonCallbacks$CompletionCallback0, int v, KeyHolder completionTester$KeyHolder0) {
    }

    public abstract boolean Verify();

    public void addCallback(CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

