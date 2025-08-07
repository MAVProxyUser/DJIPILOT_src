package dji.midware.data.manager.P3;

import android.util.SparseBooleanArray;
import dji.log.DJILogHelper;
import dji.midware.data.packages.P3.RecvPack;
import dji.midware.link.DJILinkDaemonService;

public class DJIPackManager extends DJIPackManagerBase {
    private int bHp;
    private boolean isPaused;
    private int kfl;
    private static DJIPackManager kfm;
    public static boolean kfn;
    public static int kfo;
    public static int kfp;
    private final DJILinkDaemonService kfq;
    private SparseBooleanArray kfr;
    private SparseBooleanArray kfs;
    private DJIConnectType kft;
    private static final String kfu;

    static {
    }

    public DJIPackManager(String s) {
    }

    public void IJ(int v) {
        DJILogHelper.getInstance().LOGE("DJIPackManager", "ConnectCheck delayConnectLose " + v);
        if(this.curCameraEvent == DataCameraEvent.ConnectOK) {
            this.remoteDisconnectMsg();
            this.sendDisconnectMsg(((long)v), 2);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIConnectType dJIConnectType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIConnectType dJIConnectType0) {
        DJILogHelper.getInstance().LOGE("DJIPackManager", "DataCameraEvent setConnectTypeDirectLy type" + dJIConnectType0, false, false);
        this.kft = dJIConnectType0;
        if(dJIConnectType0 == DJIConnectType.MC) {
            this.remoteDisconnectMsg();
            this.setCurCameraEvent(DataCameraEvent.ConnectOK);
            return;
        }
        if(dJIConnectType0 == DJIConnectType.IDLE) {
            this.setCurCameraEvent(DataCameraEvent.ConnectLose);
        }
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecvPack recvPack0) {
    }

    public boolean bIC() {
    }

    private void dpi() {
    }

    public void dpj() {
    }

    public void dpk() {
        this.isPaused = false;
        if(this.curCameraEvent == DataCameraEvent.ConnectOK) {
            this.remoteDisconnectMsg();
            this.sendDisconnectMsg(((long)(this.kfl * 2)), 3);
        }
    }

    public boolean dpl() {
    }

    public static DJIPackManager getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DJIPackManagerBase
    protected void handleAirConnection(RecvPack recvPack0) {
    }

    public void qM(boolean z) {
    }
}

