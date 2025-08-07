package org.parboiled.parserunners;

import org.parboiled.MatchHandler;
import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.buffers.InputBuffer;
import org.parboiled.common.Predicate;
import org.parboiled.common.Sink;
import org.parboiled.support.MatcherPath;
import org.parboiled.support.ParsingResult;

public class TracingParseRunner extends ReportingParseRunner implements MatchHandler {
    private Predicate filter;
    private MatcherPath lastPath;
    private int line;
    private Sink log;

    public TracingParseRunner(Rule rule0) {
    }

    public Predicate getFilter() {
    }

    public Sink getLog() {
    }

    @Override  // org.parboiled.MatchHandler
    public boolean match(MatcherContext matcherContext0) {
    }

    private void print(MatcherContext matcherContext0, boolean z) {
    }

    @Override  // org.parboiled.parserunners.ReportingParseRunner
    protected ParsingResult runBasicMatch(InputBuffer inputBuffer0) {
    }

    public TracingParseRunner withFilter(Predicate predicate0) {
    }

    public TracingParseRunner withLog(Sink sink0) {
        this.log = sink0;
        return this;
    }
}

