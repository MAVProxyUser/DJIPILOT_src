package dji.midware.data.model.P3;

public class DataCommonDataLockerResetting extends DataCommonDataLockerCommonRequest {
    public DataCommonDataLockerResetting(DataLockerCmdType dataCommonDataLocker$DataLockerCmdType0) {
    }

    public int getResult() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }
}

