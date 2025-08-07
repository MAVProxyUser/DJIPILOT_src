package dji.midware.data.config.P3;

public class DataConfig {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CMDTYPE extends Enum {
        public static final enum CMDTYPE ACK;
        public static final enum CMDTYPE REQUEST;
        private int data;
        private static final CMDTYPE[] kec;

        static {
        }

        private CMDTYPE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public int value() {
            return this.data;
        }

        public static CMDTYPE valueOf(String s) {
        }

        public static CMDTYPE[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class EncryptType extends Enum {
        public static final enum EncryptType DIC;
        public static final enum EncryptType NO;
        public static final enum EncryptType OTHER;
        public static final enum EncryptType SIMPLE;
        private int data;
        private static final EncryptType[] ked;

        static {
        }

        private EncryptType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public int value() {
        }

        public static EncryptType valueOf(String s) {
            return (EncryptType)Enum.valueOf(EncryptType.class, s);
        }

        public static EncryptType[] values() {
            return (EncryptType[])EncryptType.ked.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NEEDACK extends Enum {
        public static final enum NEEDACK NO;
        public static final enum NEEDACK YES;
        public static final enum NEEDACK YES_BY_PUSH;
        private int data;
        private static final NEEDACK[] kee;

        static {
        }

        private NEEDACK(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public int value() {
        }

        public static NEEDACK valueOf(String s) {
        }

        public static NEEDACK[] values() {
        }
    }

    public static final boolean kdZ;
    public static final int kea;
    public static final int keb;

}

