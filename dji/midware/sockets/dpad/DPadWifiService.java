package dji.midware.sockets.dpad;

import dji.midware.data.manager.Dpad.DpadProductManager;
import dji.midware.data.manager.P3.DJIServiceInterface;
import dji.midware.data.packages.P3.SendPack;

public class DPadWifiService implements DJIServiceInterface {
    private int lhz;
    private static final boolean lic;
    private static DPadWifiService lid;
    private DPadStreamService lie;
    private DpadStreamNewService lif;
    private DPadStreamDataService lig;
    private DPadCmdService lih;
    private DPadSdrLogService lii;

    static {
    }

    private DPadWifiService() {
        this.lie = null;
        this.lif = null;
        this.lih = null;
        this.lii = null;
        this.lhz = 0;
        this.lih = DPadCmdService.getInstance();
        if(DpadProductManager.getInstance().isPM430()) {
            this.dGG();
            return;
        }
        this.dGF();
    }

    public static void Destroy() {
        DPadWifiService dPadWifiService0 = DPadWifiService.lid;
        if(dPadWifiService0 != null) {
            dPadWifiService0.destroy();
        }
    }

    private void dGF() {
        this.lif = DpadStreamNewService.getInstance();
    }

    private void dGG() {
        this.lii = new DPadSdrLogService();
        this.lig = new DPadStreamDataService();
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void destroy() {
        DPadStreamService dPadStreamService0 = this.lie;
        if(dPadStreamService0 != null) {
            dPadStreamService0.destroy();
            this.lie = null;
        }
        DpadStreamNewService dpadStreamNewService0 = this.lif;
        if(dpadStreamNewService0 != null) {
            dpadStreamNewService0.destroy();
            this.lif = null;
        }
        DPadCmdService dPadCmdService0 = this.lih;
        if(dPadCmdService0 != null) {
            dPadCmdService0.destroy();
            this.lih = null;
        }
        DPadSdrLogService dPadSdrLogService0 = this.lii;
        if(dPadSdrLogService0 != null) {
            dPadSdrLogService0.destroy();
            this.lii = null;
        }
        DPadStreamDataService dPadStreamDataService0 = this.lig;
        if(dPadStreamDataService0 != null) {
            dPadStreamDataService0.destroy();
            this.lig = null;
        }
        this.onDisconnect();
        DPadWifiService.lid = null;
    }

    public static DPadWifiService getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isConnected() {
    }

    public static boolean isDestroyed() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isOK() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isRemoteOK() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void onConnect() {
        __monitor_enter(this);
        __monitor_exit(this);
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void onDisconnect() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseParseThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseRecvThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseService(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void resumeParseThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void resumeRecvThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void sendmessage(SendPack sendPack0) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void setDataMode(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void startStream() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void stopStream() {
    }
}

