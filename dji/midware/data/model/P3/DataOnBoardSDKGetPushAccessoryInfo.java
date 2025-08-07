package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import java.util.concurrent.atomic.AtomicBoolean;

public class DataOnBoardSDKGetPushAccessoryInfo extends DataBase {
    static class SingletonHolder {
        private static final DataOnBoardSDKGetPushAccessoryInfo instance;

        static {
        }

        static DataOnBoardSDKGetPushAccessoryInfo access$000() {
        }
    }

    private static final int BEACON;
    private static final int RTKDongle;
    private static final int SEARCHLIGHT;
    private static final int SPEAKER;
    private AtomicBoolean isBeaconConnected;
    private AtomicBoolean isRTKDongleConnected;
    private AtomicBoolean isSearchlightConnected;
    private AtomicBoolean isSpeakerConnected;

    private void clearCacheData() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOnBoardSDKGetPushAccessoryInfo getInstance() {
    }

    public boolean isAccessoryConnected() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public boolean isNavigationLEDConnected() {
    }

    public boolean isRTKDongleConnected() {
    }

    public boolean isSearchlightConnected() {
        return this.isSearchlightConnected.get();
    }

    public boolean isSpeakerConnected() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }
}

