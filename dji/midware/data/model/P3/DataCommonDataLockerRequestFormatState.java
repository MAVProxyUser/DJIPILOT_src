package dji.midware.data.model.P3;

public class DataCommonDataLockerRequestFormatState extends DataCommonDataLockerCommonRequest {
    public int dse() {
    }

    public int getErrorCode() {
        return (int)(((Integer)this.get(1, 2, Integer.class)));
    }
}

