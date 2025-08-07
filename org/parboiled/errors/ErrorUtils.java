package org.parboiled.errors;

import java.util.List;
import org.parboiled.buffers.InputBuffer;
import org.parboiled.common.Formatter;
import org.parboiled.common.Preconditions;
import org.parboiled.matchers.Matcher;
import org.parboiled.support.MatcherPath;
import org.parboiled.support.ParsingResult;

public final class ErrorUtils {
    private static RuntimeException UnderneathTestNot;

    static {
    }

    static Matcher findProperLabelMatcher(MatcherPath matcherPath0, int v) {
    }

    private static Matcher findProperLabelMatcher0(MatcherPath matcherPath0, int v) {
    }

    public static String printErrorMessage(String s, String s1, int v, int v1, InputBuffer inputBuffer0) {
    }

    public static String printErrorMessage(String s, String s1, int v, InputBuffer inputBuffer0) {
    }

    public static String printParseError(ParseError parseError0) {
    }

    public static String printParseError(ParseError parseError0, Formatter formatter0) {
    }

    public static String printParseErrors(List list0) {
        Preconditions.checkArgNotNull(list0, "errors");
        StringBuilder stringBuilder0 = new StringBuilder();
        for(Object object0: list0) {
            if(stringBuilder0.length() > 0) {
                stringBuilder0.append("---\n");
            }
            stringBuilder0.append(ErrorUtils.printParseError(((ParseError)object0)));
        }
        return stringBuilder0.toString();
    }

    public static String printParseErrors(ParsingResult parsingResult0) {
    }

    final class org.parboiled.errors.ErrorUtils.1 extends RuntimeException {
        @Override
        public Throwable fillInStackTrace() {
        }
    }

}

