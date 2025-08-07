package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;

public class DataGimbalGetPushUserParams extends DJICameraDataBase {
    private static DataGimbalGetPushUserParams instance;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataGimbalGetPushUserParams getInstance() {
        DataGimbalGetPushUserParams dataGimbalGetPushUserParams0;
        Class class0 = DataGimbalGetPushUserParams.class;
        synchronized(class0) {
            if(DataGimbalGetPushUserParams.instance == null) {
                DataGimbalGetPushUserParams.instance = new DataGimbalGetPushUserParams();
                DataGimbalGetPushUserParams.instance.isNeedPushLosed = true;
                DataGimbalGetPushUserParams.instance.isRemoteModel = true;
            }
            dataGimbalGetPushUserParams0 = DataGimbalGetPushUserParams.instance;
        }
        return dataGimbalGetPushUserParams0;
    }

    public int getPitchAccel() {
    }

    public int getPitchDeadband() {
        return (int)(((Integer)this.get(21, 2, Integer.class)));
    }

    public int getPitchSmoothTrack() {
        return (int)(((Integer)this.get(70, 1, Integer.class)));
    }

    public int getPitchSpeed() {
    }

    public int getPresetID() {
    }

    public int getPresetID(int v) {
    }

    public int getRollAccel() {
    }

    public int getRollDeadband() {
        return (int)(((Integer)this.get(51, 2, Integer.class)));
    }

    public int getRollSmoothTrack() {
    }

    public int getRollSpeed() {
    }

    public int getStickPitchSmooth() {
    }

    public int getStickPitchSpeed() {
    }

    public int getStickYawSmooth() {
    }

    public int getStickYawSpeed() {
    }

    public int getYawAccel() {
    }

    public int getYawDeadband() {
        return (int)(((Integer)this.get(17, 2, Integer.class)));
    }

    public int getYawSmoothTrack() {
        return (int)(((Integer)this.get(67, 1, Integer.class)));
    }

    public int getYawSpeed() {
        return (int)(((Integer)this.get(9, 2, Integer.class)));
    }
}

