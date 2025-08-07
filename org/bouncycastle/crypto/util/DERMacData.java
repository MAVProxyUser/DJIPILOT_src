package org.bouncycastle.crypto.util;

import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;

public final class DERMacData {
    public static final class Builder {
        private ASN1OctetString ephemDataU;
        private ASN1OctetString ephemDataV;
        private ASN1OctetString idU;
        private ASN1OctetString idV;
        private byte[] text;
        private final Type type;

        public Builder(Type dERMacData$Type0, byte[] arr_b, byte[] arr_b1, byte[] arr_b2, byte[] arr_b3) {
        }

        public DERMacData build() {
        }

        private byte[] concatenate(byte[] arr_b, byte[] arr_b1, byte[] arr_b2, byte[] arr_b3, byte[] arr_b4, byte[] arr_b5) {
            return Arrays.concatenate(Arrays.concatenate(arr_b, arr_b1, arr_b2), Arrays.concatenate(arr_b3, arr_b4, arr_b5));
        }

        public Builder withText(byte[] arr_b) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        private static final Type[] $VALUES;
        public static final enum Type BILATERALU;
        public static final enum Type BILATERALV;
        public static final enum Type UNILATERALU;
        public static final enum Type UNILATERALV;
        private final String enc;

        static {
            Type.UNILATERALU = new Type("UNILATERALU", 0, "KC_1_U");
            Type.UNILATERALV = new Type("UNILATERALV", 1, "KC_1_V");
            Type.BILATERALU = new Type("BILATERALU", 2, "KC_2_U");
            Type.BILATERALV = new Type("BILATERALV", 3, "KC_2_V");
            Type.$VALUES = new Type[]{Type.UNILATERALU, Type.UNILATERALV, Type.BILATERALU, Type.BILATERALV};
        }

        private Type(String s, int v, String s1) {
        }

        public byte[] getHeader() {
            return Strings.toByteArray(this.enc);
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    private final byte[] macData;

    private DERMacData(byte[] arr_b) {
    }

    DERMacData(byte[] arr_b, org.bouncycastle.crypto.util.DERMacData.1 dERMacData$10) {
        this(arr_b);
    }

    public byte[] getMacData() {
    }

    class org.bouncycastle.crypto.util.DERMacData.1 {
        static final int[] $SwitchMap$org$bouncycastle$crypto$util$DERMacData$Type;

        static {
        }
    }

}

