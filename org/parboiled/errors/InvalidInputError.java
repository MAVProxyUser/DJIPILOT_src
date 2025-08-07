package org.parboiled.errors;

import java.util.List;
import org.parboiled.buffers.InputBuffer;

public class InvalidInputError extends BasicParseError {
    private final List failedMatchers;

    public InvalidInputError(InputBuffer inputBuffer0, int v, List list0, String s) {
    }

    public List getFailedMatchers() {
    }
}

