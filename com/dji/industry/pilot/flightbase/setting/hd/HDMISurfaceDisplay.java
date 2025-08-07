package com.dji.industry.pilot.flightbase.setting.hd;

import android.app.Presentation;
import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.SurfaceHolder.Callback;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.PilotApplication;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.domain.event.HDMIDecoderEvent.HDMIDecoderStatus;
import com.dji.industry.pilot.domain.event.HDMIDecoderEvent;
import com.dji.industry.pilot.domain.model.SystemHDMIMode;
import com.dji.industry.pilot.flightbase.flightinfo.FlightInfoContract.Presenter;
import com.dji.industry.pilot.flightbase.flightinfo.FlightInfoContract.View;
import com.dji.industry.pilot.flightbase.flightinfo.FlightInfoModule;
import com.dji.industry.pilot.flightbase.livevideo.LiveVideoDisplay;
import com.dji.industry.pilot.flightbase.livevideo.LiveVideoStream;
import com.dji.industry.pilot.utils.UnitUtils;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;
import dji.log.DJILog;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.media.DJIVideoDecoder;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import io.reactivex.ObservableEmitter;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.text.DecimalFormat;
import java.util.concurrent.TimeUnit;

public class HDMISurfaceDisplay extends Presentation implements SurfaceHolder.Callback, KeyView, View, LiveVideoDisplay {
    private static final String TAG;
    private DJIKey dFi;
    private static final String dXZ;
    private static final String dYa;
    private ProductKey dYb;
    private SurfaceView dYc;
    private SurfaceView dYd;
    private SystemHDMIMode dYe;
    private long dYf;
    private LinearLayout dYg;
    private LinearLayout dYh;
    private boolean dYi;
    private DJIVideoDecoder dYj;
    private DJIVideoDecoder dYk;
    private Disposable dYl;
    private Disposable dYm;
    private Disposable dYn;
    private volatile android.view.View dYo;
    private volatile android.view.View dYp;
    private KeyPresenter drg;
    private boolean dtA;
    private String dyA;
    private boolean dyF;
    Presenter dyG;
    private static DecimalFormat dys;
    private float dyt;
    private float dyu;
    private float dyv;
    private String dyz;
    private DJIKey dzJ;
    private CompositeDisposable mCompositeDisposable;
    private float mDistance;
    private TextView mOsdDistance;
    private TextView mOsdHeight;
    private TextView mOsdHs;
    private TextView mOsdVs;
    private ImageView mSpeedDirectionIv;

    static {
    }

    private HDMISurfaceDisplay(Context context0, Display display0) {
    }

    public HDMISurfaceDisplay(Context context0, Display display0, SystemHDMIMode systemHDMIMode0) {
        this(context0, display0);
        this.dYe = systemHDMIMode0;
    }

    private void IIlllllllll(Integer integer0) throws Exception {
    }

    private void Kkkkk(Long long0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.flightinfo.FlightInfoContract$View
    public void Ll(float f) {
    }

    @Override  // com.dji.industry.pilot.flightbase.flightinfo.FlightInfoContract$View
    public void Lll(float f) {
    }

    @Override  // com.dji.industry.pilot.flightbase.flightinfo.FlightInfoContract$View
    public void Llll(float f) {
        if(this.mDistance == f && !this.dyF) {
            return;
        }
        this.mDistance = f;
        if((AndUtil.QQOOOO(f)) && (this.dYi)) {
            this.mOsdDistance.setText((this.dtA ? UnitUtils.Wwwwwwwwwwwwwwwwwwwwwwww(f, 0) : HDMISurfaceDisplay.dys.format(((double)f))) + this.dyz);
            return;
        }
        this.mOsdDistance.setText("N/A");
    }

    private static void O00(ObservableEmitter observableEmitter0) throws Exception {
        observableEmitter0.onNext(Integer.valueOf(SharedPreferencesUtil.getInt("pref_key_system_hdmi_decoder_status", HDMIDecoderStatus.ONLY_MASTER.getValue(), false)));
        observableEmitter0.onComplete();
    }

    @Override  // com.dji.industry.pilot.flightbase.flightinfo.FlightInfoContract$View
    public void Uuuuuuuuuuuu(float f) {
    }

    private static void Wwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SurfaceView surfaceView0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SurfaceView surfaceView0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SurfaceView surfaceView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SurfaceView surfaceView0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream liveVideoStream0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SystemHDMIMode systemHDMIMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SurfaceView surfaceView0) {
    }

    private void aFK() {
    }

