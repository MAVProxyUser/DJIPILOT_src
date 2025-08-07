package dji.midware.data.model.P3;

public class DataCommonDataLockerEnabled extends DataCommonDataLocker {
    private static final int dataLength;
    private byte[] koQ;
    private byte[] koU;

    public DataCommonDataLockerEnabled(DataLockerCmdType dataCommonDataLocker$DataLockerCmdType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getResult() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public DataCommonDataLockerEnabled xS(String s) {
    }

    public DataCommonDataLockerEnabled xT(String s) {
    }
}

