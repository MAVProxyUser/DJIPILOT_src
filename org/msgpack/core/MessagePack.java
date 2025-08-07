package org.msgpack.core;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;
import org.msgpack.core.buffer.MessageBufferInput;
import org.msgpack.core.buffer.MessageBufferOutput;
import org.msgpack.core.buffer.OutputStreamBufferOutput;

public class MessagePack {
    public static final class Code {
        public static final byte ARRAY16;
        public static final byte ARRAY32;
        public static final byte BIN16;
        public static final byte BIN32;
        public static final byte BIN8;
        public static final byte EXT16;
        public static final byte EXT32;
        public static final byte EXT8;
        public static final byte FALSE;
        public static final byte FIXARRAY_PREFIX;
        public static final byte FIXEXT1;
        public static final byte FIXEXT16;
        public static final byte FIXEXT2;
        public static final byte FIXEXT4;
        public static final byte FIXEXT8;
        public static final byte FIXMAP_PREFIX;
        public static final byte FIXSTR_PREFIX;
        public static final byte FLOAT32;
        public static final byte FLOAT64;
        public static final byte INT16;
        public static final byte INT32;
        public static final byte INT64;
        public static final byte INT8;
        public static final byte MAP16;
        public static final byte MAP32;
        public static final byte NEGFIXINT_PREFIX;
        public static final byte NEVER_USED;
        public static final byte NIL;
        public static final byte POSFIXINT_MASK;
        public static final byte STR16;
        public static final byte STR32;
        public static final byte STR8;
        public static final byte TRUE;
        public static final byte UINT16;
        public static final byte UINT32;
        public static final byte UINT64;
        public static final byte UINT8;

        public static final boolean isFixInt(byte b) {
        }

        public static final boolean isFixStr(byte b) {
        }

        public static final boolean isFixedArray(byte b) {
        }

        public static final boolean isFixedMap(byte b) {
            return (b & -16) == 0xFFFFFF80;
        }

        public static final boolean isFixedRaw(byte b) {
        }

        public static final boolean isNegFixInt(byte b) {
        }

        public static final boolean isPosFixInt(byte b) {
        }
    }

    public static class PackerConfig implements Cloneable {
        private int bufferFlushThreshold;
        private int bufferSize;
        private int smallStringOptimizationThreshold;
        private boolean str8FormatSupport;

        public PackerConfig() {
        }

        private PackerConfig(PackerConfig messagePack$PackerConfig0) {
            this.smallStringOptimizationThreshold = 0x200;
            this.bufferFlushThreshold = 0x2000;
            this.bufferSize = 0x2000;
            this.str8FormatSupport = true;
            this.smallStringOptimizationThreshold = messagePack$PackerConfig0.smallStringOptimizationThreshold;
            this.bufferFlushThreshold = messagePack$PackerConfig0.bufferFlushThreshold;
            this.bufferSize = messagePack$PackerConfig0.bufferSize;
            this.str8FormatSupport = messagePack$PackerConfig0.str8FormatSupport;
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }

        public PackerConfig clone() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public int getBufferFlushThreshold() {
        }

        public int getBufferSize() {
            return this.bufferSize;
        }

        public int getSmallStringOptimizationThreshold() {
        }

        @Override
        public int hashCode() {
        }

        public boolean isStr8FormatSupport() {
            return this.str8FormatSupport;
        }

        public MessageBufferPacker newBufferPacker() {
            return new MessageBufferPacker(this);
        }

        public MessagePacker newPacker(OutputStream outputStream0) {
            return this.newPacker(new OutputStreamBufferOutput(outputStream0, this.bufferSize));
        }

        public MessagePacker newPacker(WritableByteChannel writableByteChannel0) {
        }

        public MessagePacker newPacker(MessageBufferOutput messageBufferOutput0) {
            return new MessagePacker(messageBufferOutput0, this);
        }

        public PackerConfig withBufferFlushThreshold(int v) {
        }

