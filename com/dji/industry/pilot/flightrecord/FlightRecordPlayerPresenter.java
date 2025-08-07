package com.dji.industry.pilot.flightrecord;

import android.text.TextUtils;
import com.dji.industry.pilot.data.repository.FlightRecordRepository;
import com.dji.industry.pilot.domain.model.Diagnostics.Action;
import com.dji.industry.pilot.domain.model.Diagnostics.Builder;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.Diagnostics.Level;
import com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.places.DJIPlacesClient;
import com.dji.mapkit.core.places.DJIRegeocodeResult;
import com.dji.mapkit.core.utils.DJIGpsUtils;
import com.hwangjr.rxbus.RxBus;
import dji.fr.parse.logic.FlightRecordInfoModel;
import dji.fr.parse.model.FlightRecordDetailModel;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;

public class FlightRecordPlayerPresenter implements Presenter {
    private static final long DELAY_UPDATE;
    private MapDelegate dFN;
    private DJIPlacesClient dKt;
    private long delay;
    private static final int eAB;
    View eAC;
    FlightRecordRepository eAD;
    private int eAE;
    private boolean eAF;
    private float eAG;
    private String eAH;
    private String eAI;
    private String eAJ;
    private DJILatLng eAK;
    private FlightRecordDetailModel eAL;
    private List eAM;
    private FlightRecordInfoModel eAN;
    private List eAO;
    private boolean eAP;
    private boolean eAQ;
    private Disposable eAR;
    private int index;
    private boolean isPause;
    private CompositeDisposable mCompositeDisposable;
    private int position;

    private void Ccc(List list0) throws Exception {
    }

    private void Mm(Boolean boolean0) throws Exception {
    }

