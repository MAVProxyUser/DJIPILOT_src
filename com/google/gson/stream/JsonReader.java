package com.google.gson.stream;

import com.google.gson.internal.JsonReaderInternalAccess;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;

public class JsonReader implements Closeable {
    private static final long MIN_INCOMPLETE_INTEGER;
    private static final char[] NON_EXECUTE_PREFIX;
    private static final int NUMBER_CHAR_DECIMAL;
    private static final int NUMBER_CHAR_DIGIT;
    private static final int NUMBER_CHAR_EXP_DIGIT;
    private static final int NUMBER_CHAR_EXP_E;
    private static final int NUMBER_CHAR_EXP_SIGN;
    private static final int NUMBER_CHAR_FRACTION_DIGIT;
    private static final int NUMBER_CHAR_NONE;
    private static final int NUMBER_CHAR_SIGN;
    private static final int PEEKED_BEGIN_ARRAY;
    private static final int PEEKED_BEGIN_OBJECT;
    private static final int PEEKED_BUFFERED;
    private static final int PEEKED_DOUBLE_QUOTED;
    private static final int PEEKED_DOUBLE_QUOTED_NAME;
    private static final int PEEKED_END_ARRAY;
    private static final int PEEKED_END_OBJECT;
    private static final int PEEKED_EOF;
    private static final int PEEKED_FALSE;
    private static final int PEEKED_LONG;
    private static final int PEEKED_NONE;
    private static final int PEEKED_NULL;
    private static final int PEEKED_NUMBER;
    private static final int PEEKED_SINGLE_QUOTED;
    private static final int PEEKED_SINGLE_QUOTED_NAME;
    private static final int PEEKED_TRUE;
    private static final int PEEKED_UNQUOTED;
    private static final int PEEKED_UNQUOTED_NAME;
    private final char[] buffer;
    private final Reader in;
    private boolean lenient;
    private int limit;
    private int lineNumber;
    private int lineStart;
    private int[] pathIndices;
    private String[] pathNames;
    int peeked;
    private long peekedLong;
    private int peekedNumberLength;
    private String peekedString;
    private int pos;
    private int[] stack;
    private int stackSize;

    static {
    }

    public JsonReader(Reader reader0) {
    }

    public void beginArray() throws IOException {
    }

    public void beginObject() throws IOException {
    }

    private void checkLenient() throws IOException {
        if(this.lenient) {
            return;
        }
        throw this.syntaxError("Use JsonReader.setLenient(true) to accept malformed JSON");
    }

    @Override
    public void close() throws IOException {
    }

    private void consumeNonExecutePrefix() throws IOException {
    }

    int doPeek() throws IOException {
    }

    public void endArray() throws IOException {
    }

    public void endObject() throws IOException {
    }

    private boolean fillBuffer(int v) throws IOException {
    }

    public String getPath() {
    }

    public boolean hasNext() throws IOException {
    }

    public final boolean isLenient() {
    }

    private boolean isLiteral(char c) throws IOException {
    }

    String locationString() {
    }

    public boolean nextBoolean() throws IOException {
    }

    public double nextDouble() throws IOException {
    }

