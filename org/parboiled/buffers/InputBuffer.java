package org.parboiled.buffers;

import org.parboiled.support.IndexRange;
import org.parboiled.support.Position;

public interface InputBuffer {
    char charAt(int arg1);

    String extract(int arg1, int arg2);

    String extract(IndexRange arg1);

    String extractLine(int arg1);

    int getLineCount();

    int getOriginalIndex(int arg1);

    Position getPosition(int arg1);

    boolean test(int arg1, char[] arg2);
}