    private void Ssssss(long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0, DJIRegeocodeResult dJIRegeocodeResult0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0, Disposable disposable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPlacesClient dJIPlacesClient0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$Presenter
    public void aPX() {
        if(!this.isPause && (this.eAM != null && this.eAM.size() > 0)) {
            if(this.eAL == null) {
                this.eAC.azm();
                this.eAL = (FlightRecordDetailModel)this.eAM.get(this.index);
            }
            int v = this.index * this.eAE / this.eAM.size();
            long v1 = 0x7FFFFFFFFFFFFFFFL;
            if(this.eAL.jfY != null) {
                FlightRecordDetailModel flightRecordDetailModel0 = (FlightRecordDetailModel)this.eAM.get(0);
                v1 = (long)((this.eAL.jfY.djL - flightRecordDetailModel0.jfY.djL) * 100);
                DJILatLng dJILatLng0 = this.eAL.jfY.jhp;
                if((dJILatLng0.isAvailable()) && (this.eAK != null && (this.eAK.isAvailable()))) {
                    double f = DJIGpsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0.latitude, dJILatLng0.longitude, this.eAK.latitude, this.eAK.longitude);
                    if((f < 4.0)) {
                        this.eAG = (float)(((double)this.eAG) + f);
                    }
                }
                this.eAK = dJILatLng0;
            }
            this.eAC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, this.eAN, v1, this.eAG);
            this.eAC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eAL);
            if(!TextUtils.isEmpty(this.eAL.jgk) && !this.eAH.equals(this.eAL.jgk)) {
                this.eAH = this.eAL.jgk;
                String[] arr_s = this.eAL.jgk.split("__");
                Builder diagnostics$Builder0 = new Builder(DiagnosticsType.FLIGHT_RECORD).gv(arr_s[0]);
                if(arr_s.length > 1) {
                    diagnostics$Builder0.gw(arr_s[1]);
                }
                diagnostics$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.NOTIFY).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action.Insert);
                RxBus.aWN().post(diagnostics$Builder0.apo());
            }
            if(!TextUtils.isEmpty(this.eAL.jgl) && !this.eAI.equals(this.eAL.jgl)) {
                this.eAI = this.eAL.jgl;
                String[] arr_s1 = this.eAL.jgl.split("__");
                Builder diagnostics$Builder1 = new Builder(DiagnosticsType.FLIGHT_RECORD).gv(arr_s1[0]);
                if(arr_s1.length > 1) {
                    diagnostics$Builder1.gw(arr_s1[1]);
                }
                diagnostics$Builder1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.ABNORMAL).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action.Insert);
                RxBus.aWN().post(diagnostics$Builder1.apo());
            }
            if(!TextUtils.isEmpty(this.eAL.jgm) && !this.eAJ.equals(this.eAL.jgm)) {
                this.eAJ = this.eAL.jgm;
                String[] arr_s2 = this.eAL.jgm.split("__");
                if(arr_s2.length > 0) {
                    Builder diagnostics$Builder2 = new Builder(DiagnosticsType.FLIGHT_RECORD).gv(arr_s2[0]);
                    if(arr_s2.length > 1) {
                        diagnostics$Builder2.gw(arr_s2[1]);
                    }
                    diagnostics$Builder2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.DANGEROUS).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action.Insert);
                    RxBus.aWN().post(diagnostics$Builder2.apo());
                }
            }
            if(this.index < this.eAM.size() - 1) {
                int v2 = this.index;
                this.index = v2 + 1;
                this.eAL = (FlightRecordDetailModel)this.eAM.get(v2);
                this.Ssssss(this.delay);
                return;
            }
            this.aQg();
            this.eAC.Wwwwwwwwwwwwwwwwwwwwwww(this.eAN);
            this.aQf();
        }
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$Presenter
    public void aPY() {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$Presenter
    public void aPZ() {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$Presenter
    public void aQa() {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$Presenter
    public void aQb() {
        if(this.eAF) {
            return;
        }
        int v = this.position - 1;
        if(v >= 0 && v < this.eAO.size()) {
            this.position = v;
            this.eAN = (FlightRecordInfoModel)this.eAO.get(this.position);
            this.Wwwwwwwwwwwwwwwwwwwwww(this.eAN);
        }
    }

    private void aQf() {
        this.eAL = null;
        this.index = 0;
        this.eAG = 0.0f;
        this.eAK = null;
        this.eAH = "";
        this.eAI = "";
        this.eAJ = "";
    }

    private void aQg() {
        if((Math.abs(this.eAG - this.eAN.eAG) > 50.0f)) {
            this.eAN.eAG = this.eAG;
            this.eAN.FH(2);
            this.eAD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eAN).subscribe();
        }
    }

    private void aQh() throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$Presenter
    public void axM() {
    }

    public static void lambda$Jz0qqrW_vKo94jNlqoPdTo4kLW4(FlightRecordPlayerPresenter flightRecordPlayerPresenter0) {
    }

    public static void lambda$M_aJFcouSdruweM_WtnIyYekCAk(FlightRecordPlayerPresenter flightRecordPlayerPresenter0, FlightRecordInfoModel flightRecordInfoModel0, DJIRegeocodeResult dJIRegeocodeResult0) {
    }

    public static Observable lambda$NZkIE6NHgvZzgRhPMLrQd3jezoU(FlightRecordPlayerPresenter flightRecordPlayerPresenter0, FlightRecordInfoModel flightRecordInfoModel0) {
        return flightRecordPlayerPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightRecordInfoModel0);
    }

    public static void lambda$Zg02pSysK6TmXs4GK8V5PghNaW4(FlightRecordPlayerPresenter flightRecordPlayerPresenter0, Boolean boolean0) {
    }

    public static void lambda$bxj3LYNrE1GwUxgSMsq403hD0s8(FlightRecordPlayerPresenter flightRecordPlayerPresenter0, FlightRecordInfoModel flightRecordInfoModel0, Disposable disposable0) {
    }

    public static void lambda$muNqzdoXU6CjDmFRrv2AhySEWKQ(FlightRecordPlayerPresenter flightRecordPlayerPresenter0, List list0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$Presenter
    public void m(int v, int v1) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$Presenter
    public void pO(int v) {
        if(!this.isPause && (this.eAM != null && this.eAM.size() > 0)) {
            this.eAQ = this.eAR != null && !this.eAR.isDisposed();
            if(this.eAQ) {
                this.eAR.dispose();
            }
            this.eAC.azm();
            this.aQf();
            int v1 = (int)(((float)(this.eAM.size() * v)) * 1.0f / ((float)this.eAE));
            ArrayList arrayList0 = new ArrayList(v1);
            for(int v2 = 0; v2 < v1; ++v2) {
                this.index = v2;
                this.eAL = (FlightRecordDetailModel)this.eAM.get(v2);
                if(this.eAL.jfY != null && (this.eAL.jfY.jho)) {
                    DJILatLng dJILatLng0 = this.eAL.jfY.jhp;
                    if(dJILatLng0.isAvailable()) {
                        if(this.eAK != null && (this.eAK.isAvailable())) {
                            double f = DJIGpsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0.latitude, dJILatLng0.longitude, this.eAK.latitude, this.eAK.longitude);
                            if((f < 4.0)) {
                                this.eAG = (float)(((double)this.eAG) + f);
                            }
                        }
                        arrayList0.add(dJILatLng0);
                    }
                    this.eAK = dJILatLng0;
                }
            }
            if(this.eAL == null) {
                this.index = v1;
                if(this.eAQ) {
                    this.Ssssss(0L);
                }
                return;
            }
            this.eAC.Wwwwwwwwwwwwwwwww(arrayList0);
            this.eAC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eAL);
            long v3 = (long)((this.eAL.jfY.djL - ((FlightRecordDetailModel)this.eAM.get(0)).jfY.djL) * 100);
            this.eAC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, this.eAN, v3, this.eAG);
            this.index = v1;
            if(this.eAQ) {
                this.Ssssss(0L);
            }
        }
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$Presenter
    public void setMap(MapDelegate mapDelegate0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$Presenter
    public void setSpeed(int v) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$Presenter
    public void stopLoading() {
    }
}

