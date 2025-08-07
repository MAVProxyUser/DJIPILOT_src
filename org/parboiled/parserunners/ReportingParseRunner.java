package org.parboiled.parserunners;

import org.parboiled.Rule;
import org.parboiled.buffers.InputBuffer;
import org.parboiled.common.Preconditions;
import org.parboiled.errors.ParseError;
import org.parboiled.support.ParsingResult;

public class ReportingParseRunner extends AbstractParseRunner {
    public ReportingParseRunner(Rule rule0) {
    }

    @Deprecated
    public static ParsingResult run(Rule rule0, String s) {
        Preconditions.checkArgNotNull(rule0, "rule");
        Preconditions.checkArgNotNull(s, "input");
        return new ReportingParseRunner(rule0).run(s);
    }

    @Override  // org.parboiled.parserunners.ParseRunner
    public ParsingResult run(InputBuffer inputBuffer0) {
        Preconditions.checkArgNotNull(inputBuffer0, "inputBuffer");
        this.resetValueStack();
        ParsingResult parsingResult0 = this.runBasicMatch(inputBuffer0);
        if(parsingResult0.matched) {
            return parsingResult0;
        }
        this.resetValueStack();
        ParsingResult parsingResult1 = this.runLocatingMatch(inputBuffer0);
        Preconditions.checkState(((boolean)(parsingResult1.matched ^ 1)));
        Preconditions.checkState(parsingResult1.parseErrors.size() >= 1);
        this.resetValueStack();
        ParsingResult parsingResult2 = this.runReportingMatch(inputBuffer0, ((ParseError)parsingResult1.parseErrors.get(0)).getStartIndex());
        Preconditions.checkState(((boolean)(parsingResult2.matched ^ 1)));
        return parsingResult2;
    }

    protected ParsingResult runBasicMatch(InputBuffer inputBuffer0) {
    }

    protected ParsingResult runLocatingMatch(InputBuffer inputBuffer0) {
    }

    protected ParsingResult runReportingMatch(InputBuffer inputBuffer0, int v) {
    }
}

