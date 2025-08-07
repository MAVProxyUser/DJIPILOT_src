package org.parboiled.support;

import org.parboiled.common.Preconditions;
import org.parboiled.matchers.Matcher;

public class MatcherPath {
    public static class Element {
        public final int level;
        public final Matcher matcher;
        public final int startIndex;

        public Element(Matcher matcher0, int v, int v1) {
            this.matcher = matcher0;
            this.startIndex = v;
            this.level = v1;
        }
    }

    public final Element element;
    public final MatcherPath parent;

    public MatcherPath(Element matcherPath$Element0, MatcherPath matcherPath0) {
    }

    public MatcherPath commonPrefix(MatcherPath matcherPath0) {
    }

    public boolean contains(Matcher matcher0) {
        return this.element.matcher == matcher0 || this.parent != null && (this.parent.contains(matcher0));
    }

    public Element getElementAtLevel(int v) {
        Preconditions.checkArgument(v >= 0);
        if(v > this.element.level) {
            return null;
        }
        return v >= this.element.level ? this.element : this.parent.getElementAtLevel(v);
    }

    public boolean isPrefixOf(MatcherPath matcherPath0) {
    }

    public int length() {
    }

    private StringBuilder print(StringBuilder stringBuilder0, MatcherPath matcherPath0) {
    }

    @Override
    public String toString() {
    }

    public String toString(MatcherPath matcherPath0) {
        return this.print(new StringBuilder(), matcherPath0).toString();
    }
}

