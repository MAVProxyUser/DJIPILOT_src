package org.parboiled.buffers;

import java.util.Arrays;
import org.parboiled.common.Preconditions;
import org.parboiled.support.IndexRange;
import org.parboiled.support.Position;

public class MutableInputBuffer implements InputBuffer {
    private final InputBuffer buffer;
    private char[] chars;
    private int[] inserts;

    public MutableInputBuffer(InputBuffer inputBuffer0) {
        this.inserts = new int[0];
        this.chars = new char[0];
        this.buffer = inputBuffer0;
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

    @Override  // org.parboiled.buffers.InputBuffer
    public int getLineCount() {
    }

    @Override  // org.parboiled.buffers.InputBuffer
    public int getOriginalIndex(int v) {
    }

    @Override  // org.parboiled.buffers.InputBuffer
    public Position getPosition(int v) {
    }

    public void insertChar(int v, char c) {
    }

    private int map(int v) {
    }

    public void replaceInsertedChar(int v, char c) {
        int v1 = Arrays.binarySearch(this.inserts, v);
        Preconditions.checkArgument(v1 >= 0, "Can only replace chars that were previously inserted");
        this.chars[v1] = c;
    }

    @Override  // org.parboiled.buffers.InputBuffer
    public boolean test(int v, char[] arr_c) {
    }

    public char undoCharInsertion(int v) {
    }
}

