package org.parboiled.matchers;

import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.common.Preconditions;

public class StringMatcher extends SequenceMatcher {
    public final char[] characters;

    public StringMatcher(Rule[] arr_rule, char[] arr_c) {
        super(((Rule[])Preconditions.checkArgNotNull(arr_rule, "charMatchers")));
        this.characters = arr_c;
    }

    @Override  // org.parboiled.matchers.SequenceMatcher
    public String getLabel() {
        return super.getLabel() == null ? '\"' + String.valueOf(this.characters) + '\"' : super.getLabel();
    }

    @Override  // org.parboiled.matchers.SequenceMatcher
    public boolean hasCustomLabel() {
        return true;
    }

    @Override  // org.parboiled.matchers.SequenceMatcher
    public boolean match(MatcherContext matcherContext0) {
        if(!matcherContext0.fastStringMatching()) {
            return super.match(matcherContext0);
        }
        if(!matcherContext0.getInputBuffer().test(matcherContext0.getCurrentIndex(), this.characters)) {
            return false;
        }
        matcherContext0.advanceIndex(this.characters.length);
        matcherContext0.createNode();
        return true;
    }
}

