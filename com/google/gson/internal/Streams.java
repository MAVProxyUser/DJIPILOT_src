package com.google.gson.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonNull;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

public final class Streams {
    static final class AppendableWriter extends Writer {
        static class CurrentWrite implements CharSequence {
            char[] chars;

            @Override
            public char charAt(int v) {
            }

            @Override
            public int length() {
            }

            @Override
            public CharSequence subSequence(int v, int v1) {
            }
        }

        private final Appendable appendable;
        private final CurrentWrite currentWrite;

        AppendableWriter(Appendable appendable0) {
        }

        @Override
        public void close() {
        }

        @Override
        public void flush() {
        }

        @Override
        public void write(int v) throws IOException {
        }

        @Override
        public void write(char[] arr_c, int v, int v1) throws IOException {
        }
    }

    private Streams() {
        throw new UnsupportedOperationException();
    }

    public static JsonElement parse(JsonReader jsonReader0) throws JsonParseException {
        try {
            jsonReader0.peek();
            goto label_5;
        }
        catch(EOFException eOFException0) {
            int v = 1;
            goto label_15;
        label_5:
            v = 0;
            try {
                return (JsonElement)TypeAdapters.JSON_ELEMENT.read(jsonReader0);
            }
            catch(EOFException eOFException0) {
            }
            catch(MalformedJsonException malformedJsonException0) {
                throw new JsonSyntaxException(malformedJsonException0);
            }
            catch(IOException iOException0) {
                throw new JsonIOException(iOException0);
            }
            catch(NumberFormatException numberFormatException0) {
                throw new JsonSyntaxException(numberFormatException0);
            }
        }
        catch(MalformedJsonException malformedJsonException0) {
            throw new JsonSyntaxException(malformedJsonException0);
        }
        catch(IOException iOException0) {
            throw new JsonIOException(iOException0);
        }
        catch(NumberFormatException numberFormatException0) {
            throw new JsonSyntaxException(numberFormatException0);
        }
    label_15:
        if(v != 0) {
            return JsonNull.INSTANCE;
        }
        throw new JsonSyntaxException(eOFException0);
    }

    public static void write(JsonElement jsonElement0, JsonWriter jsonWriter0) throws IOException {
    }

    public static Writer writerForAppendable(Appendable appendable0) {
    }
}

