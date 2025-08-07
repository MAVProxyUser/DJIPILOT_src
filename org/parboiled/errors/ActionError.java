package org.parboiled.errors;

import org.parboiled.buffers.InputBuffer;
import org.parboiled.common.Preconditions;
import org.parboiled.support.MatcherPath;

public class ActionError extends BasicParseError {
    private final ActionException actionException;
    private final MatcherPath errorPath;

    public ActionError(InputBuffer inputBuffer0, int v, String s, MatcherPath matcherPath0, ActionException actionException0) {
        super(((InputBuffer)Preconditions.checkArgNotNull(inputBuffer0, "inputBuffer")), v, s);
        this.errorPath = (MatcherPath)Preconditions.checkArgNotNull(matcherPath0, "errorPath");
        this.actionException = (ActionException)Preconditions.checkArgNotNull(actionException0, "actionException");
    }

    public ActionException getActionException() {
    }

    public MatcherPath getErrorPath() {
    }
}

