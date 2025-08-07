package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyeGetPushSensorException extends DataBase {
    private static DataEyeGetPushSensorException instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getCntIndex() {
    }

    public static DataEyeGetPushSensorException getInstance() {
        DataEyeGetPushSensorException dataEyeGetPushSensorException0;
        Class class0 = DataEyeGetPushSensorException.class;
        synchronized(class0) {
            if(DataEyeGetPushSensorException.instance == null) {
                DataEyeGetPushSensorException.instance = new DataEyeGetPushSensorException();
            }
            dataEyeGetPushSensorException0 = DataEyeGetPushSensorException.instance;
        }
        return dataEyeGetPushSensorException0;
    }

    public boolean isBackImageDiff() {
    }

    public boolean isBackImageException() {
    }

    public boolean isBackImageExposureTooLong() {
    }

    public boolean isBackOverExposure() {
    }

    public boolean isBackUnderExposure() {
    }

    public boolean isBottomImageDiff() {
        return (((int)(((Integer)this.get(1, 2, Integer.class)))) & 16) != 0;
    }

    public boolean isBottomImageException() {
    }

    public boolean isBottomImageExposureTooLong() {
    }

    public boolean isBottomOverExposure() {
    }

    public boolean isBottomUnderExposure() {
    }

    public boolean isFrontImageDiff() {
    }

    public boolean isFrontImageException() {
        return (((int)(((Integer)this.get(3, 2, Integer.class)))) & 0x80) != 0;
    }

    public boolean isFrontImageExposureTooLong() {
    }

    public boolean isFrontOverExposure() {
        return (((int)(((Integer)this.get(3, 2, Integer.class)))) & 0x40) != 0;
    }

    public boolean isFrontUnderExposure() {
        return (((int)(((Integer)this.get(3, 2, Integer.class)))) & 0x20) != 0;
    }

    public boolean isLeft3DTOFAbnormal() {
    }

    public boolean isLeftImageDiff() {
    }

    public boolean isLeftImageException() {
        return (((int)(((Integer)this.get(9, 2, Integer.class)))) & 0x80) != 0;
    }

    public boolean isLeftImageExposureTooLong() {
    }

    public boolean isLeftOverExposure() {
    }

    public boolean isLeftUnderExposure() {
    }

    public boolean isRight3DTOFAbnormal() {
    }

    public boolean isRightImageDiff() {
    }

    public boolean isRightImageException() {
        return (((int)(((Integer)this.get(7, 2, Integer.class)))) & 0x80) != 0;
    }

    public boolean isRightImageExposureTooLong() {
    }

    public boolean isRightOverExposure() {
    }

    public boolean isRightUnderExposure() {
    }
}

