package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataSingleCtrlTrackSelect extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TrackCtrlState extends Enum {
        public static final enum TrackCtrlState CANCEL;
        public static final enum TrackCtrlState CONFIRM;
        public static final enum TrackCtrlState OTHER;
        public static final enum TrackCtrlState PAUSE;
        private int data;
        private static final TrackCtrlState[] kEV;

        static {
        }

        private TrackCtrlState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TrackCtrlState find(int v) {
            TrackCtrlState dataSingleCtrlTrackSelect$TrackCtrlState0 = TrackCtrlState.CONFIRM;
            for(int v1 = 0; v1 < TrackCtrlState.values().length; ++v1) {
                if(TrackCtrlState.values()[v1]._equals(v)) {
                    return TrackCtrlState.values()[v1];
                }
            }
            return dataSingleCtrlTrackSelect$TrackCtrlState0;
        }

        public int value() {
        }

        public static TrackCtrlState valueOf(String s) {
        }

        public static TrackCtrlState[] values() {
        }
    }

    private short kER;
    private TrackCtrlState kEU;

    public DataSingleCtrlTrackSelect Kkkkkkkkkkkkkkkkkkkkkkkkkk(short v) {
    }

    public DataSingleCtrlTrackSelect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackCtrlState dataSingleCtrlTrackSelect$TrackCtrlState0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[4];
        this._sendData[0] = (byte)this.kEU.value();
        System.arraycopy(BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kER), 0, this._sendData, 1, 2);
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

