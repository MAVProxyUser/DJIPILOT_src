package org.parboiled.support;

import java.util.List;
import org.parboiled.Node;
import org.parboiled.buffers.InputBuffer;
import org.parboiled.common.Preconditions;

public class ParsingResult {
    public final InputBuffer inputBuffer;
    public final boolean matched;
    public final List parseErrors;
    public final Node parseTreeRoot;
    public final Object resultValue;
    public final ValueStack valueStack;

    public ParsingResult(boolean z, Node node0, ValueStack valueStack0, List list0, InputBuffer inputBuffer0) {
        this.matched = z;
        this.parseTreeRoot = node0;
        this.valueStack = (ValueStack)Preconditions.checkArgNotNull(valueStack0, "valueStack");
        this.resultValue = valueStack0.isEmpty() ? null : valueStack0.peek();
        this.parseErrors = (List)Preconditions.checkArgNotNull(list0, "parseErrors");
        this.inputBuffer = (InputBuffer)Preconditions.checkArgNotNull(inputBuffer0, "inputBuffer");
    }

    public boolean hasErrors() {
        return this.parseErrors.isEmpty() ^ 1;
    }
}

