package org.msgpack.core;

import java.io.Closeable;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import org.msgpack.core.buffer.MessageBuffer;
import org.msgpack.core.buffer.MessageBufferInput;
import org.msgpack.value.ImmutableValue;
import org.msgpack.value.Variable;

public class MessageUnpacker implements Closeable {
    static final boolean $assertionsDisabled;
    private static final MessageBuffer EMPTY_BUFFER;
    private static final String EMPTY_STRING;
    private final CodingErrorAction actionOnMalformedString;
    private final CodingErrorAction actionOnUnmappableString;
    private final boolean allowReadingBinaryAsString;
    private final boolean allowReadingStringAsBinary;
    private MessageBuffer buffer;
    private CharBuffer decodeBuffer;
    private StringBuilder decodeStringBuffer;
    private CharsetDecoder decoder;
    private MessageBufferInput in;
    private int nextReadPosition;
    private final MessageBuffer numberBuffer;
    private int position;
    private final int stringDecoderBufferSize;
    private final int stringSizeLimit;
    private long totalReadBytes;

    static {
    }

    protected MessageUnpacker(MessageBufferInput messageBufferInput0, UnpackerConfig messagePack$UnpackerConfig0) {
    }

    @Override
    public void close() throws IOException {
    }

    private String decodeStringFastPath(int v) {
    }

    private MessageBuffer getNextBuffer() throws IOException {
    }

    public MessageFormat getNextFormat() throws IOException {
    }

    public long getTotalReadBytes() {
    }

    private void handleCoderError(CoderResult coderResult0) throws CharacterCodingException {
    }

    public boolean hasNext() throws IOException {
        while(this.buffer.size() <= this.position) {
            MessageBuffer messageBuffer0 = this.in.next();
            if(messageBuffer0 == null) {
                return false;
            }
            this.totalReadBytes += (long)this.buffer.size();
            this.buffer = messageBuffer0;
            this.position = 0;
        }
        return true;
    }

    private void nextBuffer() throws IOException {
    }

    private static MessageIntegerOverflowException overflowI16(short v) {
    }

    private static MessageIntegerOverflowException overflowI32(int v) {
    }

    private static MessageIntegerOverflowException overflowI64(long v) {
        return new MessageIntegerOverflowException(BigInteger.valueOf(v));
    }

    private static MessageIntegerOverflowException overflowU16(short v) {
    }

    private static MessageIntegerOverflowException overflowU32(int v) {
    }

    private static MessageSizeException overflowU32Size(int v) {
    }

    private static MessageIntegerOverflowException overflowU64(long v) {
    }

    private static MessageIntegerOverflowException overflowU8(byte b) {
    }

    private MessageBuffer prepareNumberBuffer(int v) throws IOException {
    }

    private byte readByte() throws IOException {
        int v = this.position;
        if(this.buffer.size() > v) {
            byte b = this.buffer.getByte(v);
            ++this.position;
            return b;
        }
        this.nextBuffer();
        if(this.buffer.size() > 0) {
            byte b1 = this.buffer.getByte(0);
            this.position = 1;
            return b1;
        }
        return this.readByte();
    }

    private double readDouble() throws IOException {
    }

    private float readFloat() throws IOException {
    }

    private int readInt() throws IOException {
    }

    private long readLong() throws IOException {
    }

    private int readNextLength16() throws IOException {
    }

    private int readNextLength32() throws IOException {
    }

    private int readNextLength8() throws IOException {
        return this.readByte() & 0xFF;
    }

    public void readPayload(ByteBuffer byteBuffer0) throws IOException {
    }

    public void readPayload(byte[] arr_b) throws IOException {
    }

    public void readPayload(byte[] arr_b, int v, int v1) throws IOException {
    }

    public byte[] readPayload(int v) throws IOException {
    }

    public MessageBuffer readPayloadAsReference(int v) throws IOException {
    }

    private short readShort() throws IOException {
    }

    public MessageBufferInput reset(MessageBufferInput messageBufferInput0) throws IOException {
    }

    private void resetDecoder() {
    }

    private void skipPayload(int v) throws IOException {
    }

