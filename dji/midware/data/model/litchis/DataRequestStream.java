package dji.midware.data.model.litchis;

import dji.midware.data.config.litchis.DataConfig.SubType;

public class DataRequestStream extends DataAppRequest {
    private int index;
    private SubType jQe;
    private static DataRequestStream kIc;
    private long kId;
    private long kIe;
    private byte kIf;
    private byte kIg;

    static {
    }

    public DataRequestStream QF(int v) {
        this.index = v;
        return this;
    }

    public DataRequestStream ab(long v) {
    }

    public DataRequestStream ac(long v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRequestStream getInstance() {
    }
}