    public int nextInt() throws IOException {
        int v1;
        int v = this.peeked == 0 ? this.doPeek() : this.peeked;
        switch(v) {
            case 8: 
            case 9: 
            case 10: {
                this.peekedString = v == 10 ? this.nextUnquotedValue() : this.nextQuotedValue(((char)(v == 8 ? 39 : 34)));
                try {
                    v1 = Integer.parseInt(this.peekedString);
                    this.peeked = 0;
                    int v2 = this.stackSize - 1;
                    ++this.pathIndices[v2];
                }
                catch(NumberFormatException unused_ex) {
                    goto label_25;
                }
                return v1;
            }
            case 15: {
                int v3 = (int)this.peekedLong;
                if(this.peekedLong == ((long)v3)) {
                    this.peeked = 0;
                    int v4 = this.stackSize - 1;
                    ++this.pathIndices[v4];
                    return v3;
                }
                throw new NumberFormatException("Expected an int but was " + this.peekedLong + this.locationString());
            }
            case 16: {
                break;
            }
            default: {
                throw new IllegalStateException("Expected an int but was " + this.peek() + this.locationString());
            }
        }
        this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
        this.pos += this.peekedNumberLength;
    label_25:
        this.peeked = 11;
        double f = Double.parseDouble(this.peekedString);
        if(((double)(((int)f))) == f) {
            this.peekedString = null;
            this.peeked = 0;
            int v5 = this.stackSize - 1;
            ++this.pathIndices[v5];
            return (int)f;
        }
        throw new NumberFormatException("Expected an int but was " + this.peekedString + this.locationString());
    }

    public long nextLong() throws IOException {
    }

    public String nextName() throws IOException {
    }

    private int nextNonWhitespace(boolean z) throws IOException {
    }

    public void nextNull() throws IOException {
        if((this.peeked == 0 ? this.doPeek() : this.peeked) == 7) {
            this.peeked = 0;
            int v = this.stackSize - 1;
            ++this.pathIndices[v];
            return;
        }
        throw new IllegalStateException("Expected null but was " + this.peek() + this.locationString());
    }

    private String nextQuotedValue(char c) throws IOException {
    }

    public String nextString() throws IOException {
    }

    private String nextUnquotedValue() throws IOException {
    }

    public JsonToken peek() throws IOException {
    }

    private int peekKeyword() throws IOException {
    }

    private int peekNumber() throws IOException {
        char[] arr_c = this.buffer;
        int v = this.pos;
        int v1 = this.limit;
        int v2 = 0;
        int v3 = 0;
        int v4 = 1;
        long v5 = 0L;
        int v6 = 0;
        while(true) {
            if(v + v2 == v1) {
                if(v2 == arr_c.length) {
                    return 0;
                }
                if(!this.fillBuffer(v2 + 1)) {
                    goto label_35;
                }
                v = this.pos;
                v1 = this.limit;
            }
            int v7 = arr_c[v + v2];
            switch(v7) {
                case 43: {
                    goto label_48;
                }
                case 45: {
                    goto label_51;
                }
                case 46: {
                    goto label_58;
                }
                case 69: 
                case 101: {
                    goto label_62;
                }
            }
            if(v7 >= 0x30 && v7 <= 57) {
                switch(v3) {
                    case 0: 
                    case 1: {
                        v5 = (long)(-(v7 - 0x30));
                        v3 = 2;
                        break;
                    }
                    case 2: {
                        goto label_22;
                    }
                    case 3: {
                        v3 = 4;
                        break;
                    }
                    case 5: 
                    case 6: {
                        goto label_32;
                    }
                }
                goto label_66;
            label_22:
                if(v5 == 0L) {
                    return 0;
                }
                long v8 = 10L * v5 - ((long)(v7 - 0x30));
                int v9 = Long.compare(v5, -922337203685477580L);
                int v10 = v9 > 0 || v9 == 0 && v8 < v5 ? 1 : 0;
                v5 = v8;
                v4 &= v10;
                goto label_66;
            label_32:
                v3 = 7;
            }
            else {
                if(!this.isLiteral(((char)v7))) {
                label_35:
                    if(v3 == 2 && v4 != 0 && (v5 != 0x8000000000000000L || v6 != 0) && (v5 != 0L || v6 == 0)) {
                        if(v6 == 0) {
                            v5 = -v5;
                        }
                        this.peekedLong = v5;
                        this.pos += v2;
                        this.peeked = 15;
                        return 15;
                    }
                    switch(v3) {
                        case 2: 
                        case 4: 
                        case 7: {
                            break;
                        }
                        default: {
                            return 0;
                        }
                    }
                    this.peekedNumberLength = v2;
                    this.peeked = 16;
                    return 16;
                }
                return 0;
            label_48:
                if(v3 == 5) {
                    v3 = 6;
                    goto label_66;
                label_58:
                    if(v3 == 2) {
                        v3 = 3;
                        goto label_66;
                    }
                    return 0;
                label_62:
                    switch(v3) {
                        case 2: 
                        case 4: {
                            goto label_64;
                        }
                    }
                    return 0;
                label_64:
                    v3 = 5;
                }
                else {
                    return 0;
                label_51:
                    switch(v3) {
                        case 0: {
                            goto label_53;
                        }
                        case 5: {
                            v3 = 6;
                            goto label_66;
                        }
                    }
                    return 0;
                label_53:
                    v3 = 1;
                    v6 = 1;
                }
            }
        label_66:
            ++v2;
        }
    }

