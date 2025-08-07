package dji.midware.data.forbid;

public class NfzAccountEvent {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UnlimitAreasChanged extends Enum {
        private static final UnlimitAreasChanged[] $VALUES;
        public static final enum UnlimitAreasChanged TRUE;

        static {
            UnlimitAreasChanged.TRUE = new UnlimitAreasChanged("TRUE", 0);
            UnlimitAreasChanged.$VALUES = new UnlimitAreasChanged[]{UnlimitAreasChanged.TRUE};
        }

        private UnlimitAreasChanged(String s, int v) {
        }

        public static UnlimitAreasChanged valueOf(String s) {
        }

        public static UnlimitAreasChanged[] values() {
            return (UnlimitAreasChanged[])UnlimitAreasChanged.$VALUES.clone();
        }
    }

    private String mAccount;
    private UnlimitAreasChanged mAreasChanged;
    private String mFlycsn;

    public String getAccount() {
    }

    public UnlimitAreasChanged getAreasChanged() {
    }

    public String getFlycsn() {
    }

    public void setAccount(String s) {
    }

    public void setFlycsn(String s) {
    }
}

