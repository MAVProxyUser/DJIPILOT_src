package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOsdGetPushSdrLinkMode extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LinkMode extends Enum {
        private static final LinkMode[] $VALUES;
        public static final enum LinkMode CHANGING;
        public static final enum LinkMode NORMAL;
        public static final enum LinkMode OTHER;
        public static final enum LinkMode REVERSE;
        private final int mValue;

        static {
        }

        private LinkMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static LinkMode find(int v) {
        }

        public int value() {
        }

        public static LinkMode valueOf(String s) {
        }

        public static LinkMode[] values() {
        }
    }

    private static DataOsdGetPushSdrLinkMode instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOsdGetPushSdrLinkMode getInstance() {
    }

    public LinkMode getLinkMode() {
    }
}

