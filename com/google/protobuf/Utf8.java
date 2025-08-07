package com.google.protobuf;

import java.nio.ByteBuffer;

final class Utf8 {
    static class DecodeUtil {
        static void access$1000(byte b, byte b1, byte b2, byte b3, char[] arr_c, int v) throws InvalidProtocolBufferException {
            DecodeUtil.handleFourBytes(b, b1, b2, b3, arr_c, v);
        }

        static boolean access$400(byte b) {
            return DecodeUtil.isOneByte(b);
        }

        static void access$500(byte b, char[] arr_c, int v) {
        }

        static boolean access$600(byte b) {
            return DecodeUtil.isTwoBytes(b);
        }

        static void access$700(byte b, byte b1, char[] arr_c, int v) throws InvalidProtocolBufferException {
        }

        static boolean access$800(byte b) {
            return DecodeUtil.isThreeBytes(b);
        }

        static void access$900(byte b, byte b1, byte b2, char[] arr_c, int v) throws InvalidProtocolBufferException {
            DecodeUtil.handleThreeBytes(b, b1, b2, arr_c, v);
        }

        private static void handleFourBytes(byte b, byte b1, byte b2, byte b3, char[] arr_c, int v) throws InvalidProtocolBufferException {
        }

        private static void handleOneByte(byte b, char[] arr_c, int v) {
        }

        private static void handleThreeBytes(byte b, byte b1, byte b2, char[] arr_c, int v) throws InvalidProtocolBufferException {
            if(!DecodeUtil.isNotTrailingByte(b1) && (b != 0xFFFFFFE0 || b1 >= 0xFFFFFFA0) && (b != -19 || b1 < 0xFFFFFFA0) && !DecodeUtil.isNotTrailingByte(b2)) {
                arr_c[v] = (char)((b & 15) << 12 | (b1 & 0x3F) << 6 | b2 & 0x3F);
                return;
            }
            throw InvalidProtocolBufferException.invalidUtf8();
        }

        private static void handleTwoBytes(byte b, byte b1, char[] arr_c, int v) throws InvalidProtocolBufferException {
        }

        private static char highSurrogate(int v) {
            return (char)((v >>> 10) + 0xD7C0);
        }

        private static boolean isNotTrailingByte(byte b) {
        }

        private static boolean isOneByte(byte b) {
        }

        private static boolean isThreeBytes(byte b) {
        }

        private static boolean isTwoBytes(byte b) {
        }

        private static char lowSurrogate(int v) {
        }

        private static int trailingByteValue(byte b) {
        }
    }

    static abstract class Processor {
        final String decodeUtf8(ByteBuffer byteBuffer0, int v, int v1) throws InvalidProtocolBufferException {
        }

        abstract String decodeUtf8(byte[] arg1, int arg2, int arg3) throws InvalidProtocolBufferException;

        final String decodeUtf8Default(ByteBuffer byteBuffer0, int v, int v1) throws InvalidProtocolBufferException {
        }

        abstract String decodeUtf8Direct(ByteBuffer arg1, int arg2, int arg3) throws InvalidProtocolBufferException;

        abstract int encodeUtf8(CharSequence arg1, byte[] arg2, int arg3, int arg4);

        final void encodeUtf8(CharSequence charSequence0, ByteBuffer byteBuffer0) {
        }

        final void encodeUtf8Default(CharSequence charSequence0, ByteBuffer byteBuffer0) {
        }

        abstract void encodeUtf8Direct(CharSequence arg1, ByteBuffer arg2);

        final boolean isValidUtf8(ByteBuffer byteBuffer0, int v, int v1) {
        }

        final boolean isValidUtf8(byte[] arr_b, int v, int v1) {
            return this.partialIsValidUtf8(0, arr_b, v, v1) == 0;
        }

        private static int partialIsValidUtf8(ByteBuffer byteBuffer0, int v, int v1) {
        }

