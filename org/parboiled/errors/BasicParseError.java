package org.parboiled.errors;

import org.parboiled.buffers.InputBuffer;

public class BasicParseError implements ParseError {
    private int endIndex;
    private final String errorMessage;
    private int indexDelta;
    private final InputBuffer inputBuffer;
    private final int startIndex;

    public BasicParseError(InputBuffer inputBuffer0, int v, String s) {
    }

    @Override  // org.parboiled.errors.ParseError
    public int getEndIndex() {
    }

    @Override  // org.parboiled.errors.ParseError
    public String getErrorMessage() {
    }

    public int getIndexDelta() {
    }

    @Override  // org.parboiled.errors.ParseError
    public InputBuffer getInputBuffer() {
    }

    @Override  // org.parboiled.errors.ParseError
    public int getStartIndex() {
    }

    public void setEndIndex(int v) {
    }

    public void shiftIndexDeltaBy(int v) {
    }
}

