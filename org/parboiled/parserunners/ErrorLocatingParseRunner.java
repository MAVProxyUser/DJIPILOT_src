package org.parboiled.parserunners;

import org.parboiled.MatchHandler;
import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.buffers.InputBuffer;
import org.parboiled.matchers.TestNotMatcher;
import org.parboiled.support.ParsingResult;

public class ErrorLocatingParseRunner extends AbstractParseRunner implements MatchHandler {
    private int errorIndex;
    private final MatchHandler inner;

    public ErrorLocatingParseRunner(Rule rule0) {
    }

    public ErrorLocatingParseRunner(Rule rule0, MatchHandler matchHandler0) {
    }

    @Override  // org.parboiled.MatchHandler
    public boolean match(MatcherContext matcherContext0) {
        if(this.inner == null && (matcherContext0.getMatcher().match(matcherContext0)) || this.inner != null && (this.inner.match(matcherContext0))) {
            if(this.errorIndex < matcherContext0.getCurrentIndex() && (this.notTestNot(matcherContext0))) {
                this.errorIndex = matcherContext0.getCurrentIndex();
            }
            return true;
        }
        return false;
    }

    private boolean notTestNot(MatcherContext matcherContext0) {
        return !(matcherContext0.getMatcher() instanceof TestNotMatcher) && (matcherContext0.getParent() == null || (this.notTestNot(matcherContext0.getParent())));
    }

    @Override  // org.parboiled.parserunners.ParseRunner
    public ParsingResult run(InputBuffer inputBuffer0) {
    }
}

