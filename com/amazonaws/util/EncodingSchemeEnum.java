package com.amazonaws.util;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public abstract class EncodingSchemeEnum extends Enum implements EncodingScheme {
    private static final EncodingSchemeEnum[] $VALUES;
    public static final enum EncodingSchemeEnum BASE16;
    public static final enum EncodingSchemeEnum BASE32;
    public static final enum EncodingSchemeEnum BASE64;

    static {
    }

    private EncodingSchemeEnum(String s, int v) {
        super(s, v);
    }

    EncodingSchemeEnum(String s, int v, com.amazonaws.util.EncodingSchemeEnum.1 encodingSchemeEnum$10) {
    }

    @Override  // com.amazonaws.util.EncodingScheme
    public abstract String encodeAsString(byte[] arg1);

    public static EncodingSchemeEnum valueOf(String s) {
    }

    public static EncodingSchemeEnum[] values() {
        return (EncodingSchemeEnum[])EncodingSchemeEnum.$VALUES.clone();
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.amazonaws.util.EncodingSchemeEnum.1 extends EncodingSchemeEnum {
        com.amazonaws.util.EncodingSchemeEnum.1(String s, int v) {
        }

        @Override  // com.amazonaws.util.EncodingScheme
        public byte[] decode(String s) {
        }

        @Override  // com.amazonaws.util.EncodingSchemeEnum
        public String encodeAsString(byte[] arr_b) {
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.amazonaws.util.EncodingSchemeEnum.2 extends EncodingSchemeEnum {
        com.amazonaws.util.EncodingSchemeEnum.2(String s, int v) {
        }

        @Override  // com.amazonaws.util.EncodingScheme
        public byte[] decode(String s) {
            return Base32.decode(s);
        }

        @Override  // com.amazonaws.util.EncodingSchemeEnum
        public String encodeAsString(byte[] arr_b) {
            return Base32.encodeAsString(arr_b);
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.amazonaws.util.EncodingSchemeEnum.3 extends EncodingSchemeEnum {
        com.amazonaws.util.EncodingSchemeEnum.3(String s, int v) {
        }

        @Override  // com.amazonaws.util.EncodingScheme
        public byte[] decode(String s) {
        }

        @Override  // com.amazonaws.util.EncodingSchemeEnum
        public String encodeAsString(byte[] arr_b) {
            return Base64.encodeAsString(arr_b);
        }
    }

}

