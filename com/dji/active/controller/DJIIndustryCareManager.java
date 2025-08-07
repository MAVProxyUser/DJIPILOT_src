package com.dji.active.controller;

import android.content.Context;
import android.text.TextUtils;
import com.dji.active.ActivateUtils;
import com.dji.active.IActiveInject;
import com.dji.active.model.DJIActiveSnModel.DJISnModel;
import com.dji.active.model.DJIIndustryCareModel;
import dji.midware.MidWare;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.util.DJIEventBusUtil;
import dji.publics.DJIObject.DJIPublicObject.CameraSnGetted;
import dji.publics.DJIObject.DJIPublicObject.FlycSnGetted;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableEmitter;
import dji.thirdparty.io.reactivex.ObservableOnSubscribe;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request.Builder;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONObject;

public class DJIIndustryCareManager {
    static class Holder {
        static DJIIndustryCareManager bII;

        static {
        }
    }

    private String DEBUG_KEY;
    private static final String TAG;
    private IActiveInject bIp;
    private String bIq;
    private Set bIr;
    private String bIs;
    private Map bIt;
    private OkHttpClient bIu;
    private CompositeDisposable bIv;
    private String bIw;
    private String bIx;
    private String bIy;
    private SimpleDateFormat mSimpleDateFormat;

    static {
    }

    private DJIIndustryCareManager() {
    }

    DJIIndustryCareManager(com.dji.active.controller.DJIIndustryCareManager.1 dJIIndustryCareManager$10) {
    }

    private void HB() {
        if(!DJIEventBusUtil.getDefault().isRegistered(this)) {
            DJIEventBusUtil.getDefault().register(this);
        }
    }

    public void HD() {
        if(ActivateUtils.Illlllllllllll(((Context)MidWare.bOJ.get()))) {
            boolean z = this.HE();
            boolean z1 = this.HF();
            boolean z2 = this.HG();
            if((z) || (z1) || (z2)) {
                this.bIt.clear();
                CompositeDisposable compositeDisposable0 = this.bIv;
                if(compositeDisposable0 != null) {
                    compositeDisposable0.clear();
                }
            }
            if(z) {
                this.Wwwwwwwwwwwwwwww(this.bIq, DeviceType.FLYC.value());
            }
            if(z1) {
                for(Object object0: this.bIr) {
                    this.Wwwwwwwwwwwwwwww(((String)object0), DeviceType.CAMERA.value());
                }
            }
            if(z2) {
                this.Wwwwwwwwwwwwwwww(this.bIs, 26);
            }
        }
    }

    private boolean HE() {
    }

    private boolean HF() {
    }

    private boolean HG() {
        Iterator iterator0 = DJIActiveLauncher.getInstance().GY().entrySet().iterator();
        String s = "";
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(((DJISnModel)map$Entry0.getValue()).deviceType != 26) {
                continue;
            }
            s = ((DJISnModel)map$Entry0.getValue()).sn;
        }
        if(this.bIs != null && (this.bIs.equals(s)) && (this.bIt.containsKey(this.bIs))) {
            return false;
        }
        this.bIs = s;
        return true;
    }

    private String HH() {
    }

    public boolean HI() {
    }

    public String HJ() {
    }

    private Observable Kkkkkkkkkkkkkkkk(String s, String s1) {
        return (TextUtils.isEmpty(s)) || (TextUtils.isEmpty(s1)) ? Observable.error(new Throwable("mainSn or gimbalSn is illegal")) : Observable.create(new ObservableOnSubscribe(s, s1) {
            final DJIIndustryCareManager bIB;
            final String bIC;
            final String bID;

            @Override  // dji.thirdparty.io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.active.controller.DJIIndustryCareManager.5.1 implements Callback {
                    final ObservableEmitter bIF;
                    final com.dji.active.controller.DJIIndustryCareManager.5 bIH;

                    com.dji.active.controller.DJIIndustryCareManager.5.1(com.dji.active.controller.DJIIndustryCareManager.5 dJIIndustryCareManager$50, ObservableEmitter observableEmitter0) {
                    }

                    @Override  // okhttp3.Callback
                    public void onFailure(Call call0, IOException iOException0) {
                    }

                    @Override  // okhttp3.Callback
                    public void onResponse(Call call0, Response response0) throws IOException {
                    }
                }

            }
        });
    }

    private void Wwwwwwwwwwwwwwww(String s, int v) {

        class com.dji.active.controller.DJIIndustryCareManager.1 implements Consumer {
            final int bIA;
            final DJIIndustryCareManager bIB;
            final String bIz;

            com.dji.active.controller.DJIIndustryCareManager.1(DJIIndustryCareManager dJIIndustryCareManager0, String s, int v) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIIndustryCareModel dJIIndustryCareModel0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.active.controller.DJIIndustryCareManager.2 implements Consumer {
            final DJIIndustryCareManager bIB;

            com.dji.active.controller.DJIIndustryCareManager.2(DJIIndustryCareManager dJIIndustryCareManager0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }


        class com.dji.active.controller.DJIIndustryCareManager.3 implements Function {
            final int bIA;
            final DJIIndustryCareManager bIB;
            final String bIz;

            com.dji.active.controller.DJIIndustryCareManager.3(DJIIndustryCareManager dJIIndustryCareManager0, String s, int v) {
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) throws Exception {

                class com.dji.active.controller.DJIIndustryCareManager.3.1 implements Function {
                    final String bIC;
                    final String bID;
                    final com.dji.active.controller.DJIIndustryCareManager.3 bIE;

                    com.dji.active.controller.DJIIndustryCareManager.3.1(com.dji.active.controller.DJIIndustryCareManager.3 dJIIndustryCareManager$30, String s, String s1) {
                    }

                    public DJIIndustryCareModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) throws Exception {
                    }

                    @Override  // dji.thirdparty.io.reactivex.functions.Function
                    public Object apply(Object object0) throws Exception {
                        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((JSONObject)object0));
                    }
                }

            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.active.controller.DJIIndustryCareManager.4 implements ObservableOnSubscribe {
            final int bIA;
            final DJIIndustryCareManager bIB;
            final String bIz;

            com.dji.active.controller.DJIIndustryCareManager.4(DJIIndustryCareManager dJIIndustryCareManager0, String s, int v) {
            }

            @Override  // dji.thirdparty.io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                Request request0 = new Builder().url("https://djigo-hk.djiservice.org/api/v1/djicare/sn_product_center/query?sn=" + this.bIz).get().build();
                this.bIB.bIu.newCall(request0).enqueue(new Callback(observableEmitter0) {
                    final ObservableEmitter bIF;
                    final com.dji.active.controller.DJIIndustryCareManager.4 bIG;

                    @Override  // okhttp3.Callback
                    public void onFailure(Call call0, IOException iOException0) {
                    }

                    @Override  // okhttp3.Callback
                    public void onResponse(Call call0, Response response0) throws IOException {
                    }
                });
            }
        }

    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) throws Exception {
    }

    static SimpleDateFormat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIIndustryCareManager dJIIndustryCareManager0) {
        return dJIIndustryCareManager0.mSimpleDateFormat;
    }

    static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIIndustryCareManager dJIIndustryCareManager0, String s, String s1) {
    }

    static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIIndustryCareManager dJIIndustryCareManager0) {
    }

    static String access$200() {
    }

    public static DJIIndustryCareManager getInstance() {
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    public void onEvent3MainThread(CameraSnGetted dJIPublicObject$CameraSnGetted0) {
    }

    public void onEvent3MainThread(FlycSnGetted dJIPublicObject$FlycSnGetted0) {
    }
}

