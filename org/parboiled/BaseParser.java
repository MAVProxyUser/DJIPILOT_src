package org.parboiled;

import org.parboiled.annotations.Cached;
import org.parboiled.annotations.DontLabel;
import org.parboiled.annotations.SuppressSubnodes;
import org.parboiled.common.Preconditions;
import org.parboiled.common.Utils;
import org.parboiled.matchers.CharRangeMatcher;
import org.parboiled.matchers.SequenceMatcher;
import org.parboiled.support.Characters;

public abstract class BaseParser extends BaseActions {
    public static final Rule ANY;
    public static final Rule DEDENT;
    public static final Rule EMPTY;
    public static final Rule EOI;
    public static final Rule INDENT;
    public static final Rule NOTHING;

    static {
    }

    public static Action ACTION(boolean z) {
    }

    public Rule AnyOf(String s) {
    }

    public Rule AnyOf(Characters characters0) {
    }

    public Rule AnyOf(char[] arr_c) {
    }

    public Rule Ch(char c) {
    }

    @Cached
    @DontLabel
    public Rule CharRange(char c, char c1) {
        return c == c1 ? this.Ch(c) : new CharRangeMatcher(c, c1);
    }

    @DontLabel
    public Rule FirstOf(Object object0, Object object1, Object[] arr_object) {
        Preconditions.checkArgNotNull(arr_object, "moreRules");
        return this.FirstOf(Utils.arrayOf(object0, object1, arr_object));
    }

    public Rule FirstOf(Object[] arr_object) {
    }

    public Rule IgnoreCase(char c) {
    }

    public Rule IgnoreCase(String s) {
    }

    @Cached
    @DontLabel
    @SuppressSubnodes
    public Rule IgnoreCase(char[] arr_c) {
        if(arr_c.length == 1) {
            return this.IgnoreCase(arr_c[0]);
        }
        Rule[] arr_rule = new Rule[arr_c.length];
        for(int v = 0; v < arr_c.length; ++v) {
            arr_rule[v] = this.IgnoreCase(arr_c[v]);
        }
        return ((SequenceMatcher)this.Sequence(arr_rule)).label('\"' + String.valueOf(arr_c) + '\"');
    }

    @Cached
    @DontLabel
    public Rule NTimes(int v, Object object0) {
        return this.NTimes(v, object0, null);
    }

    public Rule NTimes(int v, Object object0, Object object1) {
    }

    public Rule NoneOf(String s) {
    }

    public Rule NoneOf(char[] arr_c) {
    }

    public Rule OneOrMore(Object object0) {
    }

    public Rule OneOrMore(Object object0, Object object1, Object[] arr_object) {
    }

    public Rule Optional(Object object0) {
    }

    public Rule Optional(Object object0, Object object1, Object[] arr_object) {
    }

    @DontLabel
    public Rule Sequence(Object object0, Object object1, Object[] arr_object) {
        Preconditions.checkArgNotNull(arr_object, "moreRules");
        return this.Sequence(Utils.arrayOf(object0, object1, arr_object));
    }

    public Rule Sequence(Object[] arr_object) {
    }

    public Rule String(String s) {
    }

    public Rule String(char[] arr_c) {
    }

    public Rule Test(Object object0) {
    }

    public Rule Test(Object object0, Object object1, Object[] arr_object) {
    }

    public Rule TestNot(Object object0) {
    }

    public Rule TestNot(Object object0, Object object1, Object[] arr_object) {
    }

    public Rule ZeroOrMore(Object object0) {
    }

    @DontLabel
    public Rule ZeroOrMore(Object object0, Object object1, Object[] arr_object) {
        Preconditions.checkArgNotNull(arr_object, "moreRules");
        return this.ZeroOrMore(this.Sequence(object0, object1, arr_object));
    }

    protected Rule fromCharArray(char[] arr_c) {
    }

    protected Rule fromCharLiteral(char c) {
    }

    protected Rule fromStringLiteral(String s) {
    }

    public BaseParser newInstance() {
    }

    public Rule toRule(Object object0) {
    }

    public Rule[] toRules(Object[] arr_object) {
    }
}

