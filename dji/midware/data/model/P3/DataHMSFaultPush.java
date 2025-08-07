package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.util.BytesUtil;
import java.util.List;

public class DataHMSFaultPush extends DataBase {
    static class Inner {
        private static DataHMSFaultPush kxs;

        static {
        }

        static DataHMSFaultPush duR() {
        }
    }

    private static final int kxq;
    private static final int kxr;

    public int cZW() {
    }

    public int dataSize() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    private int duK() {
    }

    public int duL() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public int duM() {
    }

    public boolean duN() {
    }

    public List duO() {
    }

    public List duP() {
    }

    public List duQ() {
    }

    public static DataHMSFaultPush getInstance() {
    }

    public int getMsgIndex() {
        return BytesUtil.Illllllll(((Integer)this.get(2, 1, Integer.class)).intValue(), 0, 7);
    }
}