        final int partialIsValidUtf8(int v, ByteBuffer byteBuffer0, int v1, int v2) {
        }

        abstract int partialIsValidUtf8(int arg1, byte[] arg2, int arg3, int arg4);

        final int partialIsValidUtf8Default(int v, ByteBuffer byteBuffer0, int v1, int v2) {
            int v7;
            if(v != 0) {
                if(v1 >= v2) {
                    return v;
                }
                if(((byte)v) < 0xFFFFFFE0) {
                    if(((byte)v) >= -62) {
                        return byteBuffer0.get(v1) <= -65 ? Processor.partialIsValidUtf8(byteBuffer0, v1 + 1, v2) : -1;
                    }
                    return -1;
                }
                if(((byte)v) < -16) {
                    int v3 = (byte)(~(v >> 8));
                    if(v3 == 0) {
                        int v4 = byteBuffer0.get(v1);
                        if(v1 + 1 >= v2) {
                            return Utf8.incompleteStateFor(((byte)v), v4);
                        }
                        ++v1;
                        v3 = v4;
                    }
                    if(v3 <= -65 && (((byte)v) != 0xFFFFFFE0 || v3 >= 0xFFFFFFA0) && (((byte)v) != -19 || v3 < 0xFFFFFFA0)) {
                        return byteBuffer0.get(v1) <= -65 ? Processor.partialIsValidUtf8(byteBuffer0, v1 + 1, v2) : -1;
                    }
                    return -1;
                }
                int v5 = (byte)(~(v >> 8));
                int v6 = 0;
                if(v5 == 0) {
                    v7 = v1 + 1;
                    v5 = byteBuffer0.get(v1);
                    if(v7 < v2) {
                        goto label_27;
                    }
                    return Utf8.incompleteStateFor(((byte)v), v5);
                }
                v6 = (byte)(v >> 16);
                v7 = v1;
            label_27:
                if(v6 == 0) {
                    v6 = byteBuffer0.get(v7);
                    if(v7 + 1 >= v2) {
                        return Utf8.access$100(((byte)v), v5, v6);
                    }
                    ++v7;
                }
                if(v5 <= -65 && (((byte)v) << 28) + (v5 + 0x70) >> 30 == 0 && v6 <= -65) {
                    return byteBuffer0.get(v7) <= -65 ? Processor.partialIsValidUtf8(byteBuffer0, v7 + 1, v2) : -1;
                }
                return -1;
            }
            return Processor.partialIsValidUtf8(byteBuffer0, v1, v2);
        }

        abstract int partialIsValidUtf8Direct(int arg1, ByteBuffer arg2, int arg3, int arg4);
    }

