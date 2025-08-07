package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataSingleGetPushPointPosValid extends DataBase {
    private static DataSingleGetPushPointPosValid instance;

    public boolean canFly() {
        return ((int)(((Integer)this.get(2, 1, Integer.class)))) == 1;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public short getErrorCode() {
    }

    public static DataSingleGetPushPointPosValid getInstance() {
        DataSingleGetPushPointPosValid dataSingleGetPushPointPosValid0;
        Class class0 = DataSingleGetPushPointPosValid.class;
        synchronized(class0) {
            if(DataSingleGetPushPointPosValid.instance == null) {
                DataSingleGetPushPointPosValid.instance = new DataSingleGetPushPointPosValid();
            }
            dataSingleGetPushPointPosValid0 = DataSingleGetPushPointPosValid.instance;
        }
        return dataSingleGetPushPointPosValid0;
    }

    public int getSessionId() {
    }

    public boolean hasObstacle() {
    }

    public boolean isFovLimetReached() {
    }

    public boolean isInRestrictedArea() {
    }

    public boolean isNotFlying() {
    }

    public boolean isPointedAreaInvalid() {
    }

    public boolean isRouteCollectionLoadFailed() {
    }

    public boolean isTooHigh() {
    }

    public boolean isTooLow() {
    }
}

