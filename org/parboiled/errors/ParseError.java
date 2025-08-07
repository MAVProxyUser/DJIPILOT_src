package org.parboiled.errors;

import org.parboiled.buffers.InputBuffer;

public interface ParseError {
    int getEndIndex();

    String getErrorMessage();

    InputBuffer getInputBuffer();

    int getStartIndex();
}

