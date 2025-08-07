package com.dji.industry.pilot.missionflight.library;

import androidx.collection.ArrayMap;
import androidx.lifecycle.LifecycleOwner;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.data.model.DroneInfoModel;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.WaypointMissionModel;
import com.dji.industry.pilot.data.model.missionflight.MappingMissionModel;
import com.dji.industry.pilot.data.model.missionflight.StripMissionModel;
import com.dji.industry.pilot.missionflight.mapping.util.MappingUtils;
import com.dji.industry.pilot.missionflight.utils.kml.KMLUtil;
import io.reactivex.CompletableSource;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;

public class MissionLibraryPresenter implements Presenter {
    private static final String TAG;
    private CompositeDisposable cCd;
    MissionFlightInteractor eFM;
    private View fyT;
    private int fyV;
    private int fyW;

    static {
    }

    public MissionLibraryPresenter(View missionLibraryContract$View0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$Presenter
    public void D(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$Presenter
    public void E(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$Presenter
    public void F(List list0) {
        if(!list0.isEmpty()) {
            for(Object object0: list0) {
                MissionInfoModel missionInfoModel0 = (MissionInfoModel)object0;
                if(missionInfoModel0.WM() == MissionType.Waypoint) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwww(missionInfoModel0);
                    continue;
                }
                if(missionInfoModel0.WM() != MissionType.Mapping2D && missionInfoModel0.WM() != MissionType.Mapping3D) {
                    if(missionInfoModel0.WM() != MissionType.Strip) {
                        continue;
                    }
                    this.Wwwwwwwwwwwwwwwwwwwwwwwww(missionInfoModel0);
                    continue;
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwww(missionInfoModel0);
            }
        }
    }

    private void G(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$Presenter
    public void G(int v, int v1) {
    }

    private ObservableSource H(List list0) throws Exception {
    }

    private void I(List list0) throws Exception {
    }

    private void J(List list0) throws Exception {
    }

    private void K(List list0) throws Exception {
    }

    private void L(List list0) throws Exception {
    }

    private void M(List list0) throws Exception {
        this.fyT.B(list0);
    }

    private void N(List list0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, String s) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) throws Exception {
        return this.eFM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionModel0);
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) throws Exception {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1, Boolean boolean2) throws Exception {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, String s) {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, List list0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0, ArrayMap arrayMap0, Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) {
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.eFM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingMissionModel0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.bV_OxP-dzEihqzyygGD-pb9T9GQ(this)));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ArrayMap arrayMap0, MissionInfoModel missionInfoModel0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, List list0) throws Exception {
        return Boolean.valueOf(KMLUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, s, z));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0, ArrayMap arrayMap0, Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ArrayMap arrayMap0, MissionInfoModel missionInfoModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayList arrayList1, String s) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList0, arrayList1, s, true);
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, String s) {
    }

    private WaypointMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0, List list0, WaypointMissionModel waypointMissionModel0) throws Exception {
    }

    private MappingMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0, List list0, MappingMissionModel mappingMissionModel0) throws Exception {
        return MappingUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingMissionModel0, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, missionInfoModel0.getName()));
    }

    private StripMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0, List list0, StripMissionModel stripMissionModel0) throws Exception {
    }

    private static MissionDroneInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0, DroneInfoModel droneInfoModel0) throws Exception {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayMap arrayMap0, MissionType missionType0, String s, ArrayMap arrayMap1) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Single single0) {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, List list0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, ArrayMap arrayMap0, Object object0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0, ArrayMap arrayMap0, Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0, String s) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ArrayMap arrayMap0, MissionInfoModel missionInfoModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayList arrayList1, String s) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList0, arrayList1, s, false);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayList arrayList1, String s, ArrayList arrayList2) throws Exception {
        if(arrayList2.isEmpty()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList0, arrayList1, s, false);
            return;
        }
        this.fyT.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList2, new -..Lambda.MissionLibraryPresenter.iSapMOZf6B2gpGFQTZ7z9ji3d3Y(this, arrayList0, arrayList1, s), new -..Lambda.MissionLibraryPresenter.8WUgt4agORxloKafeC0xmOvSbR4(this, arrayList0, arrayList1, s));
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, ArrayList arrayList0, ArrayList arrayList1, String s, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, String s, boolean z) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    private static void Xx(Throwable throwable0) throws Exception {
    }

    private static void Xxx(Throwable throwable0) throws Exception {
    }

    private void Zzzzzzz(Throwable throwable0) throws Exception {
    }

    private void Zzzzzzzz(Throwable throwable0) throws Exception {
    }

    private static void Zzzzzzzzz(Throwable throwable0) throws Exception {
        LogUtil.d("MissionLibraryPresenter", "OnError --> " + (throwable0 == null ? "null" : throwable0.getMessage()));
    }

    private static void Zzzzzzzzzz(Throwable throwable0) throws Exception {
    }

    private static void Zzzzzzzzzzz(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$Presenter
    public void bme() {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$Presenter
    public void bmf() {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$Presenter
    public void bmg() {
    }

    private SingleTransformer bmk() {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$Presenter
    public void jD(String s) {
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.eFM.Kkkkkkkkkkkkkkkkkkkkkkkkkk(s, this.fyV).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bmk()).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).subscribe(new -..Lambda.MissionLibraryPresenter.dMidcp40vM5MxMVJi5tfYy0qZ8I(this), -..Lambda.MissionLibraryPresenter.VPnaIw0KfDZaTe6WgLh8RFqI2zI.INSTANCE));
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$Presenter
    public void jE(String s) {
    }

    public static void lambda$-E-_6NianPk9pc71HX_S4fSLUxI(Throwable throwable0) {
        MissionLibraryPresenter.Xx(throwable0);
    }

    public static void lambda$0QVzNKSiB1DRxb-w0yasWmsybQo(MissionLibraryPresenter missionLibraryPresenter0, List list0) {
    }

    public static CompletableSource lambda$0koidBKJJdXmnSxDxF3X1MoZs_0(MissionLibraryPresenter missionLibraryPresenter0, MappingMissionModel mappingMissionModel0) {
    }

    public static SingleSource lambda$3Xa6qVSdybg-3tBmiEzsMSyK3F4(MissionLibraryPresenter missionLibraryPresenter0, Single single0) {
    }

    public static StripMissionModel lambda$5mw0hCYFWheWFXb-DmLMGVBDZ7k(MissionLibraryPresenter missionLibraryPresenter0, MissionInfoModel missionInfoModel0, List list0, StripMissionModel stripMissionModel0) {
    }

    public static SingleSource lambda$7LkRAft3nSvQ16kVbM1H4ss3ocE(ArrayMap arrayMap0, MissionType missionType0, String s, ArrayMap arrayMap1) {
    }

    public static void lambda$8WUgt4agORxloKafeC0xmOvSbR4(MissionLibraryPresenter missionLibraryPresenter0, ArrayList arrayList0, ArrayList arrayList1, String s) {
    }

    public static Boolean lambda$HagJgT3mu1ABw3PJtegyoHyvAx4(String s, boolean z, List list0) {
    }

    public static void lambda$Hti7X_QU2jexcTp-4b-E94vChRE(MissionLibraryPresenter missionLibraryPresenter0, List list0) {
        missionLibraryPresenter0.I(list0);
    }

    public static void lambda$M1394wVQaTBpAEpQ99FuE6IdRLw(Throwable throwable0) {
        MissionLibraryPresenter.Zzzzzzzzz(throwable0);
    }

    public static void lambda$NBeJFPP6tL_s9Pw6i5vQIxqmq9c(MissionLibraryPresenter missionLibraryPresenter0, MissionType missionType0, ArrayMap arrayMap0, Object object0) {
    }

    public static WaypointMissionModel lambda$NjTlfozU620N_uZEx4zfi9EQ7gg(MissionLibraryPresenter missionLibraryPresenter0, MissionInfoModel missionInfoModel0, List list0, WaypointMissionModel waypointMissionModel0) {
    }

    public static void lambda$PLhEWA20yaQa6ottjoUYE28P530(Throwable throwable0) {
    }

    public static ObservableSource lambda$Q0k3QpoNqbkdeXuEAOD6GrcUacY(MissionLibraryPresenter missionLibraryPresenter0, List list0) {
        return missionLibraryPresenter0.H(list0);
    }

    public static void lambda$QcdrVdmyyQw2v573aGZ2hKdyNqo(MissionLibraryPresenter missionLibraryPresenter0, MissionInfoModel missionInfoModel0, ArrayMap arrayMap0, Object object0) {
    }

    public static void lambda$Tg2OtZ1eJV6BBhscym5NohOhEvY(MissionLibraryPresenter missionLibraryPresenter0, List list0) {
    }

    public static void lambda$USsN1adnnZ0iVEqLvm6ff6W3B40(MissionLibraryPresenter missionLibraryPresenter0, List list0) {
    }

    public static Boolean lambda$VFPE9rmHOjasjDr-wwf_8tyEC1g(String s, boolean z, List list0) {
    }

    public static void lambda$VPnaIw0KfDZaTe6WgLh8RFqI2zI(Throwable throwable0) {
    }

    public static void lambda$X0jq60kTlf0wtM_jt6ojjOLg26M(MissionLibraryPresenter missionLibraryPresenter0, ArrayList arrayList0, ArrayList arrayList1, String s, ArrayList arrayList2) {
        missionLibraryPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList0, arrayList1, s, arrayList2);
    }

    public static Boolean lambda$ZOGy4M1_BP3IdYGePYtZEEuwaFY(String s, boolean z, List list0) {
    }

    public static void lambda$_IEBIU8lA3pTlFBSyPwZwHdj3Rc(MissionLibraryPresenter missionLibraryPresenter0, Object object0, ArrayMap arrayMap0, MissionInfoModel missionInfoModel0) {
    }

    public static Boolean lambda$aiTP_a6jNsoulC2M14r0fSOqWCM(Boolean boolean0, Boolean boolean1, Boolean boolean2) {
    }

    public static void lambda$c-qYap1AkG2AEMclqNv0zdfkBOw(Throwable throwable0) {
    }

    public static ObservableSource lambda$cTVZuhzGEkM1gO4d4ordUJ-HsY4(MissionLibraryPresenter missionLibraryPresenter0, MissionInfoModel missionInfoModel0) {
    }

    public static void lambda$d-9gtTpqxUQyskY9beUel1wSwFo(MissionLibraryPresenter missionLibraryPresenter0, Object object0, ArrayMap arrayMap0, MissionInfoModel missionInfoModel0) {
    }

    public static void lambda$dMidcp40vM5MxMVJi5tfYy0qZ8I(MissionLibraryPresenter missionLibraryPresenter0, List list0) {
    }

    public static void lambda$iSapMOZf6B2gpGFQTZ7z9ji3d3Y(MissionLibraryPresenter missionLibraryPresenter0, ArrayList arrayList0, ArrayList arrayList1, String s) {
    }

    public static void lambda$jIFlK8ktWHk2mM-xfiE2A4rj_1k(MissionLibraryPresenter missionLibraryPresenter0, MissionInfoModel missionInfoModel0, ArrayMap arrayMap0, Object object0) {
    }

    public static void lambda$nNPvAfSd4GK74hpL9B56B6K6rH0(MissionLibraryPresenter missionLibraryPresenter0, Throwable throwable0) {
    }

    public static void lambda$oW7gtzin1iTbpZgWdtSH3mWd1Cc(MissionLibraryPresenter missionLibraryPresenter0, List list0) {
    }

    public static void lambda$o_F2knBVWXDYBjQYdApOxLcg3Ok(MissionLibraryPresenter missionLibraryPresenter0, MissionInfoModel missionInfoModel0, ArrayMap arrayMap0, Object object0) {
    }

    public static void lambda$qwK4jva6eM9_7X5iEGhLmbxJH7w(MissionLibraryPresenter missionLibraryPresenter0, Throwable throwable0) {
    }

    public static void lambda$rmRSwIOBrAj7RQ0NPYWysj5Lmow(MissionLibraryPresenter missionLibraryPresenter0, MissionInfoModel missionInfoModel0, String s) {
        missionLibraryPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionInfoModel0, s);
    }

    public static MissionDroneInfo lambda$toX0IiYM-j5qdpTMT_d_zwpMLEQ(MissionInfoModel missionInfoModel0, DroneInfoModel droneInfoModel0) {
    }

    public static void lambda$tx330wiD6KXYZa2zY-Iq10hiva4(MissionLibraryPresenter missionLibraryPresenter0, Object object0, ArrayMap arrayMap0, MissionInfoModel missionInfoModel0) {
    }

    public static void lambda$uRiuCaBhCMfgO6d-VwCcSDPX26g(List list0, ArrayList arrayList0, ArrayList arrayList1, String s, SingleEmitter singleEmitter0) {
        MissionLibraryPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, arrayList0, arrayList1, s, singleEmitter0);
    }

    public static CompletableSource lambda$vBfwFStAg4ctx7g_-Z7kwGw0aog(MissionLibraryPresenter missionLibraryPresenter0, StripMissionModel stripMissionModel0) {
    }

    public static CompletableSource lambda$x6NDD7hcMcI0odmayNMGK2bK560(MissionLibraryPresenter missionLibraryPresenter0, WaypointMissionModel waypointMissionModel0) {
        return missionLibraryPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionModel0);
    }

    public static void lambda$zG20DFwg_7-13t-_MdWOK9gyNlE(MissionLibraryPresenter missionLibraryPresenter0, String s, Boolean boolean0) {
    }
}

