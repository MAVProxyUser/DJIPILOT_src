package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdCamera.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataBaseCameraSetting extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MFDemarcateAction extends Enum {
        public static final enum MFDemarcateAction Start;
        public static final enum MFDemarcateAction Stop;
        public static final enum MFDemarcateAction Unknown;
        private int _value;
        private static volatile MFDemarcateAction[] kiJ;
        private static final MFDemarcateAction[] kiK;

        static {
            MFDemarcateAction.Stop = new MFDemarcateAction("Stop", 0, 0);
            MFDemarcateAction.Start = new MFDemarcateAction("Start", 1, 1);
            MFDemarcateAction.Unknown = new MFDemarcateAction("Unknown", 2, 8);
            MFDemarcateAction.kiK = new MFDemarcateAction[]{MFDemarcateAction.Stop, MFDemarcateAction.Start, MFDemarcateAction.Unknown};
            MFDemarcateAction.kiJ = null;
        }

        private MFDemarcateAction(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static MFDemarcateAction find(int v) {
        }

        public int value() {
        }

        public static MFDemarcateAction valueOf(String s) {
            return (MFDemarcateAction)Enum.valueOf(MFDemarcateAction.class, s);
        }

        public static MFDemarcateAction[] values() {
        }
    }

    protected String cmdId;
    protected CmdIdType cmdIdType;
    protected CmdSet cmdSet;
    protected int mRepeatTime;
    protected int mTimeOut;
    protected int value;

    public DataBaseCameraSetting Ja(int v) {
    }

    public DataBaseCameraSetting Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdIdType cmdIdCamera$CmdIdType0) {
        this.cmdIdType = cmdIdCamera$CmdIdType0;
        return this;
    }

    public void cv(int v, int v1) {
        if(v > 0) {
            this.mTimeOut = v;
        }
        if(v1 > 0 && v1 <= 3) {
            this.mRepeatTime = v1;
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)this.value;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataBaseCameraSetting xK(String s) {
    }
}

