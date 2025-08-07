package com.amazonaws.util.json;

import com.amazonaws.AmazonClientException;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.util.Date;

final class JacksonFactory implements AwsJsonFactory {
    static final class JacksonReader implements AwsJsonReader {
        private JsonToken nextToken;
        private JsonParser reader;

        public JacksonReader(JsonFactory jsonFactory0, Reader reader0) {
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public void beginArray() throws IOException {
            this.nextToken();
            this.expect(JsonToken.START_ARRAY);
            this.clearToken();
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public void beginObject() throws IOException {
        }

        private void clearToken() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public void close() throws IOException {
            this.reader.close();
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public void endArray() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public void endObject() throws IOException {
        }

        private void expect(JsonToken jsonToken0) throws IOException {
            if(this.nextToken == jsonToken0) {
                return;
            }
            throw new IOException("Expected " + jsonToken0 + " but was " + jsonToken0);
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

        private void nextToken() throws IOException {
            if(this.nextToken == null) {
                this.nextToken = this.reader.nextToken();
            }
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public AwsJsonToken peek() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonReader
        public void skipValue() throws IOException {
        }
    }

    static final class JacksonWriter implements AwsJsonWriter {
        private static final int NEGATIVE_THREE;
        private JsonGenerator writer;

        public JacksonWriter(JsonFactory jsonFactory0, Writer writer0) {
            try {
                this.writer = jsonFactory0.createGenerator(writer0);
                return;
            }
            catch(IOException iOException0) {
                throw new AmazonClientException("Failed to create json writer", iOException0);
            }
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter beginArray() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter beginObject() throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public void close() throws IOException {
            this.writer.close();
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
            this.writer.writeFieldName(s);
            return this;
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter value() throws IOException {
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
            this.writer.writeString(s);
            return this;
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter value(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter value(Date date0) throws IOException {
            BigDecimal bigDecimal0 = BigDecimal.valueOf(date0.getTime());
            this.writer.writeNumber(bigDecimal0.scaleByPowerOfTen(-3).toPlainString());
            return this;
        }

        @Override  // com.amazonaws.util.json.AwsJsonWriter
        public AwsJsonWriter value(boolean z) throws IOException {
        }
    }

    private final JsonFactory factory;

    static AwsJsonToken access$000(JsonToken jsonToken0) {
    }

    private static AwsJsonToken convert(JsonToken jsonToken0) {
        if(jsonToken0 == null) {
            return null;
        }
        switch(com.amazonaws.util.json.JacksonFactory.1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[jsonToken0.ordinal()]) {
            case 1: {
                return AwsJsonToken.BEGIN_ARRAY;
            }
            case 2: {
                return AwsJsonToken.END_ARRAY;
            }
            case 3: {
                return AwsJsonToken.BEGIN_OBJECT;
            }
            case 4: {
                return AwsJsonToken.END_OBJECT;
            }
            case 5: {
                return AwsJsonToken.FIELD_NAME;
            }
            case 6: 
            case 7: {
                return AwsJsonToken.VALUE_BOOLEAN;
            }
            case 8: 
            case 9: {
                return AwsJsonToken.VALUE_NUMBER;
            }
            case 10: {
                return AwsJsonToken.VALUE_NULL;
            }
            case 11: {
                return AwsJsonToken.VALUE_STRING;
            }
            default: {
                return AwsJsonToken.UNKNOWN;
            }
        }
    }

    @Override  // com.amazonaws.util.json.AwsJsonFactory
    public AwsJsonReader getJsonReader(Reader reader0) {
    }

    @Override  // com.amazonaws.util.json.AwsJsonFactory
    public AwsJsonWriter getJsonWriter(Writer writer0) {
    }

    class com.amazonaws.util.json.JacksonFactory.1 {
        static final int[] $SwitchMap$com$fasterxml$jackson$core$JsonToken;

        static {
            com.amazonaws.util.json.JacksonFactory.1.$SwitchMap$com$fasterxml$jackson$core$JsonToken = new int[JsonToken.values().length];
            try {
                com.amazonaws.util.json.JacksonFactory.1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.START_ARRAY.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.util.json.JacksonFactory.1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.END_ARRAY.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.util.json.JacksonFactory.1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.START_OBJECT.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.util.json.JacksonFactory.1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.END_OBJECT.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.util.json.JacksonFactory.1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.FIELD_NAME.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.util.json.JacksonFactory.1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_TRUE.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.util.json.JacksonFactory.1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_FALSE.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.util.json.JacksonFactory.1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NUMBER_INT.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.util.json.JacksonFactory.1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.util.json.JacksonFactory.1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NULL.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.util.json.JacksonFactory.1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_STRING.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

