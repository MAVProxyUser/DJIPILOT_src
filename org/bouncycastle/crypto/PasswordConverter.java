package org.bouncycastle.crypto;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public abstract class PasswordConverter extends Enum implements CharToByteConverter {
    private static final PasswordConverter[] $VALUES;
    public static final enum PasswordConverter ASCII;
    public static final enum PasswordConverter PKCS12;
    public static final enum PasswordConverter UTF8;

    static {
        PasswordConverter.ASCII = new PasswordConverter("ASCII", 0) {
            @Override  // org.bouncycastle.crypto.CharToByteConverter
            public byte[] convert(char[] arr_c) {
            }

            @Override  // org.bouncycastle.crypto.CharToByteConverter
            public String getType() {
            }
        };
        PasswordConverter.UTF8 = new PasswordConverter("UTF8", 1) {
            {
                super(s, v, null);
            }

            @Override  // org.bouncycastle.crypto.CharToByteConverter
            public byte[] convert(char[] arr_c) {
            }

            @Override  // org.bouncycastle.crypto.CharToByteConverter
            public String getType() {
            }
        };
        PasswordConverter.PKCS12 = new PasswordConverter("PKCS12", 2) {
            @Override  // org.bouncycastle.crypto.CharToByteConverter
            public byte[] convert(char[] arr_c) {
                return PBEParametersGenerator.PKCS12PasswordToBytes(arr_c);
            }

            @Override  // org.bouncycastle.crypto.CharToByteConverter
            public String getType() {
            }
        };
        PasswordConverter.$VALUES = new PasswordConverter[]{PasswordConverter.ASCII, PasswordConverter.UTF8, PasswordConverter.PKCS12};
    }

    private PasswordConverter(String s, int v) {
    }

    PasswordConverter(String s, int v, org.bouncycastle.crypto.PasswordConverter.1 passwordConverter$10) {
    }

    public static PasswordConverter valueOf(String s) {
        return (PasswordConverter)Enum.valueOf(PasswordConverter.class, s);
    }

    public static PasswordConverter[] values() {
        return (PasswordConverter[])PasswordConverter.$VALUES.clone();
    }
}