    public void skipValue() throws IOException {
        int v3;
        int v2;
        int v = 1;
    label_1:
        while(v > 0) {
            int v1 = this.readByte();
            switch(org.msgpack.core.MessageUnpacker.1.$SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.valueOf(((byte)v1)).ordinal()]) {
                case 5: {
                    v2 = v1 & 15;
                    v3 = v2 * 2;
                    v += v3;
                    --v;
                    continue label_1;
                }
                case 6: {
                    v3 = v1 & 15;
                    v += v3;
                    --v;
                    continue label_1;
                }
                case 7: {
                    this.skipPayload(v1 & 0x1F);
                    --v;
                    continue label_1;
                }
                case 8: 
                case 9: {
                    this.skipPayload(1);
                    --v;
                    continue label_1;
                }
                case 10: 
                case 11: {
                    this.skipPayload(2);
                    --v;
                    continue label_1;
                }
                case 12: 
                case 13: 
                case 14: {
                    this.skipPayload(4);
                    --v;
                    continue label_1;
                }
                case 15: 
                case 16: 
                case 17: {
                    this.skipPayload(8);
                    --v;
                    continue label_1;
                }
                case 18: 
                case 19: {
                    this.skipPayload(this.readNextLength8());
                    --v;
                    continue label_1;
                }
                case 20: 
                case 21: {
                    this.skipPayload(this.readNextLength16());
                    --v;
                    continue label_1;
                }
                case 22: 
                case 23: {
                    this.skipPayload(this.readNextLength32());
                    --v;
                    continue label_1;
                }
                case 24: {
                    this.skipPayload(2);
                    --v;
                    continue label_1;
                }
                case 25: {
                    this.skipPayload(3);
                    --v;
                    continue label_1;
                }
                case 26: {
                    this.skipPayload(5);
                    --v;
                    continue label_1;
                }
                case 27: {
                    this.skipPayload(9);
                    --v;
                    continue label_1;
                }
                case 28: {
                    this.skipPayload(17);
                    --v;
                    continue label_1;
                }
                case 29: {
                    this.skipPayload(this.readNextLength8() + 1);
                    --v;
                    continue label_1;
                }
                case 30: {
                    this.skipPayload(this.readNextLength16() + 1);
                    --v;
                    continue label_1;
                }
                case 0x1F: {
                    this.skipPayload(this.readNextLength32() + 1);
                    --v;
                    continue label_1;
                }
                case 0x20: {
                    v3 = this.readNextLength16();
                    v += v3;
                    --v;
                    continue label_1;
                }
                case 33: {
                    v3 = this.readNextLength32();
                    v += v3;
                    --v;
                    continue label_1;
                }
                case 34: {
                    v2 = this.readNextLength16();
                    v3 = v2 * 2;
                    v += v3;
                    --v;
                    continue label_1;
                }
                case 35: {
                    v2 = this.readNextLength32();
                    v3 = v2 * 2;
                    v += v3;
                    --v;
                    continue label_1;
                }
                case 36: {
                    throw new MessageNeverUsedFormatException("Encountered 0xC1 \"NEVER_USED\" byte");
                }
                default: {
                    --v;
                    continue label_1;
                }
            }
            throw new MessageNeverUsedFormatException("Encountered 0xC1 \"NEVER_USED\" byte");
        }
    }

    private int tryReadBinaryHeader(byte b) throws IOException {
    }

    private int tryReadStringHeader(byte b) throws IOException {
    }

    private static MessagePackException unexpected(String s, byte b) {
    }

    public int unpackArrayHeader() throws IOException {
    }

    public BigInteger unpackBigInteger() throws IOException {
    }

    public int unpackBinaryHeader() throws IOException {
        int v = this.readByte();
        if(Code.isFixedRaw(((byte)v))) {
            return v & 0x1F;
        }
        int v1 = this.tryReadBinaryHeader(((byte)v));
        if(v1 >= 0) {
            return v1;
        }
        if(this.allowReadingStringAsBinary) {
            int v2 = this.tryReadStringHeader(((byte)v));
            if(v2 >= 0) {
                return v2;
            }
        }
        throw MessageUnpacker.unexpected("Binary", ((byte)v));
    }

    public boolean unpackBoolean() throws IOException {
    }

    public byte unpackByte() throws IOException {
        byte b = this.readByte();
        if(Code.isFixInt(b)) {
            return b;
        }
        switch(b) {
            case -52: {
                goto label_5;
            }
            case -51: {
                goto label_9;
            }
            case -50: {
                goto label_13;
            }
            case -49: {
                goto label_17;
            }
            case 0xFFFFFFD0: {
                return this.readByte();
            }
            case 0xFFFFFFD1: {
                goto label_21;
            }
            case -46: {
                goto label_25;
            }
            case -45: {
                goto label_29;
            }
        }
        throw MessageUnpacker.unexpected("Integer", b);
    label_5:
        byte b1 = this.readByte();
        if(b1 >= 0) {
            return b1;
        }
        throw MessageUnpacker.overflowU8(b1);
    label_9:
        int v = this.readShort();
        if(v >= 0 && v <= 0x7F) {
            return (byte)v;
        }
        throw MessageUnpacker.overflowU16(((short)v));
    label_13:
        int v1 = this.readInt();
        if(v1 >= 0 && v1 <= 0x7F) {
            return (byte)v1;
        }
        throw MessageUnpacker.overflowU32(v1);
    label_17:
        long v2 = this.readLong();
        if(v2 >= 0L && v2 <= 0x7FL) {
            return (byte)(((int)v2));
        }
        throw MessageUnpacker.overflowU64(v2);
    label_21:
        int v3 = this.readShort();
        if(v3 >= 0xFFFFFF80 && v3 <= 0x7F) {
            return (byte)v3;
        }
        throw MessageUnpacker.overflowI16(((short)v3));
    label_25:
        int v4 = this.readInt();
        if(v4 >= 0xFFFFFF80 && v4 <= 0x7F) {
            return (byte)v4;
        }
        throw MessageUnpacker.overflowI32(v4);
    label_29:
        v2 = this.readLong();
        if(v2 >= 0xFFFFFFFFFFFFFF80L && v2 <= 0x7FL) {
            return (byte)(((int)v2));
        }
        throw MessageUnpacker.overflowI64(v2);
    }

    public double unpackDouble() throws IOException {
    }

    public ExtensionTypeHeader unpackExtensionTypeHeader() throws IOException {
        int v = this.readByte();
        switch(v) {
            case -57: {
                MessageBuffer messageBuffer0 = this.prepareNumberBuffer(2);
                int v1 = messageBuffer0.getByte(this.nextReadPosition) & 0xFF;
                return new ExtensionTypeHeader(messageBuffer0.getByte(this.nextReadPosition + 1), v1);
            }
            case -56: {
                MessageBuffer messageBuffer1 = this.prepareNumberBuffer(3);
                int v2 = messageBuffer1.getShort(this.nextReadPosition) & 0xFFFF;
                return new ExtensionTypeHeader(messageBuffer1.getByte(this.nextReadPosition + 2), v2);
            }
            case -55: {
                MessageBuffer messageBuffer2 = this.prepareNumberBuffer(5);
                int v3 = messageBuffer2.getInt(this.nextReadPosition);
                if(v3 >= 0) {
                    return new ExtensionTypeHeader(messageBuffer2.getByte(this.nextReadPosition + 4), v3);
                }
                throw MessageUnpacker.overflowU32Size(v3);
            }
            case -44: {
                return new ExtensionTypeHeader(this.readByte(), 1);
            }
            case -43: {
                return new ExtensionTypeHeader(this.readByte(), 2);
            }
            case -42: {
                return new ExtensionTypeHeader(this.readByte(), 4);
            }
            case -41: {
                return new ExtensionTypeHeader(this.readByte(), 8);
            }
            case -40: {
                return new ExtensionTypeHeader(this.readByte(), 16);
            }
            default: {
                throw MessageUnpacker.unexpected("Ext", ((byte)v));
            }
        }
    }

    public float unpackFloat() throws IOException {
    }

    public int unpackInt() throws IOException {
    }

    public long unpackLong() throws IOException {
        int v = this.readByte();
        if(Code.isFixInt(((byte)v))) {
            return (long)v;
        }
        switch(v) {
            case -52: {
                return (long)(this.readByte() & 0xFF);
            }
            case -51: {
                return (long)(this.readShort() & 0xFFFF);
            }
            case -50: {
                int v1 = this.readInt();
                return v1 >= 0 ? ((long)v1) : ((long)(v1 & 0x7FFFFFFF)) + 0x80000000L;
            }
            case -49: {
                long v2 = this.readLong();
                if(v2 >= 0L) {
                    return v2;
                }
                throw MessageUnpacker.overflowU64(v2);
            }
            case 0xFFFFFFD0: {
                return (long)this.readByte();
            }
            case 0xFFFFFFD1: {
                return (long)this.readShort();
            }
            case -46: {
                return (long)this.readInt();
            }
            case -45: {
                return this.readLong();
            }
            default: {
                throw MessageUnpacker.unexpected("Integer", ((byte)v));
            }
        }
    }

    public int unpackMapHeader() throws IOException {
        int v = this.readByte();
        if(Code.isFixedMap(((byte)v))) {
            return v & 15;
        }
        switch(v) {
            case -34: {
                return this.readNextLength16();
            }
            case -33: {
                return this.readNextLength32();
            }
            default: {
                throw MessageUnpacker.unexpected("Map", ((byte)v));
            }
        }
    }

    public void unpackNil() throws IOException {
        int v = this.readByte();
        if(v == 0xFFFFFFC0) {
            return;
        }
        throw MessageUnpacker.unexpected("Nil", ((byte)v));
    }

    public int unpackRawStringHeader() throws IOException {
        int v = this.readByte();
        if(Code.isFixedRaw(((byte)v))) {
            return v & 0x1F;
        }
        int v1 = this.tryReadStringHeader(((byte)v));
        if(v1 >= 0) {
            return v1;
        }
        if(this.allowReadingBinaryAsString) {
            int v2 = this.tryReadBinaryHeader(((byte)v));
            if(v2 >= 0) {
                return v2;
            }
        }
        throw MessageUnpacker.unexpected("String", ((byte)v));
    }

    public short unpackShort() throws IOException {
    }

    public String unpackString() throws IOException {
        CoderResult coderResult1;
        ByteBuffer byteBuffer1;
        int v = this.unpackRawStringHeader();
        if(v == 0) {
            return "";
        }
        int v1 = this.stringSizeLimit;
        if(v <= v1) {
            if(this.buffer.size() - this.position >= v) {
                return this.decodeStringFastPath(v);
            }
            this.resetDecoder();
            while(v > 0) {
                try {
                    int v2 = this.buffer.size() - this.position;
                    if(v2 >= v) {
                        this.decodeStringBuffer.append(this.decodeStringFastPath(v));
                        return this.decodeStringBuffer.toString();
                    }
                    if(v2 == 0) {
                        this.nextBuffer();
                        continue;
                    }
                    ByteBuffer byteBuffer0 = this.buffer.sliceAsByteBuffer(this.position, v2);
                    this.decodeBuffer.clear();
                    CoderResult coderResult0 = this.decoder.decode(byteBuffer0, this.decodeBuffer, false);
                    this.position = this.position;
                    v = v;
                    this.decodeStringBuffer.append(this.decodeBuffer.flip());
                    if(coderResult0.isError()) {
                        this.handleCoderError(coderResult0);
                    }
                    if(!coderResult0.isUnderflow() || 0 >= v2) {
                        continue;
                    }
                    byteBuffer1 = ByteBuffer.allocate(MessageUnpacker.utf8MultibyteCharacterSize(this.buffer.getByte(this.position)));
                    this.buffer.getBytes(this.position, this.buffer.size() - this.position, byteBuffer1);
                    while(true) {
                    label_27:
                        this.nextBuffer();
                        int v3 = byteBuffer1.remaining();
                        if(this.buffer.size() < v3) {
                            goto label_45;
                        }
                        this.buffer.getBytes(0, v3, byteBuffer1);
                        this.position = v3;
                        byteBuffer1.position(0);
                        this.decodeBuffer.clear();
                        coderResult1 = this.decoder.decode(byteBuffer1, this.decodeBuffer, false);
                        if(coderResult1.isError()) {
                            this.handleCoderError(coderResult1);
                        }
                        if((coderResult1.isOverflow()) || (coderResult1.isUnderflow()) && byteBuffer1.position() < byteBuffer1.limit()) {
                            goto label_41;
                        }
                        v -= byteBuffer1.limit();
                        this.decodeStringBuffer.append(this.decodeBuffer.flip());
                        break;
                    }
                }
                catch(CharacterCodingException characterCodingException0) {
                    throw new MessageStringCodingException(characterCodingException0);
                }
                continue;
                try {
                label_41:
                    coderResult1.throwException();
                    throw new MessageFormatException("Unexpected UTF-8 multibyte sequence");
                }
                catch(Exception exception0) {
                    try {
                        throw new MessageFormatException("Unexpected UTF-8 multibyte sequence", exception0);
                    label_45:
                        this.buffer.getBytes(0, this.buffer.size(), byteBuffer1);
                        this.position = this.buffer.size();
                        goto label_27;
                    }
                    catch(CharacterCodingException characterCodingException0) {
                    }
                    throw new MessageStringCodingException(characterCodingException0);
                }
                catch(CharacterCodingException characterCodingException0) {
                    throw new MessageStringCodingException(characterCodingException0);
                }
            }
            return this.decodeStringBuffer.toString();
        }
        throw new MessageSizeException(String.format("cannot unpack a String of size larger than %,d: %,d", v1, v), ((long)v));
    }

    public ImmutableValue unpackValue() throws IOException {
    }

    public Variable unpackValue(Variable variable0) throws IOException {
    }

    private static int utf8MultibyteCharacterSize(byte b) {
    }

    class org.msgpack.core.MessageUnpacker.1 {
        static final int[] $SwitchMap$org$msgpack$core$MessageFormat;
        static final int[] $SwitchMap$org$msgpack$value$ValueType;

        static {
        }
    }

}

