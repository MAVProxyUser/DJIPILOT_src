package com.amazonaws.util.json;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.util.Date;

final class GsonFactory implements AwsJsonFactory {
    static final class GsonReader implements AwsJsonReader {
        private final JsonReader reader;

        public GsonReader(Reader reader0) {
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public void beginArray() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public void beginObject() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public void close() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public void endArray() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public void endObject() throws IOException {
            this.reader.endObject();
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public boolean hasNext() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public boolean isContainer() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public String nextName() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public String nextString() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public AwsJsonToken peek() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public void skipValue() throws IOException {
            this.reader.skipValue();
        }
    }

    static final class GsonWriter implements AwsJsonWriter {
        private static final int NEGATIVE_THREE;
        private final JsonWriter writer;

        public GsonWriter(Writer writer0) {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter beginArray() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter beginObject() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public void close() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter endArray() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter endObject() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public void flush() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter name(String s) throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter value() throws IOException {
            this.writer.nullValue();
            return this;
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter value(double f) throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter value(long v) throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter value(Number number0) throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter value(String s) throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter value(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter value(Date date0) throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter value(boolean z) throws IOException {
        }
    }

    static AwsJsonToken access$000(JsonToken jsonToken0) {
    }

    private static AwsJsonToken convert(JsonToken jsonToken0) {
    }

    @Override  // com.amazonaws.util.json.AwsJsonFactory
    public AwsJsonReader getJsonReader(Reader reader0) {
    }

    @Override  // com.amazonaws.util.json.AwsJsonFactory
    public AwsJsonWriter getJsonWriter(Writer writer0) {
    }

    class com.amazonaws.util.json.GsonFactory.1 {
        static final int[] $SwitchMap$com$google$gson$stream$JsonToken;

        static {
        }
    }

}

