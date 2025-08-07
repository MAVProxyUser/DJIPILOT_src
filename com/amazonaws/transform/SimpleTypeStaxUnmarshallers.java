package com.amazonaws.transform;

import com.amazonaws.logging.Log;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Date;

public class SimpleTypeStaxUnmarshallers {
    public static class BigDecimalStaxUnmarshaller implements Unmarshaller {
        private static BigDecimalStaxUnmarshaller instance;

        public static BigDecimalStaxUnmarshaller getInstance() {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }

        public BigDecimal unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
        }
    }

    public static class BigIntegerStaxUnmarshaller implements Unmarshaller {
        private static BigIntegerStaxUnmarshaller instance;

        public static BigIntegerStaxUnmarshaller getInstance() {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }

        public BigInteger unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
            String s = staxUnmarshallerContext0.readText();
            return s == null ? null : new BigInteger(s);
        }
    }

    public static class BooleanStaxUnmarshaller implements Unmarshaller {
        private static BooleanStaxUnmarshaller instance;

        public static BooleanStaxUnmarshaller getInstance() {
        }

        public Boolean unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static class ByteBufferStaxUnmarshaller implements Unmarshaller {
        private static ByteBufferStaxUnmarshaller instance;

        public static ByteBufferStaxUnmarshaller getInstance() {
            if(ByteBufferStaxUnmarshaller.instance == null) {
                ByteBufferStaxUnmarshaller.instance = new ByteBufferStaxUnmarshaller();
            }
            return ByteBufferStaxUnmarshaller.instance;
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
            return this.unmarshall(((StaxUnmarshallerContext)object0));
        }

        public ByteBuffer unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
        }
    }

    public static class ByteStaxUnmarshaller implements Unmarshaller {
        private static ByteStaxUnmarshaller instance;

        public static ByteStaxUnmarshaller getInstance() {
            if(ByteStaxUnmarshaller.instance == null) {
                ByteStaxUnmarshaller.instance = new ByteStaxUnmarshaller();
            }
            return ByteStaxUnmarshaller.instance;
        }

        public Byte unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static class DateStaxUnmarshaller implements Unmarshaller {
        private static DateStaxUnmarshaller instance;

        public static DateStaxUnmarshaller getInstance() {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
            return this.unmarshall(((StaxUnmarshallerContext)object0));
        }

        public Date unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
        }
    }

    public static class DoubleStaxUnmarshaller implements Unmarshaller {
        private static DoubleStaxUnmarshaller instance;

        public static DoubleStaxUnmarshaller getInstance() {
        }

        public Double unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static class FloatStaxUnmarshaller implements Unmarshaller {
        private static FloatStaxUnmarshaller instance;

        public static FloatStaxUnmarshaller getInstance() {
        }

        public Float unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static class IntegerStaxUnmarshaller implements Unmarshaller {
        private static IntegerStaxUnmarshaller instance;

        public static IntegerStaxUnmarshaller getInstance() {
        }

        public Integer unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
            return this.unmarshall(((StaxUnmarshallerContext)object0));
        }
    }

    public static class LongStaxUnmarshaller implements Unmarshaller {
        private static LongStaxUnmarshaller instance;

        public static LongStaxUnmarshaller getInstance() {
        }

        public Long unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static class StringStaxUnmarshaller implements Unmarshaller {
        private static StringStaxUnmarshaller instance;

        public static StringStaxUnmarshaller getInstance() {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }

        public String unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
        }
    }

    private static Log log;

    static {
    }

    static Log access$000() {
    }
}

