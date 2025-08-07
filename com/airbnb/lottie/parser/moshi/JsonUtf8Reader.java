package com.airbnb.lottie.parser.moshi;

import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

final class JsonUtf8Reader extends JsonReader {
    private static final long MIN_INCOMPLETE_INTEGER;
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
    private static final ByteString bjS;
    private static final ByteString bjT;
    private static final ByteString bjU;
    private static final ByteString bjV;
    private static final ByteString bjW;
    private static final int bjX;
    private final Buffer buffer;
    private int peeked;
    private long peekedLong;
    private int peekedNumberLength;
    private String peekedString;
    private final BufferedSource source;

    static {
        JsonUtf8Reader.bjS = ByteString.encodeUtf8("\'\\");
        JsonUtf8Reader.bjT = ByteString.encodeUtf8("\"\\");
        JsonUtf8Reader.bjU = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
        JsonUtf8Reader.bjV = ByteString.encodeUtf8("\n\r");
        JsonUtf8Reader.bjW = ByteString.encodeUtf8("*/");
    }

    JsonUtf8Reader(BufferedSource bufferedSource0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Options jsonReader$Options0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteString byteString0) throws IOException {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Options jsonReader$Options0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteString byteString0) throws IOException {
    }

    @Override  // com.airbnb.lottie.parser.moshi.JsonReader
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options jsonReader$Options0) throws IOException {
    }

    @Override  // com.airbnb.lottie.parser.moshi.JsonReader
    public void beginArray() throws IOException {
    }

    @Override  // com.airbnb.lottie.parser.moshi.JsonReader
    public void beginObject() throws IOException {
    }

    private void checkLenient() throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    private boolean dl(int v) throws IOException {
    }

    private int doPeek() throws IOException {
        int v = this.bjO[this.stackSize - 1];
        if(v == 1) {
            this.bjO[this.stackSize - 1] = 2;
        }
        else {
            if(v == 2) {
                int v1 = this.nextNonWhitespace(true);
                this.buffer.readByte();
                switch(v1) {
                    case 44: {
                        goto label_59;
                    }
                    case 59: {
                        this.checkLenient();
                        goto label_59;
                    }
                    case 93: {
                        this.peeked = 4;
                        return 4;
                    }
                }
                throw this.Sssss("Unterminated array");
            }
            switch(v) {
                case 4: {
                    goto label_44;
                }
                case 3: 
                case 5: {
                    goto label_15;
                }
                case 6: {
                    this.bjO[this.stackSize - 1] = 7;
                    break;
                }
                case 7: {
                    goto label_55;
                }
                case 8: {
                    throw new IllegalStateException("JsonReader is closed");
                }
            }
            goto label_59;
        label_15:
            this.bjO[this.stackSize - 1] = 4;
            if(v == 5) {
                int v2 = this.nextNonWhitespace(true);
                this.buffer.readByte();
                switch(v2) {
                    case 44: {
                        goto label_25;
                    }
                    case 59: {
                        this.checkLenient();
                        goto label_25;
                    }
                    case 0x7D: {
                        this.peeked = 2;
                        return 2;
                    }
                }
                throw this.Sssss("Unterminated object");
            }
        label_25:
            int v3 = this.nextNonWhitespace(true);
            switch(v3) {
                case 34: {
                    this.buffer.readByte();
                    this.peeked = 13;
                    return 13;
                }
                case 39: {
                    this.buffer.readByte();
                    this.checkLenient();
                    this.peeked = 12;
                    return 12;
                }
                case 0x7D: {
                    break;
                }
                default: {
                    this.checkLenient();
                    if(this.dl(((int)(((char)v3))))) {
                        this.peeked = 14;
                        return 14;
                    }
                    throw this.Sssss("Expected name");
                }
            }
            if(v != 5) {
                this.buffer.readByte();
                this.peeked = 2;
                return 2;
            }
            throw this.Sssss("Expected name");
        label_44:
            this.bjO[this.stackSize - 1] = 5;
            int v4 = this.nextNonWhitespace(true);
            this.buffer.readByte();
            switch(v4) {
                case 58: {
                    goto label_59;
                }
                case 61: {
                    goto label_49;
                }
            }
            throw this.Sssss("Expected \':\'");
        label_49:
            this.checkLenient();
            if((this.source.request(1L)) && this.buffer.getByte(0L) == 62) {
                this.buffer.readByte();
                goto label_59;
            label_55:
                if(this.nextNonWhitespace(false) == -1) {
                    this.peeked = 18;
                    return 18;
                }
                this.checkLenient();
            }
        }
    label_59:
        int v5 = this.nextNonWhitespace(true);
        if(v5 != 34) {
            switch(v5) {
                case 39: {
                    this.checkLenient();
                    this.buffer.readByte();
                    this.peeked = 8;
                    return 8;
                }
                case 44: 
                case 59: {
                    break;
                }
                case 91: {
                    this.buffer.readByte();
                    this.peeked = 3;
                    return 3;
                }
                case 93: {
                    if(v != 1) {
                        break;
                    }
                    this.buffer.readByte();
                    this.peeked = 4;
                    return 4;
                }
                default: {
                    if(v5 != 0x7B) {
                        int v6 = this.peekKeyword();
                        if(v6 != 0) {
                            return v6;
                        }
                        int v7 = this.peekNumber();
                        if(v7 != 0) {
                            return v7;
                        }
                        if(this.dl(this.buffer.getByte(0L))) {
                            this.checkLenient();
                            this.peeked = 10;
                            return 10;
                        }
                        throw this.Sssss("Expected value");
                    }
                    this.buffer.readByte();
                    this.peeked = 1;
                    return 1;
                }
            }
            switch(v) {
                case 1: 
                case 2: {
                    break;
                }
                default: {
                    throw this.Sssss("Unexpected value");
                }
            }
            this.checkLenient();
            this.peeked = 7;
            return 7;
        }
        this.buffer.readByte();
        this.peeked = 9;
        return 9;
    }

    @Override  // com.airbnb.lottie.parser.moshi.JsonReader
    public void endArray() throws IOException {
    }

    @Override  // com.airbnb.lottie.parser.moshi.JsonReader
    public void endObject() throws IOException {
    }

    @Override  // com.airbnb.lottie.parser.moshi.JsonReader
    public boolean hasNext() throws IOException {
    }

    @Override  // com.airbnb.lottie.parser.moshi.JsonReader
    public boolean nextBoolean() throws IOException {
    }

    @Override  // com.airbnb.lottie.parser.moshi.JsonReader
    public double nextDouble() throws IOException {
    }

    @Override  // com.airbnb.lottie.parser.moshi.JsonReader
    public int nextInt() throws IOException {
    }

    @Override  // com.airbnb.lottie.parser.moshi.JsonReader
    public String nextName() throws IOException {
    }

    private int nextNonWhitespace(boolean z) throws IOException {
    }

    @Override  // com.airbnb.lottie.parser.moshi.JsonReader
    public String nextString() throws IOException {
        String s;
        switch((this.peeked == 0 ? this.doPeek() : this.peeked)) {
            case 8: {
                s = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonUtf8Reader.bjS);
                goto label_14;
            }
            case 9: {
                s = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonUtf8Reader.bjT);
                goto label_14;
            }
            case 10: {
                s = this.nextUnquotedValue();
                goto label_14;
            }
            case 11: {
                s = this.peekedString;
                this.peekedString = null;
                goto label_14;
            }
            case 16: {
                s = Long.toString(this.peekedLong);
                goto label_14;
            }
            case 17: {
                s = this.buffer.readUtf8(((long)this.peekedNumberLength));
            label_14:
                this.peeked = 0;
                int v = this.stackSize - 1;
                ++this.pathIndices[v];
                return s;
            }
            default: {
                throw new JsonDataException("Expected a string but was " + this.wB() + " at path " + this.getPath());
            }
        }
    }

    private String nextUnquotedValue() throws IOException {
    }

    private int peekKeyword() throws IOException {
        String s1;
        String s;
        int v;
        switch(this.buffer.getByte(0L)) {
            case 70: 
            case 102: {
                v = 6;
                s = "false";
                s1 = "FALSE";
                break;
            }
            case 78: 
            case 110: {
                v = 7;
                s = "null";
                s1 = "NULL";
                break;
            }
            case 84: 
            case 0x74: {
                v = 5;
                s = "true";
                s1 = "TRUE";
                break;
            }
            default: {
                return 0;
            }
        }
        int v1 = s.length();
        for(int v2 = 1; v2 < v1; ++v2) {
            if(!this.source.request(((long)(v2 + 1)))) {
                return 0;
            }
            int v3 = this.buffer.getByte(((long)v2));
            if(v3 != s.charAt(v2) && v3 != s1.charAt(v2)) {
                return 0;
            }
        }
        if((this.source.request(((long)(v1 + 1)))) && (this.dl(this.buffer.getByte(((long)v1))))) {
            return 0;
        }
        this.buffer.skip(((long)v1));
        this.peeked = v;
        return v;
    }

    private int peekNumber() throws IOException {
    }

    private char readEscapeCharacter() throws IOException {
    }

    private void skipToEndOfLine() throws IOException {
    }

    private void skipUnquotedValue() throws IOException {
    }

    @Override  // com.airbnb.lottie.parser.moshi.JsonReader
    public void skipValue() throws IOException {
    }

    @Override
    public String toString() {
        return "JsonReader(" + this.source + ")";
    }

    @Override  // com.airbnb.lottie.parser.moshi.JsonReader
    public Token wB() throws IOException {
    }

    @Override  // com.airbnb.lottie.parser.moshi.JsonReader
    public void wC() throws IOException {
    }

    private boolean wD() throws IOException {
    }
}