    private void aFL() {
        Disposable disposable0 = Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.HDMISurfaceDisplay.5EyZ7rQLkhfEPVqTHLsSxZpDb3U.INSTANCE).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL()).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).subscribe(new -..Lambda.HDMISurfaceDisplay.IvDfy1K6FL5hpiSJ7VIk7fKtOXY(this));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private void aFM() {
    }

    private void aFN() {
    }

    private void aFO() {
    }

    private void aFP() {
    }

    private void aFQ() {
        DJIVideoDecoder dJIVideoDecoder0 = this.dYk;
        if(dJIVideoDecoder0 != null) {
            dJIVideoDecoder0.setAsyncRenderSurface("cam_slave_display", null, 0, 0, 0);
            this.dYk = null;
            this.dYp = null;
            DJILog.d("HDMISurfaceDisplay", "destroyed sec decoder", new Object[0]);
        }
    }

    private void aFR() {
        DJIVideoDecoder dJIVideoDecoder0 = this.dYj;
        if(dJIVideoDecoder0 != null) {
            dJIVideoDecoder0.setAsyncRenderSurface("cam_master_display", null, 0, 0, 0);
            this.dYj = null;
            this.dYo = null;
            DJILog.d("HDMISurfaceDisplay", "destroyed main decoder", new Object[0]);
        }
    }

    private void atD() {
        int v = UnitUtils.bOR();
        String[] arr_s = this.getResources().getStringArray(0x7F03004E);  // array:len_units_array
        String[] arr_s1 = this.getResources().getStringArray(0x7F03009E);  // array:speed_units_array
        if(v == 0) {
            this.dyz = arr_s[0];
            this.dtA = true;
        }
        else {
            this.dyz = arr_s[2];
            this.dtA = false;
        }
        this.dyA = arr_s1[v];
    }

    @Override  // android.app.Dialog
    public void dismiss() {
        try {
            super.dismiss();
        }
        catch(IllegalArgumentException unused_ex) {
        }
    }

    private void getDecoderSetting() {
    }

    private void initView() {
    }

    private void initializeInjector() {
        PilotApplication pilotApplication0 = (PilotApplication)this.getContext().getApplicationContext();
        DaggerHDMISurfaceDisplayComponent.aFD().Wwwwwwwww(pilotApplication0.getAppComponent()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FlightInfoModule(this)).aFE().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    public static void lambda$18yazCsD-uXUjzEWe0RGWOGeeog(HDMISurfaceDisplay hDMISurfaceDisplay0) {
        hDMISurfaceDisplay0.aFR();
    }

    public static void lambda$4ayBBH3nO3hRNQPUvpO6Qj0r19w(HDMISurfaceDisplay hDMISurfaceDisplay0, SurfaceView surfaceView0) {
    }

    public static void lambda$5EyZ7rQLkhfEPVqTHLsSxZpDb3U(SingleEmitter singleEmitter0) {
    }

    public static void lambda$GokgB9eB4JHBxdwM9g0Np4XgdrE(HDMISurfaceDisplay hDMISurfaceDisplay0, SurfaceView surfaceView0) {
    }

    public static void lambda$IvDfy1K6FL5hpiSJ7VIk7fKtOXY(HDMISurfaceDisplay hDMISurfaceDisplay0, Long long0) {
    }

    public static void lambda$JLFBhvCVHVPJqu9krImZepff9Wk(ObservableEmitter observableEmitter0) {
    }

    public static void lambda$Tls_TnnCvLZSk8oYYYaU_7oXVH0(HDMISurfaceDisplay hDMISurfaceDisplay0) {
        hDMISurfaceDisplay0.aFQ();
    }

    public static void lambda$qK7lDSdFuknQFjrYLHLRoTL4Gq4(HDMISurfaceDisplay hDMISurfaceDisplay0) {
    }

    public static void lambda$r5Po7sdmEMbRVPrq2qMuXo1RKRc(HDMISurfaceDisplay hDMISurfaceDisplay0, Integer integer0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    public void onEventChangeDecoderSetting(HDMIDecoderEvent hDMIDecoderEvent0) {
    }

    public void onEventChangeOSDPadding(Long long0) {
    }

    @Subscribe(tags = {@Tag("decoder_create_ready")}, thread = EventThread.MAIN_THREAD)
    public void onEventDecoderReady(VideoStreamSource usbAccessoryService$VideoStreamSource0) {
        int v = 1;
        if(usbAccessoryService$VideoStreamSource0 == VideoStreamSource.Camera) {
            DJIVideoDecoder dJIVideoDecoder0 = ServiceManager.getInstance().dpM();
            if(dJIVideoDecoder0 == null || dJIVideoDecoder0 == this.dYj) {
                v = 0;
            }
        }
        else if(usbAccessoryService$VideoStreamSource0 == VideoStreamSource.Fpv) {
            DJIVideoDecoder dJIVideoDecoder1 = ServiceManager.getInstance().dpN();
            if(dJIVideoDecoder1 == null || dJIVideoDecoder1 == this.dYk) {
                v = 0;
            }
        }
        else {
            v = 0;
        }
        if(v != 0) {
            if(this.dYl != null && !this.dYl.isDisposed()) {
                this.dYl.dispose();
            }
            this.dYl = AndroidSchedulers.eiu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.HDMISurfaceDisplay.qK7lDSdFuknQFjrYLHLRoTL4Gq4(this), 1000L, TimeUnit.MILLISECONDS);
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dYl);
        }
    }

    public void onEventUnitChanged(Integer integer0) {
    }

    @Override  // android.app.Presentation
    protected void onStop() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoDisplay
    public void showLiveVideo(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder0, int v, int v1, int v2) {
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder0) {
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dYb)) {
            if(!((Boolean)object0).booleanValue()) {
                this.aFM();
                this.aFN();
                return;
            }
        }
        else if(dJIKey0.equals(this.dzJ)) {
            this.dyF = true;
            this.Llll(this.mDistance);
            this.Lll(this.dyt);
            this.Ll(this.dyu);
            this.Uuuuuuuuuuuu(this.dyv);
            this.dyF = false;
        }
    }

    class com.dji.industry.pilot.flightbase.setting.hd.HDMISurfaceDisplay.1 {
        static final int[] dYq;

        static {
        }
    }

}

