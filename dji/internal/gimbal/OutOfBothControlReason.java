package dji.internal.gimbal;

public class OutOfBothControlReason {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Reason extends Enum {
        public static final enum Reason DISCONNECT;
        public static final enum Reason NORMAL;
        public static final enum Reason NO_PERMISSION;
        private static final Reason[] jxR;

        static {
        }

        private Reason(String s, int v) {
        }

        public static Reason valueOf(String s) {
        }

        public static Reason[] values() {
            return (Reason[])Reason.jxR.clone();
        }
    }

    private Reason jxO;
    private int[] jxP;
    private int[] jxQ;

    public OutOfBothControlReason(Reason outOfBothControlReason$Reason0) {
        this.jxO = outOfBothControlReason$Reason0;
    }

    public void Kkkkkkkkkkkkkkkkkkkk(int[] arr_v) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkk(int[] arr_v) {
    }

    public Reason cZQ() {
    }

    public int[] cZR() {
        return this.jxP;
    }

    public int[] cZS() {
    }
}

