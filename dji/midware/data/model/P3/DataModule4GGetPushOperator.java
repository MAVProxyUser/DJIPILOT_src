package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataModule4GGetPushOperator extends DataBase {
    static class Holder {
        private static DataModule4GGetPushOperator INSTANCE;

        static {
        }

        static DataModule4GGetPushOperator access$000() {
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String getApn() {
    }

    public DataModule4GCardType getCardType() {
    }

    public int getDJIRTT() {
    }

    public static DataModule4GGetPushOperator getInstance() {
    }

    public int getMCC() {
        return (int)(((Integer)this.get(2, 2, Integer.class)));
    }

    public int getMNC() {
    }

    public long getRxBytes() {
        return (long)(((Long)this.get(9, 4, Long.class)));
    }

    public boolean getSim() {
        return ((int)(((Integer)this.get(6, 1, Integer.class)))) == 1;
    }

    public long getTxBytes() {
    }

    public int getVersion() {
    }
}

