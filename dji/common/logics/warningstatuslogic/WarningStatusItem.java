package dji.common.logics.warningstatuslogic;

public class WarningStatusItem implements Comparable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class WarningLevel extends Enum {
        private static final WarningLevel[] $VALUES;
        public static final enum WarningLevel ERROR;
        public static final enum WarningLevel GOOD;
        public static final enum WarningLevel NONE;
        public static final enum WarningLevel OFFLINE;
        public static final enum WarningLevel WARNING;
        private final int value;

        static {
            WarningLevel.NONE = new WarningLevel("NONE", 0, 0);
            WarningLevel.OFFLINE = new WarningLevel("OFFLINE", 1, 1);
            WarningLevel.GOOD = new WarningLevel("GOOD", 2, 2);
            WarningLevel.WARNING = new WarningLevel("WARNING", 3, 3);
            WarningLevel.ERROR = new WarningLevel("ERROR", 4, 4);
            WarningLevel.$VALUES = new WarningLevel[]{WarningLevel.NONE, WarningLevel.OFFLINE, WarningLevel.GOOD, WarningLevel.WARNING, WarningLevel.ERROR};
        }

        private WarningLevel(String s, int v, int v1) {
        }

        public int getValue() {
        }

        public static WarningLevel valueOf(String s) {
        }

        public static WarningLevel[] values() {
        }
    }

    private String message;
    private int order;
    private boolean urgentMessage;
    private WarningLevel warningLevel;

    protected WarningStatusItem(WarningLevel warningStatusItem$WarningLevel0, boolean z, String s, int v) {
        this.warningLevel = warningStatusItem$WarningLevel0;
        this.urgentMessage = z;
        this.message = s;
        this.order = v;
    }

    public int compareTo(WarningStatusItem warningStatusItem0) {
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((WarningStatusItem)object0));
    }

    @Override
    public boolean equals(Object object0) {
        return ((object0 instanceof WarningStatusItem)) && (this.message.equals(((WarningStatusItem)object0).message)) && this.urgentMessage == ((WarningStatusItem)object0).urgentMessage && (this.warningLevel.equals(((WarningStatusItem)object0).warningLevel)) && this.order == ((WarningStatusItem)object0).order;
    }

    public static WarningStatusItem getDefaultItem() {
    }

    public String getMessage() {
    }

    protected int getOrder() {
    }

    public static WarningStatusItem getTestItem() {
    }

    public WarningLevel getWarningLevel() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isUrgentMessage() {
    }

    @Override
    public String toString() {
    }
}

