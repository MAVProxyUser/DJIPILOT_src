package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;

public class DataNotifyDisconnect extends DataBase implements DJIDataAsync2Listener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RebootReason extends Enum {
        public static final enum RebootReason For1860;
        public static final enum RebootReason ForAircraft;
        public static final enum RebootReason OTHER;
        private int data;
        private static final RebootReason[] kyr;

        static {
        }

        private RebootReason(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static RebootReason find(int v) {
        }

        public int value() {
        }

        public static RebootReason valueOf(String s) {
        }

        public static RebootReason[] values() {
            return (RebootReason[])RebootReason.kyr.clone();
        }
    }

    private static DataNotifyDisconnect kyq;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public RebootReason dvB() {
        return RebootReason.find(((Integer)this.get(0, 1, Integer.class)).intValue());
    }

    public static DataNotifyDisconnect getInstance() {
    }

    public int getTimeout() {
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
    }
}

