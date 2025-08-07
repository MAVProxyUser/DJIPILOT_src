package dji.midware.liveview;

public class ChannelOptions {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Priority extends Enum {
        public static final enum Priority HIGH;
        public static final enum Priority HIGHEST;
        public static final enum Priority LOW;
        public static final enum Priority LOWEST;
        public static final enum Priority NORMAL;
        public static final enum Priority UNKNOWN;
        private static final Priority[] kLl;
        private int mValue;

        static {
        }

        private Priority(String s, int v, int v1) {
            super(s, v);
            this.mValue = v1;
        }

        public static Priority find(int v) {
        }

        public int value() {
        }

        public static Priority valueOf(String s) {
        }

        public static Priority[] values() {
        }
    }

    private static final int DATA_LEN;
    private Priority kLj;
    private int kLk;
    private int kzE;

    public ChannelOptions(int v) {
    }

    public void QO(int v) {
    }

    public void QP(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority channelOptions$Priority0) {
    }

    public byte[] dta() {
        return new byte[]{((byte)this.kzE), ((byte)this.kLk), ((byte)this.kLj.value())};
    }

    public int dxX() {
    }

    public int dyZ() {
    }

    public Priority dza() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getBandwidth() {
    }

    public int getDataLen() {
    }

    @Override
    public int hashCode() {
    }
}

