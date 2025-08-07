package org.parboiled.parserunners;

import java.util.List;
import org.parboiled.MatchHandler;
import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.buffers.InputBuffer;
import org.parboiled.common.Preconditions;
import org.parboiled.matchers.Matcher;
import org.parboiled.support.ParsingResult;
import org.parboiled.support.ValueStack;

public abstract class AbstractParseRunner implements ParseRunner {
    private Object initialValueStackSnapshot;
    private List parseErrors;
    private final Matcher rootMatcher;
    private ValueStack valueStack;

    public AbstractParseRunner(Rule rule0) {
    }

    protected ParsingResult createParsingResult(boolean z, MatcherContext matcherContext0) {
    }

    protected MatcherContext createRootContext(InputBuffer inputBuffer0, MatchHandler matchHandler0, boolean z) {
    }

    public List getParseErrors() {
    }

    public Matcher getRootMatcher() {
        return this.rootMatcher;
    }

    public ValueStack getValueStack() {
    }

    protected void resetValueStack() {
    }

    @Override  // org.parboiled.parserunners.ParseRunner
    public ParsingResult run(String s) {
        Preconditions.checkArgNotNull(s, "input");
        return this.run(s.toCharArray());
    }

    @Override  // org.parboiled.parserunners.ParseRunner
    public ParsingResult run(char[] arr_c) {
    }

    @Override  // org.parboiled.parserunners.ParseRunner
    public ParseRunner withParseErrors(List list0) {
    }

    @Override  // org.parboiled.parserunners.ParseRunner
    public ParseRunner withValueStack(ValueStack valueStack0) {
        this.valueStack = (ValueStack)Preconditions.checkArgNotNull(valueStack0, "valueStack");
        this.initialValueStackSnapshot = valueStack0.takeSnapshot();
        return this;
    }
}

