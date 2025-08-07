package org.msgpack.core;

import org.msgpack.value.ValueType;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MessageFormat extends Enum {
    private static final MessageFormat[] $VALUES;
    public static final enum MessageFormat ARRAY16;
    public static final enum MessageFormat ARRAY32;
    public static final enum MessageFormat BIN16;
    public static final enum MessageFormat BIN32;
    public static final enum MessageFormat BIN8;
    public static final enum MessageFormat BOOLEAN;
    public static final enum MessageFormat EXT16;
    public static final enum MessageFormat EXT32;
    public static final enum MessageFormat EXT8;
    public static final enum MessageFormat FIXARRAY;
    public static final enum MessageFormat FIXEXT1;
    public static final enum MessageFormat FIXEXT16;
    public static final enum MessageFormat FIXEXT2;
    public static final enum MessageFormat FIXEXT4;
    public static final enum MessageFormat FIXEXT8;
    public static final enum MessageFormat FIXMAP;
    public static final enum MessageFormat FIXSTR;
    public static final enum MessageFormat FLOAT32;
    public static final enum MessageFormat FLOAT64;
    public static final enum MessageFormat INT16;
    public static final enum MessageFormat INT32;
    public static final enum MessageFormat INT64;
    public static final enum MessageFormat INT8;
    public static final enum MessageFormat MAP16;
    public static final enum MessageFormat MAP32;
    public static final enum MessageFormat NEGFIXINT;
    public static final enum MessageFormat NEVER_USED;
    public static final enum MessageFormat NIL;
    public static final enum MessageFormat POSFIXINT;
    public static final enum MessageFormat STR16;
    public static final enum MessageFormat STR32;
    public static final enum MessageFormat STR8;
    public static final enum MessageFormat UINT16;
    public static final enum MessageFormat UINT32;
    public static final enum MessageFormat UINT64;
    public static final enum MessageFormat UINT8;
    private static final MessageFormat[] formatTable;
    private final ValueType valueType;

    static {
    }

    private MessageFormat(String s, int v, ValueType valueType0) {
    }

    public ValueType getValueType() throws MessageFormatException {
    }

    static MessageFormat toMessageFormat(byte b) {
    }

    public static MessageFormat valueOf(byte b) {
    }

    public static MessageFormat valueOf(String s) {
    }

    public static MessageFormat[] values() {
    }
}

