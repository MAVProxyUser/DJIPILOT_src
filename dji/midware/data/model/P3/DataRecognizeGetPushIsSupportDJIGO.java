package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataRecognizeGetPushIsSupportDJIGO extends DataBase {
    private static DataRecognizeGetPushIsSupportDJIGO instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRecognizeGetPushIsSupportDJIGO getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
        return true;
    }

    public boolean isSupportDJIGO() {
    }
}