    private void push(int v) {
        int v1 = this.stackSize;
        int[] arr_v = this.stack;
        if(v1 == arr_v.length) {
            this.stack = Arrays.copyOf(arr_v, v1 * 2);
            this.pathIndices = Arrays.copyOf(this.pathIndices, v1 * 2);
            this.pathNames = (String[])Arrays.copyOf(this.pathNames, v1 * 2);
        }
        int v2 = this.stackSize;
        this.stackSize = v2 + 1;
        this.stack[v2] = v;
    }

    private char readEscapeCharacter() throws IOException {
        int v4;
        int v3;
        if(this.pos == this.limit && !this.fillBuffer(1)) {
            throw this.syntaxError("Unterminated escape sequence");
        }
        int v = this.pos;
        this.pos = v + 1;
        char c = this.buffer[v];
        switch(c) {
            case 10: {
                ++this.lineNumber;
                this.lineStart = this.pos;
                return c;
            }
            case 34: 
            case 39: 
            case 0x2F: 
            case 92: {
                return c;
            }
            case 98: {
                return '\b';
            }
            case 102: {
                return '\f';
            }
            case 110: {
                return '\n';
            }
            case 0x72: {
                return '\r';
            }
            case 0x74: {
                return '\t';
            }
            case 0x75: {
                break;
            }
            default: {
                throw this.syntaxError("Invalid escape sequence");
            }
        }
        if(this.pos + 4 > this.limit && !this.fillBuffer(4)) {
            throw this.syntaxError("Unterminated escape sequence");
        }
        char c1 = '\u0000';
        for(int v1 = this.pos; v1 < v1 + 4; ++v1) {
            int v2 = this.buffer[v1];
            if(v2 >= 0x30 && v2 <= 57) {
                v3 = v2 - 0x30;
            }
            else {
                if(v2 >= 97 && v2 <= 102) {
                    v4 = v2 - 97;
                }
                else {
                    if(v2 < 65 || v2 > 70) {
                        throw new NumberFormatException("\\u" + new String(this.buffer, this.pos, 4));
                    }
                    v4 = v2 - 65;
                }
                v3 = v4 + 10;
            }
            c1 = (char)(((char)(c1 << 4)) + v3);
        }
        this.pos += 4;
        return c1;
    }

    public final void setLenient(boolean z) {
        this.lenient = z;
    }

    private void skipQuotedValue(char c) throws IOException {
    }

    private boolean skipTo(String s) throws IOException {
    }

    private void skipToEndOfLine() throws IOException {
    }

    private void skipUnquotedValue() throws IOException {
    }

    public void skipValue() throws IOException {
    }

    private IOException syntaxError(String s) throws IOException {
    }

    @Override
    public String toString() {
    }

    class com.google.gson.stream.JsonReader.1 extends JsonReaderInternalAccess {
        @Override  // com.google.gson.internal.JsonReaderInternalAccess
        public void promoteNameToValue(JsonReader jsonReader0) throws IOException {
        }
    }

}

