package com.amazonaws.transform;

import com.amazonaws.util.Base64;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Date;

public class SimpleTypeJsonUnmarshallers {
    public static class BigDecimalJsonUnmarshaller implements Unmarshaller {
        private static BigDecimalJsonUnmarshaller instance;

        public static BigDecimalJsonUnmarshaller getInstance() {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }

        public BigDecimal unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        }
    }

    public static class BigIntegerJsonUnmarshaller implements Unmarshaller {
        private static BigIntegerJsonUnmarshaller instance;

        public static BigIntegerJsonUnmarshaller getInstance() {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }

        public BigInteger unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        }
    }

    public static class BooleanJsonUnmarshaller implements Unmarshaller {
        private static BooleanJsonUnmarshaller instance;

        public static BooleanJsonUnmarshaller getInstance() {
        }

        public Boolean unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static class ByteBufferJsonUnmarshaller implements Unmarshaller {
        private static ByteBufferJsonUnmarshaller instance;

        public static ByteBufferJsonUnmarshaller getInstance() {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }

        public ByteBuffer unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
            return ByteBuffer.wrap(Base64.decode(jsonUnmarshallerContext0.getReader().nextString()));
        }
    }

    public static class ByteJsonUnmarshaller implements Unmarshaller {
        private static ByteJsonUnmarshaller instance;

        public static ByteJsonUnmarshaller getInstance() {
        }

        public Byte unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static class DateJsonUnmarshaller implements Unmarshaller {
        private static final int DATE_MULTIPLIER;
        private static DateJsonUnmarshaller instance;

        public static DateJsonUnmarshaller getInstance() {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }

        public Date unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        }
    }

    public static class DoubleJsonUnmarshaller implements Unmarshaller {
        private static DoubleJsonUnmarshaller instance;

        public static DoubleJsonUnmarshaller getInstance() {
        }

        public Double unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static class FloatJsonUnmarshaller implements Unmarshaller {
        private static FloatJsonUnmarshaller instance;

        public static FloatJsonUnmarshaller getInstance() {
        }

        public Float unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static class IntegerJsonUnmarshaller implements Unmarshaller {
        private static IntegerJsonUnmarshaller instance;

        public static IntegerJsonUnmarshaller getInstance() {
        }

        public Integer unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static class LongJsonUnmarshaller implements Unmarshaller {
        private static LongJsonUnmarshaller instance;

        public static LongJsonUnmarshaller getInstance() {
        }

        public Long unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
            String s = jsonUnmarshallerContext0.getReader().nextString();
            return s == null ? null : Long.parseLong(s);
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static class StringJsonUnmarshaller implements Unmarshaller {
        private static StringJsonUnmarshaller instance;

        public static StringJsonUnmarshaller getInstance() {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
            return this.unmarshall(((JsonUnmarshallerContext)object0));
        }

        public String unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        }
    }

}

