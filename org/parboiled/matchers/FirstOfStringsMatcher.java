package org.parboiled.matchers;

import org.parboiled.MatcherContext;
import org.parboiled.Rule;

public class FirstOfStringsMatcher extends FirstOfMatcher {
    static class Record {
        final char[] chars;
        final boolean complete;
        final Record[] subs;

        private Record(char[] arr_c, Record[] arr_firstOfStringsMatcher$Record, boolean z) {
        }

        Record(char[] arr_c, Record[] arr_firstOfStringsMatcher$Record, boolean z, org.parboiled.matchers.FirstOfStringsMatcher.1 firstOfStringsMatcher$10) {
        }
    }

    private final Record root;
    public final char[][] strings;

    public FirstOfStringsMatcher(Rule[] arr_rule, char[][] arr2_c) {
    }

    static Record createRecord(int v, char[][] arr2_c) {
    }

    @Override  // org.parboiled.matchers.FirstOfMatcher
    public boolean match(MatcherContext matcherContext0) {
    }

    private static void verify(char[][] arr2_c) {
    }

    class org.parboiled.matchers.FirstOfStringsMatcher.1 {
    }

}

