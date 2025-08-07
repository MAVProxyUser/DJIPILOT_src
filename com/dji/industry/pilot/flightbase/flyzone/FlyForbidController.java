package com.dji.industry.pilot.flightbase.flyzone;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.location.Location;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.PilotApplication;
import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.Diagnostics.Action;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.flightbase.flyzone.dialogs.NfzAlertDialog;
import com.dji.industry.pilot.flightbase.flyzone.events.NfzUIEvent.NfzUIEventAction;
import com.dji.industry.pilot.flightbase.flyzone.events.NfzUIEvent;
import com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog.OnClickListener;
import com.dji.industry.pilot.injection.components.DaggerObjectComponent;
import com.dji.industry.pilot.nfz.NfzUtils;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.hwangjr.rxbus.RxBus;
import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.common.flightcontroller.flyzone.FlyZoneCategory;
import dji.common.flightcontroller.flyzone.FlyZoneInformation;
import dji.common.flightcontroller.flyzone.FlyZoneState;
import dji.internal.flyzone.CountDownLandingModel;
import dji.internal.flyzone.FlyZoneTipsModel.TipsType;
import dji.internal.flyzone.FlyZoneTipsModel;
import dji.internal.flyzone.FlyZoneWarningModel;
import dji.keysdk.DJIKey;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class FlyForbidController {
    private static final String TAG;
    RemoteControllerInteractor dsQ;
    FlyZoneRepository dtk;
    private static FlyForbidController dzA;
    FlightControllerInteractor dzB;
    KeyManagerDataRepository dzC;
    private FlyZoneWarningModel dzD;
    private ArrayList dzE;
    private List dzF;
    private Location2D dzG;
    private Disposable dzH;
    private boolean dzI;
    private DJIKey dzJ;
    private boolean dzK;
    public static final long dzL;
    private Disposable dzM;
    private Disposable dzN;
    private boolean dzO;
    private SimpleDialog dzP;
    private int dzQ;
    SimpleDialog dzR;
    private CompositeDisposable mCompositeDisposable;
    private WeakReference mContext;

    private void Illlllllllllllllllll(Boolean boolean0) throws Exception {
        this.dzK = boolean0.booleanValue();
        if((this.dzK) && !GlobalParamsManager.getInstance().bNF() && (MultiRcManager.getInstance().Gz())) {
            this.atW();
        }
    }

    private void Illllllllllllllllllll(Boolean boolean0) throws Exception {
    }

    private static void Kkkkkkkkkkkkkkkkkkkkkkkkk(Throwable throwable0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(Throwable throwable0) throws Exception {
    }

    private void Llllllll(List list0) throws Exception {
    }

    private void Lllllllll(List list0) throws Exception {
    }

    private static SingleSource Llllllllll(List list0) throws Exception {
    }

    private void Lllllllllll(List list0) throws Exception {
    }

    private void Llllllllllll(List list0) throws Exception {
        if(list0.size() > 0) {
            NfzAlertDialog.Kkkkkkkkkkkkkkkkkkkkkk(((Context)this.mContext.get()), AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F1106FA, new Object[]{list0.size(), NfzUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(((Context)this.mContext.get()), list0)}));  // string:flight_frb_new_around_to_open_license "There are%1$d Authorization Zone(s) 
                                                                                                                                                                                                                                                 // nearby that you are permitted to enter. \nAuthorization Zone type: %2$s.\nTo continue 
                                                                                                                                                                                                                                                 // your flight, please select:"
        }
    }

    private void O0000000(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void O00000000(ObservableEmitter observableEmitter0) throws Exception {
    }

    private List Ooo(List list0) throws Exception {
        this.dzF = list0;
        return list0;
    }

    private static ArrayList Oooo(List list0) throws Exception {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            FlyZoneInformation flyZoneInformation0 = (FlyZoneInformation)object0;
            if(flyZoneInformation0.getCategory() != FlyZoneCategory.AUTHORIZATION || (arrayList0.contains(Integer.valueOf(flyZoneInformation0.getFlyZoneID())))) {
                continue;
            }
            arrayList0.add(Integer.valueOf(flyZoneInformation0.getFlyZoneID()));
        }
        return arrayList0;
    }

    private FlyZoneInformation Ooooo(List list0) {
    }

    public static String Oooooooo(Context context0) {
        return NfzUtils.Oooooooo(context0);
    }

    private static void Www(Throwable throwable0) throws Exception {
    }

    private static void Wwww(Throwable throwable0) throws Exception {
        LogUtil.e(throwable0.toString(), new Object[0]);
    }

    private void Wwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) throws Exception {
    }

    private ArrayList Wwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) throws Exception {
        this.dzE = arrayList0;
        return arrayList0;
    }

    private static List Wwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) throws Exception {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private CustomUnlockZone Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CountDownLandingModel countDownLandingModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneTipsModel flyZoneTipsModel0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyZoneTipsModel0);
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, ArrayList arrayList0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation flyZoneInformation0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CountDownLandingModel countDownLandingModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneTipsModel flyZoneTipsModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneWarningModel flyZoneWarningModel0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneState flyZoneState0) throws Exception {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, ArrayList arrayList0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Action diagnostics$Action0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, ArrayList arrayList0) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone customUnlockZone0) {

        class com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.1 implements OnClickListener {
            final CustomUnlockZone dzS;
            final FlyForbidController dzT;

            com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.1(FlyForbidController flyForbidController0, CustomUnlockZone customUnlockZone0) {
            }

            @Override  // com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog$OnClickListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
            }

            @Override  // com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog$OnClickListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0, Boolean boolean0) throws Exception {
                RxBus.aWN().post(new NfzUIEvent(NfzUIEventAction.ACTION_UPDATE_FLY_ZONES_ON_MAP));
                ToastBox.iT(0x7F11153A);  // string:nfz_set_success_content "Unlocking successful!"
                dialog0.dismiss();
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0, Throwable throwable0) throws Exception {
            }

            public static void lambda$07HovkBK-xanFoepVcm42ThuX1s(Dialog dialog0, Throwable throwable0) {
            }

            public static void lambda$UwgAlfOeCaLHnEvvmLJ3-KJRB0c(Dialog dialog0, Boolean boolean0) {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dialog0, boolean0);
            }
        }

    }

    private Observable afl() {
    }

    public void aft() {
    }

    private Observable afy() {
    }

    private static FlyZoneInformation ap(Object object0) throws Exception {
    }

    void atQ() {
        DaggerObjectComponent.aVx().Kkkk(((PilotApplication)Pandora.getContext().getApplicationContext()).getAppComponent()).aVC().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    private void atR() {
    }

    private void atS() {
        if(this.dzH != null && !this.dzH.isDisposed()) {
            this.dzH.dispose();
        }
        this.dzH = this.dtk.afl().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.FlyForbidController.9GyomfLbp2fndrygzaivVlBOGbw(this));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dzH);
    }

    private void atT() {
        if(this.dzG != null && !GlobalParamsManager.getInstance().bNF()) {
            if(this.dzM != null && !this.dzM.isDisposed()) {
                this.dzM.dispose();
            }
            if(this.dzN != null && !this.dzN.isDisposed()) {
                this.dzN.dispose();
            }
            this.dzN = this.dtk.afz().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.FlyForbidController.xTQ1x4ucN78iw18CFizqu2ecYgY(this), new -..Lambda.FlyForbidController.Z03Rn71dAac-Jv86nzCnCuKpkWg(this));
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dzN);
        }
    }

    private void atU() {
    }

    private Single atV() {
    }

    private void atW() {
    }

    private Observable atX() {
    }

    private Single atY() {
    }

    public Observable atZ() {
        return Observable.create(new -..Lambda.FlyForbidController.MC-SHEcVQra4-erlP01LuAyyNN4(this)).flatMap(new -..Lambda.FlyForbidController.xcwAPmoupM06JV4cl3Kjord28s4(this)).map(-..Lambda.FlyForbidController.FJIzP3a2s_0VLl9TEEdrymXv2Xw.INSTANCE).flatMap(new -..Lambda.FlyForbidController.XIKJoZgiSc2B3k6ROMRQF0Yhtl4(this)).onErrorReturnItem(Boolean.valueOf(false));
    }

    public Observable aua() {
        return this.dtk.afs();
    }

    private FlyZoneInformation aub() {
    }

    private void auc() {
    }

    private float getDistance(double f, double f1, double f2, double f3) {
        float[] arr_f = new float[1];
        Location.distanceBetween(f, f1, f2, f3, arr_f);
        return arr_f[0];
    }

    public static FlyForbidController getInstance(Context context0) {
    }

    public static void lambda$1KIE9DlhuzkW7mdAHXMlkYXUHPk(FlyForbidController flyForbidController0, List list0) {
    }

    public static void lambda$4oVXlvlP4AuPQUT77YQuOkqBbxU(FlyForbidController flyForbidController0, CountDownLandingModel countDownLandingModel0) {
    }

    public static void lambda$5y155wGSWRkzig9p_71-Hxhvh1s(Throwable throwable0) {
        FlyForbidController.Kkkkkkkkkkkkkkkkkkkkkkkkk(throwable0);
    }

    public static void lambda$6arOQgjuW-rmKkbzFlumrTdJZQY(FlyForbidController flyForbidController0, FlyZoneInformation flyZoneInformation0) {
    }

    public static void lambda$6pRS-JlPAMpcW1gnTPZv1IcN1rA(FlyForbidController flyForbidController0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        flyForbidController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(materialDialog0, dialogAction0);
    }

    public static void lambda$7QI3ahiizLKCEdWZS7OHqkFvhAc(ObservableEmitter observableEmitter0, ArrayList arrayList0) {
    }

    public static void lambda$9GyomfLbp2fndrygzaivVlBOGbw(FlyForbidController flyForbidController0, ArrayList arrayList0) {
    }

    public static void lambda$A93XreW3ttjJ4nVKWFNy_wfme68(FlyForbidController flyForbidController0, Boolean boolean0) {
    }

    public static ArrayList lambda$FJIzP3a2s_0VLl9TEEdrymXv2Xw(List list0) {
    }

    public static void lambda$Ht93_u_oc_viyBsxzrbDlxn2wDQ(FlyForbidController flyForbidController0, List list0) {
    }

    public static void lambda$I6FEqdUdcYaaoVEIwJ3bD2Xo1CE(FlyForbidController flyForbidController0, Location2D location2D0) {
        flyForbidController0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(location2D0);
    }

    public static void lambda$MC-SHEcVQra4-erlP01LuAyyNN4(FlyForbidController flyForbidController0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$NAdUuQcxMU_eXgun7htSjOZLJkA(FlyForbidController flyForbidController0, FlyZoneTipsModel flyZoneTipsModel0) {
    }

    public static void lambda$Ruw_S0twieUGB__L7KHJS2PcJtY(FlyForbidController flyForbidController0, FlyZoneWarningModel flyZoneWarningModel0) {
    }

    public static void lambda$TGTQnvCMOmpZzcyLABWbsgPPM58(FlyForbidController flyForbidController0, List list0) {
    }

    public static void lambda$W8QNRFpJz45OcerbMqzTJ0yLR9A(FlyForbidController flyForbidController0, Boolean boolean0) {
    }

    public static void lambda$WmOPugO72jNujI9v7l7k9D7c5S8(Throwable throwable0) {
    }

    public static List lambda$WoTOWrp0Y2-jQ4ftC2c13y8GqyM(ArrayList arrayList0) {
    }

    public static ObservableSource lambda$XIKJoZgiSc2B3k6ROMRQF0Yhtl4(FlyForbidController flyForbidController0, ArrayList arrayList0) {
    }

    public static FlyZoneInformation lambda$aWTvqMkg4Tv2Fa_k9HTz1KYyLGs(Object object0) {
        return (FlyZoneInformation)object0;
    }

    public static void lambda$b2PQHdy9gfz2eER7_Lk0gxcv9Hc(Throwable throwable0) {
    }

    public static SingleSource lambda$bunQjsiih-h3g7KjI7o2_XS3S4A(List list0) {
    }

    public static ArrayList lambda$dg_aXodwWSl4Y6FPy2BP3sTvBm0(FlyForbidController flyForbidController0, ArrayList arrayList0) {
    }

    public static void lambda$eb5w18UxC3sct-4k2AaYYmKYT04(FlyForbidController flyForbidController0, DialogInterface dialogInterface0) {
    }

    public static List lambda$iCsQZHWaHAt8dRjDGblDRMh_6So(FlyForbidController flyForbidController0, List list0) {
    }

    public static void lambda$mD0jTDCDnLJh4HD8jVYXrkhQDzk(FlyForbidController flyForbidController0, DialogInterface dialogInterface0) {
    }

    public static Boolean lambda$nPRzESqdX2ZXnGS-rkSiBcm9x4Q(FlyForbidController flyForbidController0, List list0, ArrayList arrayList0) {
    }

    public static void lambda$n_edo8zCGe8hYYxtA3gsronR59k(FlyForbidController flyForbidController0, ObservableEmitter observableEmitter0) {
    }

    public static Boolean lambda$okBqErPWl1NgxRLymIXYg8NicCk(FlyForbidController flyForbidController0, List list0, ArrayList arrayList0) {
    }

    public static void lambda$xTQ1x4ucN78iw18CFizqu2ecYgY(FlyForbidController flyForbidController0, List list0) {
    }

    public static ObservableSource lambda$xcwAPmoupM06JV4cl3Kjord28s4(FlyForbidController flyForbidController0, FlyZoneState flyZoneState0) {
        return flyForbidController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyZoneState0);
    }

    public void start() {
    }

    public void stop() {
    }

    class com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2 {
        static final int[] dzU;
        static final int[] dzV;

        static {
            com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzV = new int[TipsType.values().length];
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzV[TipsType.COLLISION_WITH_SPECIAL_UNLOCK_AREA.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzV[TipsType.COLLISION_WITH_GO_HOME_MODE.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzV[TipsType.COLLISION_WITH_AUTH_AREA_WITHOUT_LICENSE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzV[TipsType.COLLISION_WITH_LIMIT_HEIGHT_AREA.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzV[TipsType.COLLISION_WITH_LIMIT_AREA.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzV[TipsType.TAKE_OFF_UNDER_WARNING_AREA.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzV[TipsType.TAKE_OFF_UNDER_LIMIT_HEIGHT_AREA.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzV[TipsType.TAKE_OFF_WITH_LIMIT_HEIGHT_WITHOUT_GPS.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzU = new int[FlyZoneState.values().length];
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzU[FlyZoneState.IN_ENHANCE_WARNING_ZONE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzU[FlyZoneState.NEAR_RESTRICTED_ZONE.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzU[FlyZoneState.NEAR_HEIGHT_LIMITED_ZONE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzU[FlyZoneState.NEAR_MULTIPLE_TYPE_FLY_ZONE.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzU[FlyZoneState.NEAR_AUTHORIZED_ZONE.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzU[FlyZoneState.NEAR_AUTHORIZED_ZONE_WITH_LICENSE.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzU[FlyZoneState.IN_RESTRICTED_ZONE.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzU[FlyZoneState.SUSPECTED_IN_RESTRICTED_ZONE.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzU[FlyZoneState.PHONE_IN_RESTRICTED_ZONE.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzU[FlyZoneState.SUSPECTED_IN_AUTHORIZED_ZONE.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzU[FlyZoneState.IN_AUTHORIZED_ZONE.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.FlyForbidController.2.dzU[FlyZoneState.IN_AUTHORIZED_ZONE_WITH_LICENSE.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

