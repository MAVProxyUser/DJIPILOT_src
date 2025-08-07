package dji.sdk.djinetworkrtkhelper;

import com.qx.wz.dj.rtcm.Options;
import com.qx.wz.dj.rtcm.QxCoordSysRsp;
import com.qx.wz.dj.rtcm.QxRtcmListener;
import com.qx.wz.dj.rtcm.QxRtcmManger;
import com.qx.wz.dj.rtcm.RtcmSnippet;
import java.util.List;

public class DJINetworkRTK {
    private static final String VERSION;
    private DJINetworkRTKListener jKR;
    private static DJINetworkRTK lDZ;
    private List lEa;
    private static final int lEb;
    private static final int lEc;
    private QxCoordSysRsp lEd;
    QxRtcmListener lEe;

    private void SD(int v) {
    }

    private Options Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRTKOptions dJIRTKOptions0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRTKOptions dJIRTKOptions0) {
        Options options0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIRTKOptions0);
        QxRtcmManger.getIntance().resetDsk(options0);
        QxRtcmManger.getIntance().requestUpdates(null);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRTKOptions dJIRTKOptions0) {
    }

    static QxCoordSysRsp Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJINetworkRTK dJINetworkRTK0) {
        return dJINetworkRTK0.lEd;
    }

    static QxCoordSysRsp Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJINetworkRTK dJINetworkRTK0, QxCoordSysRsp qxCoordSysRsp0) {
    }

    static DJINetworkRTKListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJINetworkRTK dJINetworkRTK0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJINetworkRTK dJINetworkRTK0, List list0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRTKCoordinateSystem dJIRTKCoordinateSystem0) {
    }

    public DJIRTKCoordinateSystem dNu() {
    }

    public static DJINetworkRTK getInstance() {
    }

    public void sendGga(String s) {
    }

    public void stop() {
    }

    class dji.sdk.djinetworkrtkhelper.DJINetworkRTK.1 implements QxRtcmListener {
        final DJINetworkRTK lEf;

        dji.sdk.djinetworkrtkhelper.DJINetworkRTK.1(DJINetworkRTK dJINetworkRTK0) {
        }

        @Override  // com.qx.wz.dj.rtcm.QxRtcmListener
        public void onRtcmChanged(RtcmSnippet rtcmSnippet0) {
        }

        @Override  // com.qx.wz.dj.rtcm.QxRtcmListener
        public void onStatusChanged(int v, String s) {
        }
    }

}

