package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataSmartBatteryGetPushReArrangement extends DataBase {
    public static class ReArrangement {
        public int dstIndex;
        public ReArrangementOption option;
        public int srcIndex;

    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ReArrangementOption extends Enum {
        private static final ReArrangementOption[] $VALUES;
        public static final enum ReArrangementOption Move;
        public static final enum ReArrangementOption None;
        public static final enum ReArrangementOption PlugOut;
        public static final enum ReArrangementOption Switch;

        static {
            ReArrangementOption.None = new ReArrangementOption("None", 0);
            ReArrangementOption.PlugOut = new ReArrangementOption("PlugOut", 1);
            ReArrangementOption.Switch = new ReArrangementOption("Switch", 2);
            ReArrangementOption.Move = new ReArrangementOption("Move", 3);
            ReArrangementOption.$VALUES = new ReArrangementOption[]{ReArrangementOption.None, ReArrangementOption.PlugOut, ReArrangementOption.Switch, ReArrangementOption.Move};
        }

        private ReArrangementOption(String s, int v) {
        }

        public static ReArrangementOption valueOf(String s) {
            return (ReArrangementOption)Enum.valueOf(ReArrangementOption.class, s);
        }

        public static ReArrangementOption[] values() {
        }
    }

    private static DataSmartBatteryGetPushReArrangement mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSmartBatteryGetPushReArrangement getInstance() {
    }

    public ReArrangement[] getReArrangement() {
    }
}

