package dji.mop.common;

public interface Pipeline {
    public static final String TAG;

    static {
    }

    PipelineDeviceType getDeviceType();

    int getId();

    TransmissionControlType getType();

    int readData(byte[] arg1, int arg2, int arg3);

    int writeData(byte[] arg1, int arg2, int arg3);
}

