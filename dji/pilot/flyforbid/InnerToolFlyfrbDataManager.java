package dji.pilot.flyforbid;

import com.dji.mapkit.core.models.DJILatLng;
import dji.midware.util.DJIEventBusUtil;
import dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState;
import dji.pilot.flyforbid.update.state.FlyfrbUpdateHelper.FlyfrbDebugInfo;
import dji.pilot.flyforbid.update.state.FlyfrbUpdateHelper.FlyfrbUpdateDebugUploadStep;
import dji.pilot.flyforbid.update.state.StateMachineDecorator;
import java.text.SimpleDateFormat;

public class InnerToolFlyfrbDataManager {
    public static class FlyfrbMachineStateForInner {
        public StateMachineDecorator lxb;
        public FlyforbidUpdateBaseState lxc;

        public FlyfrbMachineStateForInner() {
        }

        public FlyfrbMachineStateForInner(StateMachineDecorator stateMachineDecorator0, FlyforbidUpdateBaseState flyforbidUpdateBaseState0) {
        }
    }

    public static class FlyfrbUpdatePos {
        public DJILatLng lxd;
        public int mType;

        public FlyfrbUpdatePos() {
        }

        public FlyfrbUpdatePos(int v, DJILatLng dJILatLng0) {
            this.lxd = new DJILatLng(0.0, 0.0);
            this.mType = v;
            this.lxd = dJILatLng0;
        }
    }

    public static class FlyfrbUpdateSateForInner {
        private static SimpleDateFormat df;
        public DJILatLng lxd;
        public String lxe;
        public int lxf;
        public boolean lxg;
        public int mType;

        static {
        }

        public FlyfrbUpdateSateForInner() {
        }

        public FlyfrbUpdateSateForInner(int v, DJILatLng dJILatLng0, int v1, boolean z) {
        }

        public void reset() {
        }
    }

    static class SingleHolder {
        private static InnerToolFlyfrbDataManager lxh;

        static {
        }

        static InnerToolFlyfrbDataManager dLi() {
        }
    }

    private FlyfrbUpdatePos lwS;
    private FlyfrbUpdatePos lwT;
    private FlyfrbUpdateSateForInner lwU;
    private FlyfrbUpdateSateForInner lwV;
    private FlyfrbMachineStateForInner lwW;
    private FlyfrbMachineStateForInner lwX;
    private boolean lwY;
    private boolean lwZ;
    private FlyfrbDebugInfo lxa;

    private InnerToolFlyfrbDataManager() {
        this.lwS = new FlyfrbUpdatePos();
        this.lwT = new FlyfrbUpdatePos();
        this.lwU = new FlyfrbUpdateSateForInner();
        this.lwV = new FlyfrbUpdateSateForInner();
        this.lwW = new FlyfrbMachineStateForInner();
        this.lwX = new FlyfrbMachineStateForInner();
        this.lwY = false;
        this.lwZ = false;
        this.lxa = new FlyfrbDebugInfo();
        DJIEventBusUtil.getDefault().register(this);
    }

    InnerToolFlyfrbDataManager(dji.pilot.flyforbid.InnerToolFlyfrbDataManager.1 innerToolFlyfrbDataManager$10) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbUpdatePos innerToolFlyfrbDataManager$FlyfrbUpdatePos0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbUpdateSateForInner innerToolFlyfrbDataManager$FlyfrbUpdateSateForInner0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbMachineStateForInner innerToolFlyfrbDataManager$FlyfrbMachineStateForInner0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbUpdatePos innerToolFlyfrbDataManager$FlyfrbUpdatePos0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbUpdateSateForInner innerToolFlyfrbDataManager$FlyfrbUpdateSateForInner0) {
    }

    public FlyfrbUpdatePos dKZ() {
        return this.lwS;
    }

    public FlyfrbUpdatePos dLa() {
    }

    public FlyfrbUpdateSateForInner dLb() {
    }

    public FlyfrbUpdateSateForInner dLc() {
        return this.lwV;
    }

    public FlyfrbMachineStateForInner dLd() {
        return this.lwW;
    }

    public FlyfrbMachineStateForInner dLe() {
    }

    public boolean dLf() {
    }

    public boolean dLg() {
    }

    public FlyfrbDebugInfo dLh() {
    }

    public static InnerToolFlyfrbDataManager getInstance() {
        return SingleHolder.dLi();
    }

    public void onEvent3BackgroundThread(FlyfrbDebugInfo flyfrbUpdateHelper$FlyfrbDebugInfo0) {
    }

    public void onEvent3BackgroundThread(FlyfrbUpdateDebugUploadStep flyfrbUpdateHelper$FlyfrbUpdateDebugUploadStep0) {
    }

    public void vt(boolean z) {
    }

    public void vu(boolean z) {
    }

    class dji.pilot.flyforbid.InnerToolFlyfrbDataManager.1 {
    }

}

