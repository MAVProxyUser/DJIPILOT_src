package com.google.firebase.encoders.json;

import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.ValueEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.io.IOException;
import java.io.Writer;
import java.text.DateFormat;
import java.util.Date;
import java.util.Map;

public final class JsonDataEncoderBuilder implements EncoderConfig {
    static final class TimestampEncoder implements ValueEncoder {
        private static final DateFormat rfc339;

        static {
        }

        private TimestampEncoder() {
        }

        TimestampEncoder(com.google.firebase.encoders.json.JsonDataEncoderBuilder.1 jsonDataEncoderBuilder$10) {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
            this.encode(((Date)object0), ((ValueEncoderContext)object1));
        }

        public void encode(Date date0, ValueEncoderContext valueEncoderContext0) throws IOException {
        }
    }

    private static final ValueEncoder BOOLEAN_ENCODER;
    private static final ObjectEncoder DEFAULT_FALLBACK_ENCODER;
    private static final ValueEncoder STRING_ENCODER;
    private static final TimestampEncoder TIMESTAMP_ENCODER;
    private ObjectEncoder fallbackEncoder;
    private boolean ignoreNullValues;
    private final Map objectEncoders;
    private final Map valueEncoders;

    static {
    }

    static Map access$100(JsonDataEncoderBuilder jsonDataEncoderBuilder0) {
    }

    static Map access$200(JsonDataEncoderBuilder jsonDataEncoderBuilder0) {
    }

    static ObjectEncoder access$300(JsonDataEncoderBuilder jsonDataEncoderBuilder0) {
        return jsonDataEncoderBuilder0.fallbackEncoder;
    }

    static boolean access$400(JsonDataEncoderBuilder jsonDataEncoderBuilder0) {
        return jsonDataEncoderBuilder0.ignoreNullValues;
    }

    public DataEncoder build() {
        return new DataEncoder() {
            @Override  // com.google.firebase.encoders.DataEncoder
            public String encode(Object object0) {
            }

            @Override  // com.google.firebase.encoders.DataEncoder
            public void encode(Object object0, Writer writer0) throws IOException {
            }
        };
    }

    public JsonDataEncoderBuilder configureWith(Configurator configurator0) {
    }

    public JsonDataEncoderBuilder ignoreNullValues(boolean z) {
    }

    static void lambda$static$0(Object object0, ObjectEncoderContext objectEncoderContext0) throws IOException {
    }

    static void lambda$static$1(String s, ValueEncoderContext valueEncoderContext0) throws IOException {
    }

    static void lambda$static$2(Boolean boolean0, ValueEncoderContext valueEncoderContext0) throws IOException {
    }

    @Override  // com.google.firebase.encoders.config.EncoderConfig
    public EncoderConfig registerEncoder(Class class0, ObjectEncoder objectEncoder0) {
    }

    @Override  // com.google.firebase.encoders.config.EncoderConfig
    public EncoderConfig registerEncoder(Class class0, ValueEncoder valueEncoder0) {
    }

    public JsonDataEncoderBuilder registerEncoder(Class class0, ObjectEncoder objectEncoder0) {
    }

    public JsonDataEncoderBuilder registerEncoder(Class class0, ValueEncoder valueEncoder0) {
    }

    public JsonDataEncoderBuilder registerFallbackEncoder(ObjectEncoder objectEncoder0) {
        this.fallbackEncoder = objectEncoder0;
        return this;
    }
}