    static final class SafeProcessor extends Processor {
        @Override  // com.google.protobuf.Utf8$Processor
        String decodeUtf8(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.Utf8$Processor
        String decodeUtf8Direct(ByteBuffer byteBuffer0, int v, int v1) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.Utf8$Processor
        int encodeUtf8(CharSequence charSequence0, byte[] arr_b, int v, int v1) {
        }

        @Override  // com.google.protobuf.Utf8$Processor
        void encodeUtf8Direct(CharSequence charSequence0, ByteBuffer byteBuffer0) {
        }

        private static int partialIsValidUtf8(byte[] arr_b, int v, int v1) {
        }

        @Override  // com.google.protobuf.Utf8$Processor
        int partialIsValidUtf8(int v, byte[] arr_b, int v1, int v2) {
            int v7;
            if(v != 0) {
                if(v1 >= v2) {
                    return v;
                }
                if(((byte)v) < 0xFFFFFFE0) {
                    if(((byte)v) >= -62) {
                        return arr_b[v1] <= -65 ? SafeProcessor.partialIsValidUtf8(arr_b, v1 + 1, v2) : -1;
                    }
                    return -1;
                }
                if(((byte)v) < -16) {
                    int v3 = (byte)(~(v >> 8));
                    if(v3 == 0) {
                        int v4 = arr_b[v1];
                        if(v1 + 1 >= v2) {
                            return Utf8.access$000(((byte)v), v4);
                        }
                        ++v1;
                        v3 = v4;
                    }
                    if(v3 <= -65 && (((byte)v) != 0xFFFFFFE0 || v3 >= 0xFFFFFFA0) && (((byte)v) != -19 || v3 < 0xFFFFFFA0)) {
                        return arr_b[v1] <= -65 ? SafeProcessor.partialIsValidUtf8(arr_b, v1 + 1, v2) : -1;
                    }
                    return -1;
                }
                int v5 = (byte)(~(v >> 8));
                int v6 = 0;
                if(v5 == 0) {
                    v7 = v1 + 1;
                    v5 = arr_b[v1];
                    if(v7 < v2) {
                        goto label_27;
                    }
                    return Utf8.access$000(((byte)v), v5);
                }
                v6 = (byte)(v >> 16);
                v7 = v1;
            label_27:
                if(v6 == 0) {
                    v6 = arr_b[v7];
                    if(v7 + 1 >= v2) {
                        return Utf8.access$100(((byte)v), v5, v6);
                    }
                    ++v7;
                }
                if(v5 <= -65 && (((byte)v) << 28) + (v5 + 0x70) >> 30 == 0 && v6 <= -65) {
                    return arr_b[v7] <= -65 ? SafeProcessor.partialIsValidUtf8(arr_b, v7 + 1, v2) : -1;
                }
                return -1;
            }
            return SafeProcessor.partialIsValidUtf8(arr_b, v1, v2);
        }

        @Override  // com.google.protobuf.Utf8$Processor
        int partialIsValidUtf8Direct(int v, ByteBuffer byteBuffer0, int v1, int v2) {
        }

        private static int partialIsValidUtf8NonAscii(byte[] arr_b, int v, int v1) {
            while(true) {
            label_0:
                if(v >= v1) {
                    return 0;
                }
                int v2 = v + 1;
                int v3 = arr_b[v];
                if(v3 < 0) {
                    if(v3 < 0xFFFFFFE0) {
                        if(v2 >= v1) {
                            return v3;
                        }
                        if(v3 >= -62) {
                            v = v2 + 1;
                            if(arr_b[v2] <= -65) {
                                goto label_0;
                            }
                        }
                        return -1;
                    }
                    if(v3 < -16) {
                        if(v2 >= v1 - 1) {
                            return Utf8.access$1100(arr_b, v2, v1);
                        }
                        int v4 = arr_b[v2];
                        if(v4 <= -65 && (v3 != 0xFFFFFFE0 || v4 >= 0xFFFFFFA0) && (v3 != -19 || v4 < 0xFFFFFFA0)) {
                            v = v2 + 2;
                            if(arr_b[v2 + 1] <= -65) {
                                goto label_0;
                            }
                        }
                        return -1;
                    }
                    if(v2 >= v1 - 2) {
                        return Utf8.access$1100(arr_b, v2, v1);
                    }
                    int v5 = arr_b[v2];
                    if(v5 <= -65 && (v3 << 28) + (v5 + 0x70) >> 30 == 0) {
                        int v6 = v2 + 2;
                        if(arr_b[v2 + 1] > -65) {
                            return -1;
                        }
                        v2 = v6 + 1;
                        if(arr_b[v6] <= -65) {
                            goto label_29;
                        }
                    }
                    return -1;
                }
            label_29:
                v = v2;
            }
        }
    }

    static class UnpairedSurrogateException extends IllegalArgumentException {
        UnpairedSurrogateException(int v, int v1) {
        }
    }

