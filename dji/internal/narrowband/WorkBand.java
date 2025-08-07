package dji.internal.narrowband;

import dji.midware.data.model.P3.DataNarrowBandGetPushStateInfo;

public class WorkBand {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Band extends Enum {
        public static final enum Band G_2_4;
        public static final enum Band G_5_2;
        public static final enum Band G_5_8;
        public static final enum Band M_400;
        public static final enum Band M_800;
        public static final enum Band M_900;
        public static final enum Band RESERVE;
        private static final Band[] jGq;
        private int value;

        static {
            Band.M_400 = new Band("M_400", 0, 0);
            Band.M_800 = new Band("M_800", 1, 1);
            Band.M_900 = new Band("M_900", 2, 2);
            Band.G_2_4 = new Band("G_2_4", 3, 3);
            Band.G_5_2 = new Band("G_5_2", 4, 4);
            Band.G_5_8 = new Band("G_5_8", 5, 5);
            Band.RESERVE = new Band("RESERVE", 6, 7);
            Band.jGq = new Band[]{Band.M_400, Band.M_800, Band.M_900, Band.G_2_4, Band.G_5_2, Band.G_5_8, Band.RESERVE};
        }

        private Band(String s, int v, int v1) {
        }

        public int getValue() {
        }

        public static Band valueOf(String s) {
        }

        public static Band[] values() {
        }
    }

    private final int jGn;
    private boolean[] jGo;
    private boolean[] jGp;

    public WorkBand(DataNarrowBandGetPushStateInfo dataNarrowBandGetPushStateInfo0) {
    }

    public boolean Hn(int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Band workBand$Band0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Band workBand$Band0) {
    }

    public String deF() {
        StringBuilder stringBuilder0 = new StringBuilder("Available: ");
        for(int v = 0; v < 8; ++v) {
            stringBuilder0.append((this.jGo[v] ? "1" : "0"));
        }
        return stringBuilder0.toString();
    }

    public String deG() {
    }

    public boolean isBandAvailable(int v) {
    }

    @Override
    public String toString() {
    }
}

