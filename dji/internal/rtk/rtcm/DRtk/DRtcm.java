package dji.internal.rtk.rtcm.DRtk;

import android.content.Context;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.flightcontroller.rtk.CoordinateSystem;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.rtk.GNSS.Datetime;
import dji.internal.rtk.model.RtcmUserInfo;
import dji.internal.rtk.nmea.NmeaGga;
import dji.internal.rtk.rtcm.DRtk.socket.RtcmRemoteService;
import dji.internal.rtk.rtcm.GGALocation;
import dji.internal.rtk.rtcm.iRtcm.IRtcmControl.DRtcmListener;
import dji.internal.rtk.rtcm.iRtcm.IRtcmControl;
import dji.log.DJILog;
import java.util.Map;

public class DRtcm implements IRtcmControl {
    private String TAG;
    private RtcmRemoteService jKb;
    private RtcmUserInfo jKc;

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DRtcmListener iRtcmControl$DRtcmListener0) throws Exception {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GGALocation gGALocation0) {
        String s = "";
        LocationCoordinate3D locationCoordinate3D0 = gGALocation0.dfM();
        try {
            NmeaGga nmeaGga0 = new NmeaGga();
            Datetime datetime0 = new Datetime();
            nmeaGga0.jJP.set(datetime0);
            nmeaGga0.jJQ.set(Double.valueOf(locationCoordinate3D0.getLatitude()));
            nmeaGga0.jJR.set(Double.valueOf(locationCoordinate3D0.getLongitude()));
            nmeaGga0.jJV.set(Double.valueOf(locationCoordinate3D0.getAltitude()));
            nmeaGga0.jJS.set(Integer.valueOf(gGALocation0.getQuality()));
            nmeaGga0.jJT.set(Integer.valueOf(gGALocation0.dfN()));
            nmeaGga0.jJZ.set(Double.valueOf(1.0));
            nmeaGga0.jJU.set(Double.valueOf(0.8));
            Datetime datetime1 = new Datetime();
            nmeaGga0.jJP.set(datetime1);
            s = nmeaGga0.dfG() + "\r\n";
            DJILog.d(this.TAG, "sendGGA:" + nmeaGga0.dfG(), new Object[0]);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
        return s;
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSystem coordinateSystem0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtcmUserInfo rtcmUserInfo0) {
        this.jKc = rtcmUserInfo0;
        RtcmRemoteService rtcmRemoteService0 = this.jKb;
        if(rtcmRemoteService0 != null) {
            rtcmRemoteService0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtcmUserInfo0);
        }
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DRtcmListener iRtcmControl$DRtcmListener0) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DRtcmListener iRtcmControl$DRtcmListener0, GGALocation gGALocation0, Map map0) throws Exception {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void cK(Context context0) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void close(boolean z) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void wB(String s) throws Exception {
    }
}