    static final class UnsafeProcessor extends Processor {
        @Override  // com.google.protobuf.Utf8$Processor
        String decodeUtf8(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.Utf8$Processor
        String decodeUtf8Direct(ByteBuffer byteBuffer0, int v, int v1) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.Utf8$Processor
        int encodeUtf8(CharSequence charSequence0, byte[] arr_b, int v, int v1) {
            long v8;
            long v2 = (long)v;
            long v3 = ((long)v1) + v2;
            int v4 = charSequence0.length();
            if(v4 <= v1 && arr_b.length - v1 >= v) {
                int v5 = 0;
                while(v5 < v4) {
                    int v6 = charSequence0.charAt(v5);
                    if(v6 >= 0x80) {
                        break;
                    }
                    UnsafeUtil.putByte(arr_b, v2, ((byte)v6));
                    ++v5;
                    v2 = 1L + v2;
                }
                if(v5 == v4) {
                    return (int)v2;
                }
                while(v5 < v4) {
                    int v7 = charSequence0.charAt(v5);
                    if(v7 < 0x80 && v2 < v3) {
                        UnsafeUtil.putByte(arr_b, v2, ((byte)v7));
                        v8 = v2 + 1L;
                        ++v5;
                        v2 = v8;
                        continue;
                    }
                    if(v7 < 0x800 && v2 <= v3 - 2L) {
                        UnsafeUtil.putByte(arr_b, v2, ((byte)(v7 >>> 6 | 960)));
                        UnsafeUtil.putByte(arr_b, v2 + 1L, ((byte)(v7 & 0x3F | 0x80)));
                        v8 = v2 + 2L;
                        ++v5;
                        v2 = v8;
                        continue;
                    }
                    if((v7 < 0xD800 || 0xDFFF < v7) && v2 <= v3 - 3L) {
                        UnsafeUtil.putByte(arr_b, v2, ((byte)(v7 >>> 12 | 480)));
                        UnsafeUtil.putByte(arr_b, v2 + 1L, ((byte)(v7 >>> 6 & 0x3F | 0x80)));
                        UnsafeUtil.putByte(arr_b, v2 + 2L, ((byte)(v7 & 0x3F | 0x80)));
                        v8 = v2 + 3L;
                        ++v5;
                        v2 = v8;
                        continue;
                    }
                    if(v2 <= v3 - 4L) {
                        if(v5 + 1 != v4) {
                            int v9 = charSequence0.charAt(v5 + 1);
                            if(Character.isSurrogatePair(((char)v7), ((char)v9))) {
                                int v10 = Character.toCodePoint(((char)v7), ((char)v9));
                                UnsafeUtil.putByte(arr_b, v2, ((byte)(v10 >>> 18 | 0xF0)));
                                UnsafeUtil.putByte(arr_b, v2 + 1L, ((byte)(v10 >>> 12 & 0x3F | 0x80)));
                                UnsafeUtil.putByte(arr_b, v2 + 2L, ((byte)(v10 >>> 6 & 0x3F | 0x80)));
                                v8 = v2 + 4L;
                                UnsafeUtil.putByte(arr_b, v2 + 3L, ((byte)(v10 & 0x3F | 0x80)));
                                ++v5;
                                ++v5;
                                v2 = v8;
                                continue;
                            }
                            ++v5;
                        }
                        throw new UnpairedSurrogateException(v5 - 1, v4);
                    }
                    if(0xD800 <= v7 && v7 <= 0xDFFF && (v5 + 1 == v4 || !Character.isSurrogatePair(((char)v7), charSequence0.charAt(v5 + 1)))) {
                        throw new UnpairedSurrogateException(v5, v4);
                    }
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char)v7) + " at index " + v2);
                }
                return (int)v2;
            }
            throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence0.charAt(v4 - 1) + " at index " + (v + v1));
        }

        @Override  // com.google.protobuf.Utf8$Processor
        void encodeUtf8Direct(CharSequence charSequence0, ByteBuffer byteBuffer0) {
        }

        static boolean isAvailable() {
        }

        private static int partialIsValidUtf8(long v, int v1) {
        }

        private static int partialIsValidUtf8(byte[] arr_b, long v, int v1) {
        }

        @Override  // com.google.protobuf.Utf8$Processor
        int partialIsValidUtf8(int v, byte[] arr_b, int v1, int v2) {
        }

        @Override  // com.google.protobuf.Utf8$Processor
        int partialIsValidUtf8Direct(int v, ByteBuffer byteBuffer0, int v1, int v2) {
            long v6;
            int v3 = 0;
            if((v1 | v2 | byteBuffer0.limit() - v2) >= 0) {
                long v4 = UnsafeUtil.addressOffset(byteBuffer0) + ((long)v1);
                long v5 = ((long)(v2 - v1)) + v4;
                if(v != 0) {
                    if(v4 >= v5) {
                        return v;
                    }
                    if(((byte)v) < 0xFFFFFFE0) {
                        if(((byte)v) >= -62) {
                            v6 = v4 + 1L;
                            return UnsafeUtil.getByte(v4) <= -65 ? UnsafeProcessor.partialIsValidUtf8(v6, ((int)(v5 - v6))) : -1;
                        }
                        return -1;
                    }
                    if(((byte)v) < -16) {
                        int v7 = (byte)(~(v >> 8));
                        if(v7 == 0) {
                            v7 = UnsafeUtil.getByte(v4);
                            if(v4 + 1L >= v5) {
                                return Utf8.incompleteStateFor(((byte)v), v7);
                            }
                            ++v4;
                        }
                        if(v7 <= -65 && (((byte)v) != 0xFFFFFFE0 || v7 >= 0xFFFFFFA0) && (((byte)v) != -19 || v7 < 0xFFFFFFA0)) {
                            v6 = v4 + 1L;
                            return UnsafeUtil.getByte(v4) <= -65 ? UnsafeProcessor.partialIsValidUtf8(v6, ((int)(v5 - v6))) : -1;
                        }
                        return -1;
                    }
                    int v8 = (byte)(~(v >> 8));
                    if(v8 == 0) {
                        v8 = UnsafeUtil.getByte(v4);
                        if(v4 + 1L >= v5) {
                            return Utf8.incompleteStateFor(((byte)v), v8);
                        }
                        ++v4;
                    }
                    else {
                        v3 = (byte)(v >> 16);
                    }
                    if(v3 == 0) {
                        v3 = UnsafeUtil.getByte(v4);
                        if(v4 + 1L >= v5) {
                            return Utf8.access$100(((byte)v), v8, v3);
                        }
                        ++v4;
                    }
                    if(v8 <= -65 && (((byte)v) << 28) + (v8 + 0x70) >> 30 == 0 && v3 <= -65) {
                        v6 = v4 + 1L;
                        return UnsafeUtil.getByte(v4) <= -65 ? UnsafeProcessor.partialIsValidUtf8(v6, ((int)(v5 - v6))) : -1;
                    }
                    return -1;
                }
                return UnsafeProcessor.partialIsValidUtf8(v4, ((int)(v5 - v4)));
            }
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", byteBuffer0.limit(), v1, v2));
        }

        private static int unsafeEstimateConsecutiveAscii(long v, int v1) {
            if(v1 < 16) {
                return 0;
            }
            int v2 = 8 - (((int)v) & 7);
            long v3 = v;
            int v4 = v2;
            while(v4 > 0) {
                if(UnsafeUtil.getByte(v3) < 0) {
                    return v2 - v4;
                }
                --v4;
                v3 = 1L + v3;
            }
            int v5;
            for(v5 = v1 - v2; v5 >= 8 && (UnsafeUtil.getLong(v3) & 0x8080808080808080L) == 0L; v5 += -8) {
                v3 += 8L;
            }
            return v1 - v5;
        }

        private static int unsafeEstimateConsecutiveAscii(byte[] arr_b, long v, int v1) {
        }

        private static int unsafeIncompleteStateFor(long v, int v1, int v2) {
        }

        private static int unsafeIncompleteStateFor(byte[] arr_b, int v, long v1, int v2) {
        }
    }

    private static final long ASCII_MASK_LONG;
    public static final int COMPLETE;
    public static final int MALFORMED;
    static final int MAX_BYTES_PER_CHAR;
    private static final int UNSAFE_COUNT_ASCII_THRESHOLD;
    private static final Processor processor;

    static {
        SafeProcessor utf8$SafeProcessor0 = (UnsafeProcessor.isAvailable()) && !Android.isOnAndroidDevice() ? new UnsafeProcessor() : new SafeProcessor();
        Utf8.processor = utf8$SafeProcessor0;
    }

    static int access$100(int v, int v1, int v2) {
    }

    static int access$1100(byte[] arr_b, int v, int v1) {
    }

    static int access$1200(int v) {
    }

    static int access$200(ByteBuffer byteBuffer0, int v, int v1) {
    }

    static int access$300(ByteBuffer byteBuffer0, int v, int v1, int v2) {
    }

    static String decodeUtf8(ByteBuffer byteBuffer0, int v, int v1) throws InvalidProtocolBufferException {
    }

    static String decodeUtf8(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
    }

    static int encode(CharSequence charSequence0, byte[] arr_b, int v, int v1) {
    }

    static void encodeUtf8(CharSequence charSequence0, ByteBuffer byteBuffer0) {
        Utf8.processor.encodeUtf8(charSequence0, byteBuffer0);
    }

    static int encodedLength(CharSequence charSequence0) {
        int v = charSequence0.length();
        int v1;
        for(v1 = 0; v1 < v && charSequence0.charAt(v1) < 0x80; ++v1) {
        }
        int v2 = v;
        while(v1 < v) {
            int v3 = charSequence0.charAt(v1);
            if(v3 < 0x800) {
                v2 += 0x7F - v3 >>> 0x1F;
                ++v1;
                continue;
            }
            v2 += Utf8.encodedLengthGeneral(charSequence0, v1);
            break;
        }
        if(v2 >= v) {
            return v2;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long)v2) + 0x100000000L));
    }

    private static int encodedLengthGeneral(CharSequence charSequence0, int v) {
    }

    private static int estimateConsecutiveAscii(ByteBuffer byteBuffer0, int v, int v1) {
    }

    private static int incompleteStateFor(int v) {
    }

    private static int incompleteStateFor(int v, int v1) {
    }

    private static int incompleteStateFor(int v, int v1, int v2) {
        return v > -12 || v1 > -65 || v2 > -65 ? -1 : v ^ v1 << 8 ^ v2 << 16;
    }

    private static int incompleteStateFor(ByteBuffer byteBuffer0, int v, int v1, int v2) {
        switch(v2) {
            case 0: {
                return Utf8.incompleteStateFor(v);
            }
            case 1: {
                return Utf8.incompleteStateFor(v, byteBuffer0.get(v1));
            }
            case 2: {
                return Utf8.incompleteStateFor(v, byteBuffer0.get(v1), byteBuffer0.get(v1 + 1));
            }
            default: {
                throw new AssertionError();
            }
        }
    }

    private static int incompleteStateFor(byte[] arr_b, int v, int v1) {
    }

    static boolean isValidUtf8(ByteBuffer byteBuffer0) {
    }

    public static boolean isValidUtf8(byte[] arr_b) {
    }

    public static boolean isValidUtf8(byte[] arr_b, int v, int v1) {
        return Utf8.processor.isValidUtf8(arr_b, v, v1);
    }

    static int partialIsValidUtf8(int v, ByteBuffer byteBuffer0, int v1, int v2) {
    }

    public static int partialIsValidUtf8(int v, byte[] arr_b, int v1, int v2) {
        return Utf8.processor.partialIsValidUtf8(v, arr_b, v1, v2);
    }
}

