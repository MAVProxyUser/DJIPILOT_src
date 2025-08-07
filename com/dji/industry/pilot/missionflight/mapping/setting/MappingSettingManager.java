package com.dji.industry.pilot.missionflight.mapping.setting;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.CollectionUtil;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.missionflight.EdgePointModel;
import com.dji.industry.pilot.data.model.missionflight.Mapping3DWaylineModel;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.data.model.missionflight.MappingMissionModel;
import com.dji.industry.pilot.missionflight.map.MapUtils;
import com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayer.MapEventListener;
import com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayerImpl;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingAdvanced2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingBasic2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingCameraType;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingObliqueParam;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingParameter.Builder;
import com.dji.industry.pilot.missionflight.mapping.setting.model.Overview;
import com.dji.industry.pilot.missionflight.mapping.util.MappingUtils;
import com.dji.industry.pilot.missionflight.mapping.widget.MappingWaylineSelectView.WaylineSelectListener;
import com.dji.industry.pilot.ppe.model.PPEResult;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.utils.DJIGpsUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class MappingSettingManager {
    interface Command {
        void execute(MissionChangeObserver arg1);
    }

    public interface MissionChangeObserver {
        void V(List arg1);

        void Wwwwwwwwwww(String arg1, boolean arg2);

        void Wwwwwwwwwwwww(DJILatLng arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwww(float arg1, float arg2, float arg3, float arg4);

        void Wwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwww(MissionType arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, DJILatLng arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasic2DModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingAdvanced2DModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType arg1, float arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview arg1);

        void af(List arg1);

        void ag(List arg1);

        void ah(List arg1);

        void bpW();

        void onClear();

        void onMappingMissionNameChange(String arg1);

        void sL(int arg1);
    }

    private Disposable csu;
    private int ev;
    private MissionType fDk;
    private final Overview fFY;
    private int fGA;
    private final MapEventListener fGB;
    private WaylineSelectListener fGC;
    private static final int fGk;
    private MappingBasic2DModel fGl;
    private MappingAdvanced2DModel fGm;
    private MappingMissionModel fGn;
    private List fGo;
    private PPEResult fGp;
    private final List fGq;
    private boolean fGr;
    private int fGs;
    private final MappingObliqueParam fGt;
    private List fGu;
    private double fGv;
    private double fGw;
    private float fGx;
    private List fGy;
    private DJILatLng fGz;
    private boolean mInitialized;
    private final Object mLock;

    private void Kkkkkkkkkkkkkkkkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {
    }

    public boolean M(int v, int v1) {
    }

    public void W(List list0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MappingSettingManager.LhIyADpf8lydYQ62E3YkdDQ8F18(list0));
    }

    private void Wwwwwwwwwwwwwwwwww(double f) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGo, f);
        if(this.bqd()) {
            int v = ((int)(this.fGp.getDirection() + 0.5)) % 360;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGo, ((double)v));
            this.bqr();
            this.bqe();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MappingSettingManager.EBAvrYOJE2yRKhqOhSYMXT1PPIk(this, v));
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) {
    }

    static PPEResult Wwwwwwwwwwwwwwwwwwwwww(MappingSettingManager mappingSettingManager0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwww(MappingSettingManager mappingSettingManager0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwww(MappingSettingManager mappingSettingManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingManager mappingSettingManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingManager mappingSettingManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MappingSettingManager.p5v-CEF6hoY22ld72oBGGyDM0qA(mappingCameraModel0));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    static MappingObliqueParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingManager mappingSettingManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    static MissionType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingManager mappingSettingManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingManager mappingSettingManager0) {
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasic2DModel mappingBasic2DModel0) {
    }

    static Overview Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingManager mappingSettingManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    private static DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgePointModel edgePointModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
        mappingSettingManager$MissionChangeObserver0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType.Mapping2D, f);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingManager mappingSettingManager0, List list0, double f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasic2DModel mappingBasic2DModel0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, double f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingAdvanced2DModel mappingAdvanced2DModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasic2DModel mappingBasic2DModel0) {
        if(CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGo)) {
            int v = this.ev;
            if(v != -1) {
                EdgePointModel edgePointModel0 = (EdgePointModel)this.fGo.get(v);
                if(Double.compare(edgePointModel0.getLatitude(), mappingBasic2DModel0.getLatitude()) != 0 || Double.compare(edgePointModel0.getLongitude(), mappingBasic2DModel0.getLongitude()) != 0) {
                    this.fGq.clear();
                    for(Object object0: this.fGo) {
                        EdgePointModel edgePointModel1 = ((EdgePointModel)object0).aaM();
                        this.fGq.add(edgePointModel1);
                    }
                    ((EdgePointModel)this.fGq.get(this.ev)).setLatitude(mappingBasic2DModel0.getLatitude());
                    ((EdgePointModel)this.fGq.get(this.ev)).setLongitude(mappingBasic2DModel0.getLongitude());
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGq, ((double)this.fGn.abg().getDirection()));
                    if(this.bqd()) {
                        edgePointModel0.setLatitude(mappingBasic2DModel0.getLatitude());
                        edgePointModel0.setLongitude(mappingBasic2DModel0.getLongitude());
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MappingSettingManager.pPm8W_kD4mI2fyFmj_jV8XnuQyc(this, mappingBasic2DModel0));
                    }
                    else {
                        mappingBasic2DModel0.setLatitude(edgePointModel0.getLatitude());
                        mappingBasic2DModel0.setLongitude(edgePointModel0.getLongitude());
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MappingSettingManager.nZxHbVrnSKI5O9Rd5GZWzWiKEYQ(mappingBasic2DModel0));
                    }
                }
            }
        }
        int v1 = this.fGl.getAltitude() == mappingBasic2DModel0.getAltitude() ? 0 : 1;
        float f = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingBasic2DModel0);
        this.fGl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingBasic2DModel0);
        MappingUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGn.abg(), this.fGl);
        if(v1 != 0) {
            this.fGm.Oooooooooo(f);
            MappingUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGn.abg(), this.fGm);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MappingSettingManager.pQTm36owXKzcgjbFHidhLqaVg_s(((float)mappingBasic2DModel0.getAltitude()) * 1.0f, 0.0f, f, ((float)mappingBasic2DModel0.getAltitude()) * 0.01f));
        }
        this.Wwwwwwwwwwwwwwwwww(((double)this.fGn.abg().getDirection()));
    }

    private static DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgePointModel edgePointModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Command mappingSettingManager$Command0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
        if(this.fGs == 0 && (this.bqd())) {
            mappingSettingManager$MissionChangeObserver0.ag(this.je(this.fGl.aaS()));
        }
        if(MissionType.Mapping3D == this.fDk && ((mappingSettingManager$MissionChangeObserver0 instanceof MappingMapLayerImpl)) && (this.fGt.isValid())) {
            this.csu = Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MappingSettingManager.03F_32qIQcSOKWZly0H2HEP6gTs(this)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL()).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).subscribe(new -..Lambda.MappingSettingManager.oCeDZvipFUOdkgJ_tFO71TTEmKc(this, mappingSettingManager$MissionChangeObserver0));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0, List list0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingManager mappingSettingManager0, double f) {
        mappingSettingManager0.Wwwwwwwwwwwwwwwwww(f);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasic2DModel mappingBasic2DModel0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, double f) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingManager mappingSettingManager0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraType mappingCameraType0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingAdvanced2DModel mappingAdvanced2DModel0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasic2DModel mappingBasic2DModel0) {
    }

    public void bnc() {
        this.ev = -1;
        this.fGr = false;
        this.fGo.clear();
        this.fGt.clear();
        List list0 = this.fGu;
        if(list0 != null) {
            list0.clear();
        }
        this.fGu = null;
        this.fGp = null;
        this.fFY.init();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MappingSettingManager.P65EPHlRDZWxZ-d78KME_Ky_jSI(this));
    }

    public boolean bqc() {
    }

    private boolean bqd() {
        return this.fGp != null && (CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGp.getWaypointList()));
    }

    private void bqe() {
    }

    public boolean bqf() {
    }

    public WaylineSelectListener bqg() {
    }

    public MapEventListener bqh() {
    }

    public MappingMissionModel bqi() {
    }

    private void bqj() {
        MissionInfoModel missionInfoModel0 = this.fGn.aaz();
        List list0 = this.fGn.Yv();
        if(!DJIGpsUtils.Wwwwwwwwwwwwwwwwww(missionInfoModel0.getLatitude(), missionInfoModel0.getLongitude()) && !CollectionUtil.isEmpty(list0)) {
            missionInfoModel0.setLatitude(((EdgePointModel)list0.get(0)).getLatitude());
            missionInfoModel0.setLongitude(((EdgePointModel)list0.get(0)).getLongitude());
        }
    }

    public Overview bqk() {
    }

    public Builder bql() {
    }

    public boolean bqm() {
        if(this.ev >= 0 && this.fGo != null) {
            this.fGq.clear();
            for(Object object0: this.fGo) {
                EdgePointModel edgePointModel0 = ((EdgePointModel)object0).aaM();
                this.fGq.add(edgePointModel0);
            }
            this.fGq.remove(this.ev);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGq, -1.0);
            if(!this.bqd()) {
                return false;
            }
            this.fGo.remove(this.ev);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MappingSettingManager.PQqrdkCIdp1b4nKCZpQ3ivQJgjg(this));
            if(this.ev == this.fGo.size()) {
                --this.ev;
            }
            this.Wwwwwwwwwwwwwwwwww(-1.0);
            this.bqr();
            if(this.fGo.size() == 3) {
                this.fFY.jj(false);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MappingSettingManager.QrbAyTZYJcfOJ6_xsZbQgntGLiQ(this));
            }
            return true;
        }
        return false;
    }

    public List bqn() {
    }

    public List bqo() {
    }

    public List bqp() {
    }

    public DJILatLng bqq() {
        return this.fGz;
    }

    private void bqr() {
        if(this.fGs == 0) {
            if(!this.bqd()) {
                return;
            }
            this.fFY.setDistance(((int)this.fGp.getDistanceAll()));
            int v = this.jf(this.fGl.aaS());
            this.fFY.sY(v);
            this.fFY.sZ(((int)this.fGp.getFarmArea()));
            int v1 = this.je(this.fGl.aaS()).size();
            this.fFY.sX(v1);
            int v2 = MappingUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((List)this.fGp.getWaypointList().get(0)), this.fGn.abg().getSpeed());
            this.fFY.setTime(v2);
            return;
        }
        if(!this.fGt.isValid()) {
            return;
        }
        PPEResult pPEResult0 = (PPEResult)this.fGt.bqA().get(this.fGs - 1);
        this.fFY.setDistance(((int)pPEResult0.getDistanceAll()));
        this.fFY.sY(pPEResult0.getShotNum());
        this.fFY.sZ(((int)pPEResult0.getFarmArea()));
        this.fFY.sX(((ArrayList)pPEResult0.getWaypointList().get(0)).size());
        float f = ((Mapping3DWaylineModel)this.fGn.abg()).aaW();
        this.fFY.setTime(MappingUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((List)pPEResult0.getWaypointList().get(0)), f));
    }

    public void destroy() {
        LogUtil.w("Manager: destroyed ", new Object[0]);
        this.mInitialized = false;
        Object object0 = this.mLock;
        synchronized(object0) {
            this.fGy.clear();
        }
        if(this.csu != null && !this.csu.isDisposed()) {
            this.csu.dispose();
        }
        this.fGn = null;
        this.fGo = null;
    }

    private float j(float f) {
    }

    public void jS(String s) {
        if(this.fGn != null && this.fGn.aaz() != null) {
            this.fGn.aaz().setName(s);
        }
    }

    public boolean jT(String s) {
    }

    private List je(boolean z) {
        List list0 = MappingUtils.Wwwwwwwwwwwwwwww(((ArrayList)this.fGp.getWaypointList().get(0)));
        if(z) {
            DJILatLng dJILatLng0 = MappingUtils.an(this.fGo);
            if(dJILatLng0 != null) {
                list0.add(dJILatLng0);
            }
        }
        return list0;
    }

    private int jf(boolean z) {
    }

    public void jg(boolean z) {
        MissionInfoModel missionInfoModel0 = this.fGn.aaz();
        missionInfoModel0.O00000000(System.currentTimeMillis());
        String s = MapUtils.jH("snapshot_temp");
        String s1 = MapUtils.jH((missionInfoModel0.getName() + "_" + missionInfoModel0.aaf()));
        MapUtils.Lllll(MapUtils.jG(s), MapUtils.jG(s1));
        missionInfoModel0.et(MapUtils.jG(s1));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MappingSettingManager.ucPHAGKszBGUlMtxCCMct8daMh0(s1, z));
        this.bqj();
    }

    public static void lambda$03F_32qIQcSOKWZly0H2HEP6gTs(MappingSettingManager mappingSettingManager0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$0uG8TRtOD38YiWplV4TLqb8Np4Q(float f, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$9jBE7JVYlm2BioV5C3qm_IdnqiI(MappingSettingManager mappingSettingManager0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$EBAvrYOJE2yRKhqOhSYMXT1PPIk(MappingSettingManager mappingSettingManager0, int v, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public static DJILatLng lambda$GoDYz_dY9DmRtPFbzBsvL2jsWTQ(EdgePointModel edgePointModel0) {
    }

    public static void lambda$LhIyADpf8lydYQ62E3YkdDQ8F18(List list0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$LpqnpY8DaGspD8x-TMzL-UCKfOc(MappingSettingManager mappingSettingManager0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$M1u4MoyDOif-5CGET1YhV9OHapo(MappingSettingManager mappingSettingManager0, int v) {
    }

    public static void lambda$P65EPHlRDZWxZ-d78KME_Ky_jSI(MappingSettingManager mappingSettingManager0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$PQqrdkCIdp1b4nKCZpQ3ivQJgjg(MappingSettingManager mappingSettingManager0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
        mappingSettingManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(mappingSettingManager$MissionChangeObserver0);
    }

    public static void lambda$Pl-Gx0mZrVuhO0maiCr6wlMgYYw(MappingCameraModel mappingCameraModel0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
        MappingSettingManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingCameraModel0, mappingSettingManager$MissionChangeObserver0);
    }

    public static void lambda$QrbAyTZYJcfOJ6_xsZbQgntGLiQ(MappingSettingManager mappingSettingManager0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$k3DbApYiyi8fGuM2jRelMibHTOk(MappingSettingManager mappingSettingManager0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$nZxHbVrnSKI5O9Rd5GZWzWiKEYQ(MappingBasic2DModel mappingBasic2DModel0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
        MappingSettingManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingBasic2DModel0, mappingSettingManager$MissionChangeObserver0);
    }

    public static void lambda$oCeDZvipFUOdkgJ_tFO71TTEmKc(MappingSettingManager mappingSettingManager0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0, List list0) {
    }

    public static void lambda$p5v-CEF6hoY22ld72oBGGyDM0qA(MappingCameraModel mappingCameraModel0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$pPm8W_kD4mI2fyFmj_jV8XnuQyc(MappingSettingManager mappingSettingManager0, MappingBasic2DModel mappingBasic2DModel0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$pQTm36owXKzcgjbFHidhLqaVg_s(float f, float f1, float f2, float f3, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
        MappingSettingManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, f2, f3, mappingSettingManager$MissionChangeObserver0);
    }

    public static DJILatLng lambda$qBUYNY9rC16bZod3vTKEV1XPraI(EdgePointModel edgePointModel0) {
    }

    public static void lambda$ucPHAGKszBGUlMtxCCMct8daMh0(String s, boolean z, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
        MappingSettingManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, z, mappingSettingManager$MissionChangeObserver0);
    }

    public static void lambda$vXEnt-rQwKdaz_nSCZlRz3ewX_w(float f, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$wMEuUsC_9k9BUGcoE-o_UqqWJDY(MappingSettingManager mappingSettingManager0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$yAbHyIhfm4n5nEcNG-2SI76eTrI(MappingSettingManager mappingSettingManager0, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
    }

    public int sM(int v) {
        if(v == 0) {
            return this.bqd() ? this.jf(this.fGl.aaS()) : 0;
        }
        return this.fGt.isValid() ? ((PPEResult)this.fGt.bqA().get(v - 1)).getShotNum() : 0;
    }

    private void sN(int v) {
    }

    class com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager.1 implements MapEventListener {
        final MappingSettingManager fGD;

        com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager.1(MappingSettingManager mappingSettingManager0) {
        }

        private void Wwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayer$MapEventListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
            if(!this.fGD.mInitialized) {
                return;
            }
            if(v >= 0) {
                List list0 = MappingSettingManager.Wwwwwwwwwwwwwwwwwwwwwwww(this.fGD);
                if(MappingSettingManager.Wwwwwwwwwwwwwwwwwwwwwww(this.fGD)) {
                    ++v;
                }
                EdgePointModel edgePointModel0 = (EdgePointModel)list0.get(v);
                edgePointModel0.setLongitude(dJILatLng0.longitude);
                edgePointModel0.setLatitude(dJILatLng0.latitude);
            }
            this.fGD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingManager.Wwwwwwwwwwwwwwwwwwwwwwww(this.fGD), -1.0);
            if(MappingSettingManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGD)) {
                MappingSettingManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGD, MappingSettingManager.Wwwwwwwwwwwwwwwwwwwwwwww(this.fGD), MappingSettingManager.Wwwwwwwwwwwwwwwwwwwwww(this.fGD).getDirection());
            }
            -..Lambda.MappingSettingManager.1.aFgWp11hHPEV3NI4c3cV0dIIiVs -$$Lambda$MappingSettingManager$1$aFgWp11hHPEV3NI4c3cV0dIIiVs0 = new -..Lambda.MappingSettingManager.1.aFgWp11hHPEV3NI4c3cV0dIIiVs(this);
            this.fGD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-$$Lambda$MappingSettingManager$1$aFgWp11hHPEV3NI4c3cV0dIIiVs0);
        }

        @Override  // com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayer$MapEventListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayer$MapEventListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
            if((this.fGD.mInitialized) && this.fGD.fGo != null) {
                if(v >= 0 && v < this.fGD.fGo.size()) {
                    EdgePointModel edgePointModel0 = (EdgePointModel)this.fGD.fGo.get(v);
                    edgePointModel0.setLongitude(dJILatLng0.longitude);
                    edgePointModel0.setLatitude(dJILatLng0.latitude);
                    this.fGD.fGl.setLatitude(dJILatLng0.latitude);
                    this.fGD.fGl.setLongitude(dJILatLng0.longitude);
                    -..Lambda.MappingSettingManager.1.MyWTovgoBGF8Q9LQky1PmiRLUd8 -$$Lambda$MappingSettingManager$1$MyWTovgoBGF8Q9LQky1PmiRLUd80 = new -..Lambda.MappingSettingManager.1.MyWTovgoBGF8Q9LQky1PmiRLUd8(this);
                    this.fGD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-$$Lambda$MappingSettingManager$1$MyWTovgoBGF8Q9LQky1PmiRLUd80);
                }
                MappingSettingManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGD, -1.0);
                MappingSettingManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGD, false);
                if(!MappingSettingManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGD) && !this.fGD.bqc()) {
                    ToastBox.dh(AndUtil.iY(0x7F1111CE));  // string:mapping_no_camera_notice "Please choose a camera"
                }
            }
        }

        @Override  // com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayer$MapEventListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayer$MapEventListener
        public void bpV() {
        }

        public static void lambda$C0IhcuqMwukaj0GdkXCWjoEzXvQ(com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager.1 mappingSettingManager$10, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
        }

        public static void lambda$MyWTovgoBGF8Q9LQky1PmiRLUd8(com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager.1 mappingSettingManager$10, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
            mappingSettingManager$10.Wwwwwwwwwwwwwwwwwwwwww(mappingSettingManager$MissionChangeObserver0);
        }

        public static void lambda$aFgWp11hHPEV3NI4c3cV0dIIiVs(com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager.1 mappingSettingManager$10, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
        }

        public static void lambda$rdWD75vcGK3_YK9p3LW7iS0OtsM(com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager.1 mappingSettingManager$10, MissionChangeObserver mappingSettingManager$MissionChangeObserver0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayer$MapEventListener
        public void sI(int v) {
            if((this.fGD.mInitialized) && this.fGD.fGo != null && this.fGD.fGo.size() >= v) {
                this.fGD.ev = v;
                this.fGD.fGl.setLatitude(((EdgePointModel)this.fGD.fGo.get(v)).getLatitude());
                this.fGD.fGl.setLongitude(((EdgePointModel)this.fGD.fGo.get(v)).getLongitude());
                -..Lambda.MappingSettingManager.1.rdWD75vcGK3_YK9p3LW7iS0OtsM -$$Lambda$MappingSettingManager$1$rdWD75vcGK3_YK9p3LW7iS0OtsM0 = new -..Lambda.MappingSettingManager.1.rdWD75vcGK3_YK9p3LW7iS0OtsM(this);
                this.fGD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-$$Lambda$MappingSettingManager$1$rdWD75vcGK3_YK9p3LW7iS0OtsM0);
            }
        }
    }

}

