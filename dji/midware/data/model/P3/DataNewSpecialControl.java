package dji.midware.data.model.P3;

import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataNewSpecialControl extends DataSpecialControl implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SubCmd extends Enum {
        public static final enum SubCmd CAMERA;
        public static final enum SubCmd COMMON;
        public static final enum SubCmd FLYC;
        public static final enum SubCmd GIMBAL;
        public static final enum SubCmd OTHER;
        private final int data;
        private static final SubCmd[] kyo;

        static {
            SubCmd.COMMON = new SubCmd("COMMON", 0, 0);
            SubCmd.FLYC = new SubCmd("FLYC", 1, 1);
            SubCmd.GIMBAL = new SubCmd("GIMBAL", 2, 2);
            SubCmd.CAMERA = new SubCmd("CAMERA", 3, 3);
            SubCmd.OTHER = new SubCmd("OTHER", 4, 100);
            SubCmd.kyo = new SubCmd[]{SubCmd.COMMON, SubCmd.FLYC, SubCmd.GIMBAL, SubCmd.CAMERA, SubCmd.OTHER};
        }

        private SubCmd(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static SubCmd find(int v) {
        }

        public int value() {
        }

        public static SubCmd valueOf(String s) {
        }

        public static SubCmd[] values() {
            return (SubCmd[])SubCmd.kyo.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class WorkView extends Enum {
        public static final enum WorkView Library;
        public static final enum WorkView LiveView;
        public static final enum WorkView OTHER;
        public static final enum WorkView PlayBack;
        public static final enum WorkView Rc;
        private final int data;
        private static final WorkView[] kyp;

        static {
        }

        private WorkView(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static WorkView find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static WorkView valueOf(String s) {
        }

        public static WorkView[] values() {
        }
    }

    private static DataNewSpecialControl kyd;
    protected SubCmd kye;
    protected boolean kyf;
    protected FlyGoHomeStaus kyg;
    protected FlyCtrlCmd kyh;
    protected FlycMode kyi;
    protected byte kyj;
    protected byte kyk;
    protected final byte[] kyl;
    protected final byte[] kym;
    protected WorkView kyn;
    protected int mDataLength;
    protected static volatile int mSequence;
    protected int mVersion;

    static {
    }

    public DataNewSpecialControl Wwwwwww(short v) {
    }

    public DataNewSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, boolean z) {
    }

    public DataNewSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TYPE dataCameraSetPhoto$TYPE0) {
    }

    public DataNewSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMode dataFlycSetJoyStickParams$FlycMode0) {
    }

    public DataNewSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE dataCameraGetMode$MODE0) {
    }

    public DataNewSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.midware.data.model.P3.DataGimbalControl.MODE dataGimbalControl$MODE0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, byte b) {
    }

    public DataNewSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TYPE dataCameraSetPhoto$TYPE0, int v, int v1) {
    }

    public DataNewSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.midware.data.model.P3.DataGimbalControl.MODE dataGimbalControl$MODE0, boolean z) {
    }

    public DataNewSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WorkView dataNewSpecialControl$WorkView0) {
    }

    public DataNewSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyGoHomeStaus dataSpecialControl$FlyGoHomeStaus0) {
        this._reset();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WorkView.LiveView);
        this.kyg = dataSpecialControl$FlyGoHomeStaus0;
        return this;
    }

    public DataNewSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBrowseType dataSpecialControl$PlayBrowseType0, byte b, byte b1) {
    }

    public DataNewSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayCtrType dataSpecialControl$PlayCtrType0, byte b) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    protected void _reset() {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public void doPack() {
    }

    public DataNewSpecialControl dvA() {
    }

    protected DataNewSpecialControl dvx() {
    }

    public DataNewSpecialControl dvy() {
    }

    public DataNewSpecialControl dvz() {
    }

    public static DataNewSpecialControl getInstance() {
    }

    private int getSequence() {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl init() {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    protected DataSpecialControl reset() {
        return this.dvx();
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl resetGimbal() {
        return this.dvz();
    }

    public DataNewSpecialControl sJ(boolean z) {
    }

    public DataNewSpecialControl sK(boolean z) {
    }

    public DataNewSpecialControl sL(boolean z) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl selfieGimbal() {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setFlyGoHomeStatus(FlyGoHomeStaus dataSpecialControl$FlyGoHomeStaus0) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setFlycMode(FlycMode dataFlycSetJoyStickParams$FlycMode0) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setGimbalMode(dji.midware.data.model.P3.DataGimbalControl.MODE dataGimbalControl$MODE0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataGimbalControl$MODE0);
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setGimbalMode(dji.midware.data.model.P3.DataGimbalControl.MODE dataGimbalControl$MODE0, boolean z) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setPhotoType(TYPE dataCameraSetPhoto$TYPE0) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setPhotoType(TYPE dataCameraSetPhoto$TYPE0, int v, int v1) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraSetPhoto$TYPE0, v, v1);
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setPlayBackBrowserScaleType(short v) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setPlayBackBrowserType(PlayBrowseType dataSpecialControl$PlayBrowseType0, byte b, byte b1) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setPlayBackPlayCtr(PlayCtrType dataSpecialControl$PlayCtrType0, byte b) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataSpecialControl$PlayCtrType0, b);
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setPlayBackType(boolean z) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setRecordType(boolean z) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setRecordType(boolean z, int v, int v1) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public void start(long v) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl, dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public void stop() {
    }
}

