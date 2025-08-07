package org.parboiled.parserunners;

import java.util.List;
import org.parboiled.MatchHandler;
import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.buffers.InputBuffer;
import org.parboiled.matchervisitors.IsSingleCharMatcherVisitor;
import org.parboiled.support.ParsingResult;

public class ErrorReportingParseRunner extends AbstractParseRunner implements MatchHandler {
    private final int errorIndex;
    private final List failedMatchers;
    private final MatchHandler inner;
    private final IsSingleCharMatcherVisitor isSingleCharMatcherVisitor;
    private boolean seeking;

    public ErrorReportingParseRunner(Rule rule0, int v) {
    }

    public ErrorReportingParseRunner(Rule rule0, int v, MatchHandler matchHandler0) {
    }

    @Override  // org.parboiled.MatchHandler
    public boolean match(MatcherContext matcherContext0) {
    }

    @Override  // org.parboiled.parserunners.ParseRunner
    public ParsingResult run(InputBuffer inputBuffer0) {
    }
}

