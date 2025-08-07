package org.parboiled.buffers;

import org.parboiled.support.IndexRange;
import org.parboiled.support.Position;

public class DefaultInputBuffer implements InputBuffer {
    private final char[] buffer;
    private final int length;
    private int[] newlines;

    public DefaultInputBuffer(char[] arr_c) {
    }

    private void buildNewlines() {
    }

    @Override  // org.parboiled.buffers.InputBuffer
    public char charAt(int v) {
    }

    @Override  // org.parboiled.buffers.InputBuffer
    public String extract(int v, int v1) {
    }

    @Override  // org.parboiled.buffers.InputBuffer
    public String extract(IndexRange indexRange0) {
    }

    @Override  // org.parboiled.buffers.InputBuffer
    public String extractLine(int v) {
    }

    private static int getLine0(int[] arr_v, int v) {
    }

    @Override  // org.parboiled.buffers.InputBuffer
    public int getLineCount() {
    }

    @Override  // org.parboiled.buffers.InputBuffer
    public int getOriginalIndex(int v) {
    }

    @Override  // org.parboiled.buffers.InputBuffer
    public Position getPosition(int v) {
    }

    @Override  // org.parboiled.buffers.InputBuffer
    public boolean test(int v, char[] arr_c) {
    }

    private char throwParsingException() {
    }
}

