package org.parboiled.errors;

import org.parboiled.buffers.InputBuffer;
import org.parboiled.support.Position;

public class IllegalIndentationException extends RuntimeException {
    public final InputBuffer buffer;
    public final Position position;

    public IllegalIndentationException(InputBuffer inputBuffer0, Position position0) {
        this.buffer = inputBuffer0;
        this.position = position0;
    }

    @Override
    public String getMessage() {
    }
}

