package com.dji.industry.pilot.tracking.pinpoint;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.model.Location3D;
import com.dji.mapkit.core.models.DJILatLng;
import dji.common.camera.LaserMeasureInformation;
import dji.common.error.DJIError;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.Subject;
import java.util.ArrayList;
import java.util.List;

public class PinPointService {
    static final class LazyHolder {
        private static final PinPointService gpT;

        static {
        }

        static PinPointService bEf() {
        }
    }

    class MultiRcDataSync {
        private CompositeDisposable cCd;
        final PinPointService gpS;

        public MultiRcDataSync(PinPointService pinPointService0) {
        }

        private boolean Kkkkkk(byte[] arr_b) {
        }

        private List Kkkkkkk(byte[] arr_b) {
        }

        private void Kkkkkkkk(byte[] arr_b) {
        }

        private void Kkkkkkkkk(byte[] arr_b) {
        }

        private void Kkkkkkkkkk(byte[] arr_b) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcDataSync pinPointService$MultiRcDataSync0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcDataSync pinPointService$MultiRcDataSync0) {
        }

        private void bEg() {
        }

        private void bEh() {
        }

        private byte[] cy(List list0) {
        }

        private byte[] kx(boolean z) {
        }

        public static void lambda$hgANC4HUxA1YKx1HZB91ZiSp6ps(MultiRcDataSync pinPointService$MultiRcDataSync0, byte[] arr_b) {
        }

        public static void lambda$oCqiSUXTMQ_eD4dcJyBPNyu2MKE(MultiRcDataSync pinPointService$MultiRcDataSync0, byte[] arr_b) {
        }

        public static void lambda$rxgFkUR1yAfI_P7vRAeCHzO7xF0(MultiRcDataSync pinPointService$MultiRcDataSync0, byte[] arr_b) {
            pinPointService$MultiRcDataSync0.Kkkkkkkk(arr_b);
        }
    }

    private static final String TAG;
    private KeyPresenter drg;
    private DJIKey dsT;
    private CameraIndex duJ;
    private DJIKey eYA;
    private DJIKey eYz;
    public static final int gpE;
    private static final int gpF;
    private Subject gpG;
    private Subject gpH;
    private Subject gpI;
    private PublishSubject gpJ;
    private Location3D gpK;
    private Location3D gpL;
    private boolean gpM;
    private DJIKey gpN;
    private LaserMeasureInformation gpO;
    private CompletableEmitter gpP;
    private MultiRcDataSync gpQ;
    private Float gpR;
    private List gpi;

    private void Kkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    Completable Kkkkkkkkkkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    Completable Wwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    static Subject Wwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
    }

    static Location3D Wwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
    }

    static Subject Wwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0) {
        return locationCoordinate3D0 != null && (Location2D.Wwwwwwwwwwwwwwwwww(locationCoordinate3D0.getLatitude(), locationCoordinate3D0.getLongitude()));
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
    }

    static Subject Wwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
    }

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
    }

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
    }

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
        return pinPointService0.eYA;
    }

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
        return pinPointService0.eYz;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.tracking.pinpoint.PinPointService.2 implements SetCallback {
            final CompletableEmitter fQU;
            final PinPointService gpS;

            com.dji.industry.pilot.tracking.pinpoint.PinPointService.2(CompletableEmitter completableEmitter0) {
                PinPointService.this = pinPointService0;
                this.fQU = completableEmitter0;
                super();
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LaserMeasureInformation laserMeasureInformation0) {
    }

    static Location3D Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0, Location3D location3D0) {
    }

    static LaserMeasureInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0, LaserMeasureInformation laserMeasureInformation0) {
        pinPointService0.gpO = laserMeasureInformation0;
        return laserMeasureInformation0;
    }

    static Float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0, Float float0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0, boolean z) {
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointCommand pinPointCommand0) {
        LogUtil.saveLog("PinPointService", pinPointCommand0.toString());
        return pinPointCommand0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    public Observable bDJ() {
    }

    public Observable bDK() {
    }

    public List bDL() {
        return new ArrayList(this.gpi);
    }

    public Observable bDM() {
    }

    public Observable bDN() {
        return this.gpI.hide();
    }

    public boolean bDO() {
    }

    public void bDP() {
    }

    public Location3D bDQ() {
    }

    Completable bDR() {
    }

    Completable bDS() {
        this.bDY();
        return Completable.ehq();
    }

    Completable bDT() {
    }

    Completable bDU() {
    }

    private Completable bDV() {
    }

    private void bDW() {
    }

    private void bDX() {
    }

    private void bDY() {
    }

    private void bDZ() {
    }

    public float bDk() {
    }

    private void bEa() throws Exception {
    }

    private void bEb() throws Exception {
    }

    private void bEc() throws Exception {
    }

    private void bEd() throws Exception {
    }

    public static PinPointService getInstance() {
    }

    private void kv(boolean z) {
    }

    private Completable kw(boolean z) {
    }

    public static void lambda$I0RrO0ZZZS9FAVt4z7GqUoZOYwI(PinPointService pinPointService0) {
    }

    public static void lambda$MiOZBejVw8j2versbyvUGsNOdeg(PinPointService pinPointService0) {
        pinPointService0.bEb();
    }

    public static void lambda$Nt0J8wKnpV1eHDt1Q7xLoaPkA_c(PinPointService pinPointService0, boolean z, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$S2gNDldwls2r7T4p_Rv7cDTq-VU(PinPointService pinPointService0) {
    }

    public static void lambda$iTXUdJfc0skm1z-Q_xmB5TQoeb0(PinPointService pinPointService0) {
        pinPointService0.bEd();
    }

    public static void lambda$r_MSLtog1aW8UanaRLaHbkH3Cyc(PinPointService pinPointService0, CompletableEmitter completableEmitter0) {
        pinPointService0.Kkkkkkkk(completableEmitter0);
    }

    public void setCameraIndex(CameraIndex cameraIndex0) {
    }

    Completable vS(int v) {
    }

    private void vT(int v) {
    }
}