        public PackerConfig withBufferSize(int v) {
        }

        public PackerConfig withSmallStringOptimizationThreshold(int v) {
        }

        public PackerConfig withStr8FormatSupport(boolean z) {
        }
    }

    public static class UnpackerConfig implements Cloneable {
        private CodingErrorAction actionOnMalformedString;
        private CodingErrorAction actionOnUnmappableString;
        private boolean allowReadingBinaryAsString;
        private boolean allowReadingStringAsBinary;
        private int bufferSize;
        private int stringDecoderBufferSize;
        private int stringSizeLimit;

        public UnpackerConfig() {
        }

        private UnpackerConfig(UnpackerConfig messagePack$UnpackerConfig0) {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }

        public UnpackerConfig clone() {
            return new UnpackerConfig(this);
        }

        @Override
        public boolean equals(Object object0) {
        }

        public CodingErrorAction getActionOnMalformedString() {
        }

        public CodingErrorAction getActionOnUnmappableString() {
            return this.actionOnUnmappableString;
        }

        public boolean getAllowReadingBinaryAsString() {
        }

        public boolean getAllowReadingStringAsBinary() {
            return this.allowReadingStringAsBinary;
        }

        public int getBufferSize() {
            return this.bufferSize;
        }

        public int getStringDecoderBufferSize() {
        }

        public int getStringSizeLimit() {
            return this.stringSizeLimit;
        }

        @Override
        public int hashCode() {
        }

        public MessageUnpacker newUnpacker(InputStream inputStream0) {
        }

        public MessageUnpacker newUnpacker(ReadableByteChannel readableByteChannel0) {
        }

        public MessageUnpacker newUnpacker(MessageBufferInput messageBufferInput0) {
            return new MessageUnpacker(messageBufferInput0, this);
        }

        public MessageUnpacker newUnpacker(byte[] arr_b) {
        }

        public MessageUnpacker newUnpacker(byte[] arr_b, int v, int v1) {
        }

        public UnpackerConfig withActionOnMalformedString(CodingErrorAction codingErrorAction0) {
        }

        public UnpackerConfig withActionOnUnmappableString(CodingErrorAction codingErrorAction0) {
        }

        public UnpackerConfig withAllowReadingBinaryAsString(boolean z) {
        }

        public UnpackerConfig withAllowReadingStringAsBinary(boolean z) {
        }

        public UnpackerConfig withBufferSize(int v) {
        }

        public UnpackerConfig withStringDecoderBufferSize(int v) {
        }

        public UnpackerConfig withStringSizeLimit(int v) {
        }
    }

    public static final PackerConfig DEFAULT_PACKER_CONFIG;
    public static final UnpackerConfig DEFAULT_UNPACKER_CONFIG;
    public static final Charset UTF8;

    static {
    }

    public static MessageBufferPacker newDefaultBufferPacker() {
    }

    public static MessagePacker newDefaultPacker(OutputStream outputStream0) {
    }

    public static MessagePacker newDefaultPacker(WritableByteChannel writableByteChannel0) {
    }

    public static MessagePacker newDefaultPacker(MessageBufferOutput messageBufferOutput0) {
    }

    public static MessageUnpacker newDefaultUnpacker(InputStream inputStream0) {
    }

    public static MessageUnpacker newDefaultUnpacker(ReadableByteChannel readableByteChannel0) {
        return MessagePack.DEFAULT_UNPACKER_CONFIG.newUnpacker(readableByteChannel0);
    }

    public static MessageUnpacker newDefaultUnpacker(MessageBufferInput messageBufferInput0) {
        return MessagePack.DEFAULT_UNPACKER_CONFIG.newUnpacker(messageBufferInput0);
    }

    public static MessageUnpacker newDefaultUnpacker(byte[] arr_b) {
    }

    public static MessageUnpacker newDefaultUnpacker(byte[] arr_b, int v, int v1) {
    }
}

