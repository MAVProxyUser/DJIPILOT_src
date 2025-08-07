package dji.sdk.utmiss;

import android.os.Handler;
import android.os.Looper;
import com.dji.utmisslib.UploadStatus;
import com.dji.utmisslib.UtmissManager;
import com.dji.utmisslib.callback.NetworkHandlerCallback;
import com.dji.utmisslib.callback.NetworkRequestCallback;
import dji.common.error.DJIError;
import dji.midware.data.model.P3.DataUTMISSPush;
import dji.midware.util.NetworkUtils;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
import java.util.HashMap;

public class UTMISSManager {
    public interface Callback {
        void onUpdate(UTMISSFlightDataUploadStatus arg1);
    }

    public interface FlightOrderIDCallback {
        void onUpdate(String arg1);
    }

    static class Holder {
        private static final UTMISSManager lLJ;

        static {
        }

        static UTMISSManager dQU() {
        }
    }

    private boolean gI;
    private Callback lLF;
    private FlightOrderIDCallback lLG;
    private HashMap lLH;
    private OkHttpClient mClient;
    private Handler mainHandler;

    private UTMISSManager() {
        this.gI = false;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.lLH = new HashMap();
    }

    UTMISSManager(dji.sdk.utmiss.UTMISSManager.1 uTMISSManager$10) {
    }

    private void AA(String s) {
    }

    private void Kkkkkkkk(Object object0, Object object1) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, Integer integer1) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, Integer integer1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadStatus uploadStatus0) {
    }

    static OkHttpClient Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UTMISSManager uTMISSManager0) {
    }

    static OkHttpClient Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UTMISSManager uTMISSManager0, OkHttpClient okHttpClient0) {
        uTMISSManager0.mClient = okHttpClient0;
        return okHttpClient0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadStatus uploadStatus0) {
        this.mainHandler.post(new -..Lambda.UTMISSManager.IiZhcGmzRMuKPj07KuKisEClLLE(this, uploadStatus0));
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UTMISSManager uTMISSManager0, Response response0, NetworkRequestCallback networkRequestCallback0) throws IOException {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UTMISSManager uTMISSManager0, IOException iOException0, NetworkRequestCallback networkRequestCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Response response0, NetworkRequestCallback networkRequestCallback0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOException iOException0, NetworkRequestCallback networkRequestCallback0) {
    }

    private void dQR() {
    }

    private int dQS() {
    }

    private void dQT() {

        class dji.sdk.utmiss.UTMISSManager.1 implements NetworkHandlerCallback {
            final UTMISSManager lLI;

            dji.sdk.utmiss.UTMISSManager.1(UTMISSManager uTMISSManager0) {
            }

            @Override  // com.dji.utmisslib.callback.NetworkHandlerCallback
            public boolean get(String s, HashMap hashMap0, NetworkRequestCallback networkRequestCallback0, int v, int v1) {
            }

            @Override  // com.dji.utmisslib.callback.NetworkHandlerCallback
            public boolean post(String s, HashMap hashMap0, byte[] arr_b, int v, NetworkRequestCallback networkRequestCallback0, int v1, int v2) {
            }
        }

    }

    public static UTMISSManager getInstance() {
        return Holder.dQU();
    }

    public UTMISSFlightDataUploadStatus getUploadStatus() {
    }

    public String getUtmissLogPath() {
    }

    public boolean isStarted() {
    }

    private void jn(String s) {
        FlightOrderIDCallback uTMISSManager$FlightOrderIDCallback0 = this.lLG;
        if(uTMISSManager$FlightOrderIDCallback0 != null) {
            uTMISSManager$FlightOrderIDCallback0.onUpdate(s);
        }
    }

    public static void lambda$5QiAgIf23HZi8rnFgykd8AwFYnQ(UTMISSManager uTMISSManager0, Object object0, Object object1) {
    }

    public static void lambda$6sXuQLyoHnrjLNMBK1Hx06EerRI(UTMISSManager uTMISSManager0, String s) {
    }

    public static void lambda$IiZhcGmzRMuKPj07KuKisEClLLE(UTMISSManager uTMISSManager0, UploadStatus uploadStatus0) {
    }

    public static void lambda$jrLbN6SyDRJyKK9ZYQDTmLcOCVw(Integer integer0, Integer integer1) {
    }

    public static void lambda$nth1cMNv7kC5OhYY4l0qfKJmkdI(UTMISSManager uTMISSManager0, UploadStatus uploadStatus0) {
    }

    public static void lambda$sfv3VRWi97qC0bd4oSONcYLJAyE(Integer integer0, Integer integer1) {
    }

    public static void lambda$yiWJb_66_T3cOD7XDGPA9E4xeZ4(UTMISSManager uTMISSManager0, String s) {
    }

    public void onEvent3BackgroundThread(DataUTMISSPush dataUTMISSPush0) {
    }

    private void onPush(int v, int v1, byte[] arr_b, int v2) {
        if(!NetworkUtils.dJq()) {
            return;
        }
        UtmissManager.getInstance().onPush(v, v1, arr_b, v2);
    }

    private int setSerialNumber(String s) {
        return UtmissManager.getInstance().setSerialNumber(s);
    }

    public void setUTMISSFlightDataUpdatedUploadStatusCallback(Callback uTMISSManager$Callback0) {
    }

    public void setUTMISSFlightOrderIDCallback(FlightOrderIDCallback uTMISSManager$FlightOrderIDCallback0) {
        this.lLG = uTMISSManager$FlightOrderIDCallback0;
        UtmissManager.getInstance().listenOrderID(new -..Lambda.UTMISSManager.yiWJb_66_T3cOD7XDGPA9E4xeZ4(this));
    }

    public DJIError startToUpload(UTMISSParam uTMISSParam0) {
    }

    public void stopToUpload() {
    }
}

