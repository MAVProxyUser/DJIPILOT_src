package com.dji.industry.pilot.missionflight.strip.setting;

import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.CollectionUtil;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.data.model.missionflight.StripEdgePointModel;
import com.dji.industry.pilot.data.model.missionflight.StripMissionModel;
import com.dji.industry.pilot.missionflight.strip.map.StripMapLayer.MapEventListener;
import com.dji.industry.pilot.missionflight.strip.setting.model.Overview;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripAdvancedModel;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripBasicModel;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripCameraType;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripParameter.Builder;
import com.dji.industry.pilot.missionflight.strip.util.StripUtils;
import com.dji.industry.pilot.ppe.model.StripMapModel.Area;
import com.dji.industry.pilot.ppe.model.StripPPEArea;
import com.dji.industry.pilot.ppe.model.StripPPEResult;
import com.dji.mapkit.core.models.DJILatLng;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class StripSettingManager {
    interface Command {
        void execute(MissionChangeObserver arg1);
    }

    public interface MissionChangeObserver {
        void V(List arg1);

        void Wwwwwwwwwww(MappingCameraModel arg1);

        void Wwwwwwwwwww(String arg1, boolean arg2);

        void Wwwwwwwwwwww(MappingCameraModel arg1);

        void Wwwwwwwwwwwww(DJILatLng arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwww(MissionType arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, DJILatLng arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, boolean arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, boolean arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripAdvancedModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripBasicModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType arg1, float arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, List arg2, List arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview arg1);

        void aC(List arg1);

        void aD(List arg1);

        void aI(List arg1);

        void af(List arg1);

        void ag(List arg1);

        void ay(List arg1);

        void bpW();

        void onClear();

        void onStripMissionNameChange(String arg1);

        void sL(int arg1);
    }

    public interface StripAreaSelectChangeListener {
        void at(List arg1);
    }

    private Disposable csu;
    private int ev;
    private MissionType fDk;
    private int fGA;
    private static final int fGk;
    private List fGo;
    private final List fGq;
    private float fGx;
    private List fGy;
    private DJILatLng fGz;
    private List fJU;
    private final Overview fKa;
    private StripBasicModel fKg;
    private StripAdvancedModel fKh;
    private StripMissionModel fKi;
    private StripPPEResult fKj;
    private double fKk;
    private boolean fKl;
    private List fKm;
    private StripAreaSelectChangeListener fKn;
    private boolean fKo;
    private final MapEventListener fKp;
    private boolean mInitialized;
    private final Object mLock;

    public boolean M(int v, int v1) {
    }

    private StripPPEArea P(int v, int v1) {
        return StripUtils.Q(v, v1);
    }

    public void Wwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    public void Wwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.StripSettingManager.y_SP_FAQ5r5XYjd-Qj219gVKT0w(mappingCameraModel0));
    }

    public void Wwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingManager stripSettingManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
        stripSettingManager$MissionChangeObserver0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fKg);
    }

    static Overview Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingManager stripSettingManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    private static DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripEdgePointModel stripEdgePointModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
        stripSettingManager$MissionChangeObserver0.Wwwwwwwwwwwww(this.fGz);
    }

    private static DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripEdgePointModel stripEdgePointModel0) {
        return new DJILatLng(stripEdgePointModel0.getLatitude(), stripEdgePointModel0.getLongitude());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    private static DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripEdgePointModel stripEdgePointModel0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingManager stripSettingManager0, List list0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
        if(stripSettingManager$MissionChangeObserver0 != null) {
            Object object0 = this.mLock;
            synchronized(object0) {
                this.fGy.remove(stripSettingManager$MissionChangeObserver0);
                return;
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripAdvancedModel stripAdvancedModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripBasicModel stripBasicModel0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingManager stripSettingManager0, int v) {
    }

    private static DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripEdgePointModel stripEdgePointModel0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, StripPPEArea stripPPEArea0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, StripPPEArea stripPPEArea0, boolean z, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Command stripSettingManager$Command0) {
        Object object0 = this.mLock;
        synchronized(object0) {
            if(CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGy)) {
                for(Object object1: this.fGy) {
                    stripSettingManager$Command0.execute(((MissionChangeObserver)object1));
                }
            }
            return;
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingManager stripSettingManager0, int v, int v1, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingManager stripSettingManager0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripBasicModel stripBasicModel0, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripAreaSelectChangeListener stripSettingManager$StripAreaSelectChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraType stripCameraType0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripAdvancedModel stripAdvancedModel0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripBasicModel stripBasicModel0) {
        StripMissionModel stripMissionModel0 = this.fKi.abo();
        StripUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripMissionModel0.abn(), stripBasicModel0);
        return this.Wwwwwwwwwwwwwwwwwwwwww(stripMissionModel0);
    }

    private String aE(List list0) {
    }

    private void aF(List list0) {
    }

    public List aG(List list0) {
    }

    private void aH(List list0) {
    }

    public void ar(List list0) {
    }

    public void bnc() {
        this.ev = -1;
        this.fGo.clear();
        this.fKj = null;
        this.fKa.init();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.StripSettingManager.HJClxvdmGhc8UEyAoJ2RAuSGR-s.INSTANCE);
        this.aH(this.fGo);
        this.brU();
    }

    public boolean bqc() {
    }

    private void bqj() {
    }

    public boolean bqm() {
        if(this.ev < 0) {
            return false;
        }
        this.fGq.clear();
        for(Object object0: this.fGo) {
            StripEdgePointModel stripEdgePointModel0 = ((StripEdgePointModel)object0).abm();
            this.fGq.add(stripEdgePointModel0);
        }
        this.fGq.remove(this.ev);
        this.fGo.remove(this.ev);
        if(this.fGo.size() == 0) {
            this.fKa.jj(false);
            this.fKa.jk(false);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.StripSettingManager.5doakXnxjP90cblseDT7dibCTM0.INSTANCE);
        }
        else {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.StripSettingManager.VmW2VwjqMcGLSPpWk4P9lbTPEbM(this));
            if(this.ev == this.fGo.size()) {
                --this.ev;
            }
        }
        this.aH(this.fGo);
        this.brU();
        return true;
    }

    public List bqn() {
    }

    public List bqo() {
    }

    public DJILatLng bqq() {
        return this.fGz;
    }

    private void bqr() {
    }

    public boolean brI() {
    }

    private List brJ() {
    }

    private int brK() {
    }

    private void brL() {
    }

    public MapEventListener brM() {
    }

    public StripMissionModel brN() {
        return this.fKi;
    }

    public Overview brO() {
    }

    public Builder brP() {
    }

    public void brQ() {
    }

    public void brR() {
    }

    public void brS() {
    }

    public List brT() {
        return !this.mInitialized || !this.brI() ? null : this.fKj.getAreas();
    }

    private void brU() {
    }

    private float brV() {
    }

    public void brh() {
    }

    public void destroy() {
    }

    public int getPointCount(int v) {
    }

    private float j(float f) {
    }

    public void jX(String s) {
    }

    public void jY(String s) {
    }

    public boolean jZ(String s) {
    }

    public void jg(boolean z) {
    }

    public void jn(boolean z) {
    }

    public static void lambda$5doakXnxjP90cblseDT7dibCTM0(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$8ji8SFme_B4KXXfQxQXUSYsF1Xg(MappingCameraModel mappingCameraModel0, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public static DJILatLng lambda$A1kgsUQ8c_7ECsd61B2rpSr9ygw(StripEdgePointModel stripEdgePointModel0) {
        return StripSettingManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripEdgePointModel0);
    }

    public static DJILatLng lambda$G9I4hN9FUHcZeH1xhZAtrBCmAKw(StripEdgePointModel stripEdgePointModel0) {
        return StripSettingManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripEdgePointModel0);
    }

    public static void lambda$GwRzhJs3tKSE92XAwPcrWstml2g(StripSettingManager stripSettingManager0, StripBasicModel stripBasicModel0, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
        stripSettingManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripBasicModel0, stripSettingManager$MissionChangeObserver0);
    }

    public static void lambda$HJClxvdmGhc8UEyAoJ2RAuSGR-s(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$JkU0yMgm0oNkj3cVyHF2JaKCUgE(StripSettingManager stripSettingManager0, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$Kj9-iQfrv7-5j3m8NNXwesIMpgM(StripSettingManager stripSettingManager0, int v, StripPPEArea stripPPEArea0, boolean z, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public static DJILatLng lambda$LMDKnqe39TPeji1DFIhns4H7np4(StripEdgePointModel stripEdgePointModel0) {
    }

    public static void lambda$SS2kbCGXAIGOdpMeQWt_SfFUbVE(StripSettingManager stripSettingManager0, int v, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$VmW2VwjqMcGLSPpWk4P9lbTPEbM(StripSettingManager stripSettingManager0, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
        stripSettingManager0.Wwwwwwwwwwwwwwwwwwwwwwwwww(stripSettingManager$MissionChangeObserver0);
    }

    public static void lambda$_7t7Hp5-V1W-w-K_mZP5waZouek(StripSettingManager stripSettingManager0, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$dctEZiJ568fUwkVvEkIUnPNzEuo(List list0, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$gE-PegRhmoZ7rApO8K9uG76s-1U(StripSettingManager stripSettingManager0, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$hojGMMNSteBPePQL69ogCoJQmj8(StripSettingManager stripSettingManager0, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$iGDMYXLTecNa0MFwkP64rxT2PYE(String s, boolean z, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$k0ZxeLphbPLH2scMi6_oLYDvBmI(float f, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public static DJILatLng lambda$r1rY__H4l9Q1Gjr7aU8LqSBLEcM(StripEdgePointModel stripEdgePointModel0) {
    }

    public static void lambda$uW6dEqWHa8QdE1SGI088jBAExQA(StripSettingManager stripSettingManager0, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
        stripSettingManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripSettingManager$MissionChangeObserver0);
    }

    public static void lambda$y5wK8N_Pz2dVQix1b3CNqSPlH7w(StripSettingManager stripSettingManager0, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public static void lambda$y_SP_FAQ5r5XYjd-Qj219gVKT0w(MappingCameraModel mappingCameraModel0, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
    }

    public int sM(int v) {
        Area stripMapModel$Area0 = (Area)this.fKj.getAreas().get(((Integer)this.fKm.get(v)).intValue());
        return this.fKj.getShotDistance() == 0.0f || stripMapModel$Area0.getPathPoints() == null || stripMapModel$Area0.getPathPoints().size() == 0 ? 0 : ((int)(stripMapModel$Area0.getTotalLength() / this.fKj.getShotDistance()));
    }

    public void tl(int v) {
    }

    public int tm(int v) {
        return StripUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Area)this.fKj.getAreas().get(((Integer)this.fKm.get(v)).intValue())), this.fKi.abn().getSpeed());
    }

    public float tn(int v) {
    }

    class com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager.1 implements MapEventListener {
        final StripSettingManager fKq;

        com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager.1(StripSettingManager stripSettingManager0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer$MapEventListener
        public void O(int v, int v1) {
        }

        @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer$MapEventListener
        public void Wwwwwwwww(DJILatLng dJILatLng0) {
        }

        private void Wwwwwwwwwwwwwwwwwwww(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
            stripSettingManager$MissionChangeObserver0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fKq.fKg);
        }

        private void Wwwwwwwwwwwwwwwwwwwww(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
            stripSettingManager$MissionChangeObserver0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fKq));
        }

        private void Wwwwwwwwwwwwwwwwwwwwww(MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer$MapEventListener
        public void Wwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer$MapEventListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer$MapEventListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer$MapEventListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
            if(!this.fKq.mInitialized) {
                return;
            }
            StripSettingManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fKq, v);
            if(v >= 0 && v < this.fKq.fGo.size()) {
                StripEdgePointModel stripEdgePointModel0 = (StripEdgePointModel)this.fKq.fGo.get(v);
                stripEdgePointModel0.setLongitude(dJILatLng0.longitude);
                stripEdgePointModel0.setLatitude(dJILatLng0.latitude);
                this.fKq.fKg.setLatitude(dJILatLng0.latitude);
                this.fKq.fKg.setLongitude(dJILatLng0.longitude);
                -..Lambda.StripSettingManager.1.Uf0iP1DhYDVZuLKI-Llc1fal4lY -$$Lambda$StripSettingManager$1$Uf0iP1DhYDVZuLKI-Llc1fal4lY0 = new -..Lambda.StripSettingManager.1.Uf0iP1DhYDVZuLKI-Llc1fal4lY(this);
                this.fKq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-$$Lambda$StripSettingManager$1$Uf0iP1DhYDVZuLKI-Llc1fal4lY0);
            }
            StripSettingManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fKq, this.fKq.fGo);
            this.fKq.brU();
            if(!this.fKq.brI() && !this.fKq.bqc()) {
                ToastBox.dh(AndUtil.iY(0x7F1111CE));  // string:mapping_no_camera_notice "Please choose a camera"
            }
        }

        @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer$MapEventListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer$MapEventListener
        public void ax(List list0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer$MapEventListener
        public void brF() {
        }

        public static void lambda$4PsFsZUetDjpFecHKcxzd7eWNJg(com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager.1 stripSettingManager$10, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
        }

        public static void lambda$Uf0iP1DhYDVZuLKI-Llc1fal4lY(com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager.1 stripSettingManager$10, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
        }

        public static void lambda$b79RQuZlfSPP9-eKnOrGNzuvwC0(com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager.1 stripSettingManager$10, MissionChangeObserver stripSettingManager$MissionChangeObserver0) {
            stripSettingManager$10.Wwwwwwwwwwwwwwwwwwwww(stripSettingManager$MissionChangeObserver0);
        }

        @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer$MapEventListener
        public void sI(int v) {
        }

        @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer$MapEventListener
        public void se(int v) {
        }
    }

}

