package dji.midware.data.model.litchis;

import dji.midware.data.config.litchis.DataConfig.CmdId;
import java.util.List;

public class DataRequestAck extends DataAppRequest {
    protected CmdId kHT;
    private static DataRequestAck kHW;
    protected int num;
    private List ranges;
    protected int seq;

    static {
    }

    public DataRequestAck Qv(int v) {
    }

    public DataRequestAck Qw(int v) {
        this.num = v;
        return this;
    }

    public DataRequestAck Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId dataConfig$CmdId0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataRequestAck fY(List list0) {
        this.ranges = list0;
        return this;
    }

    public static DataRequestAck getInstance() {
        DataRequestAck dataRequestAck0;
        Class class0 = DataRequestAck.class;
        synchronized(class0) {
            if(DataRequestAck.kHW == null) {
                DataRequestAck.kHW = new DataRequestAck();
            }
            dataRequestAck0 = DataRequestAck.kHW;
        }
        return dataRequestAck0;
    }
}

