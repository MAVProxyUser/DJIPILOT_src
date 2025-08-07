package dji.midware.data.model.P3;

import dji.midware.data.model.common.DataAbstractGetPushActiveStatus.DJIActiveVersion;
import dji.midware.data.model.common.DataAbstractGetPushActiveStatus;
import dji.midware.interfaces.DJIDataCallBack;

public class DataGimbalActiveStatus extends DataAbstractGetPushActiveStatus {
    private static DataGimbalActiveStatus kwm;

    static {
    }

    public static DataGimbalActiveStatus getInstance() {
        DataGimbalActiveStatus dataGimbalActiveStatus0;
        Class class0 = DataGimbalActiveStatus.class;
        synchronized(class0) {
            if(DataGimbalActiveStatus.kwm == null) {
                DataGimbalActiveStatus.kwm = new DataGimbalActiveStatus();
                DataGimbalActiveStatus.kwm.setVersion(DJIActiveVersion.Ver1_1);
            }
            dataGimbalActiveStatus0 = DataGimbalActiveStatus.kwm;
        }
        return dataGimbalActiveStatus0;
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

