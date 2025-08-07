package org.parboiled.buffers;

import org.parboiled.common.IntArrayStack;
import org.parboiled.support.IndexRange;
import org.parboiled.support.Position;

public class IndentDedentInputBuffer implements InputBuffer {
    class BufferConverter {
        class BufferBuilder {
            private final IntArrayStack indexMap;
            private final StringBuilder sb;

            private BufferBuilder() {
                this.sb = new StringBuilder();
                this.indexMap = new IntArrayStack();
            }

            BufferBuilder(BufferConverter indentDedentInputBuffer$BufferConverter0, org.parboiled.buffers.IndentDedentInputBuffer.1 indentDedentInputBuffer$10) {
            }

            static void access$200(BufferBuilder indentDedentInputBuffer$BufferConverter$BufferBuilder0, char c) {
            }

            static void access$300(BufferBuilder indentDedentInputBuffer$BufferConverter$BufferBuilder0, int v) {
            }

            private void append(char c) {
            }

            private void appendNewline(int v) {
            }

            public char[] getChars() {
            }

            public int[] getIndexMap() {
                return this.indexMap.toArray();
            }
        }

        public final BufferBuilder builder;
        private char currentChar;
        private int cursor;
        private final char[] lineCommentStart;
        private final IntArrayStack previousLevels;
        private final int tabStop;

        public BufferConverter(IndentDedentInputBuffer indentDedentInputBuffer0, int v, char[] arr_c) {
        }

        static int access$600(BufferConverter indentDedentInputBuffer$BufferConverter0) {
        }

        private void advance() {
        }

        private void build() {
        }

        private int skipIndent() {
            int v;
        alab1:
            while(true) {
                v = 0;
            label_1:
                switch(this.currentChar) {
                    case 9: {
                        v = (v / this.tabStop + 1) * this.tabStop;
                        this.advance();
                        goto label_1;
                    }
                    case 10: {
                        if(!IndentDedentInputBuffer.access$500(IndentDedentInputBuffer.this)) {
                            BufferBuilder.access$300(this.builder, 0);
                        }
                        this.advance();
                        break;
                    }
                    case 0x20: {
                        break alab1;
                    }
                    case 0xFFFF: {
                        return 0;
                    }
                    default: {
                        if(this.skipLineComment() != 0) {
                            goto label_1;
                        }
                        return v;
                    }
                }
            }
            ++v;
            this.advance();
            goto label_1;
        }

        private int skipLineComment() {
        }
    }

    private final DefaultInputBuffer convBuffer;
    private int[] indexMap;
    private final DefaultInputBuffer origBuffer;
    private final boolean skipEmptyLines;
    private final boolean strict;

    public IndentDedentInputBuffer(char[] arr_c, int v, String s, boolean z) {
    }

    public IndentDedentInputBuffer(char[] arr_c, int v, String s, boolean z, boolean z1) {
    }

    static DefaultInputBuffer access$100(IndentDedentInputBuffer indentDedentInputBuffer0) {
    }

    static boolean access$400(IndentDedentInputBuffer indentDedentInputBuffer0) {
    }

    static boolean access$500(IndentDedentInputBuffer indentDedentInputBuffer0) {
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
        return this.map(v);
    }

    @Override  // org.parboiled.buffers.InputBuffer
    public Position getPosition(int v) {
        int v1 = this.map(v);
        return this.origBuffer.getPosition(v1);
    }

    private int map(int v) {
    }

    @Override  // org.parboiled.buffers.InputBuffer
    public boolean test(int v, char[] arr_c) {
    }

    class org.parboiled.buffers.IndentDedentInputBuffer.1 {
    }

}

