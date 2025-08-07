package com.dji.industry.pilot.flightbase.setting.hd.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.domain.event.HDMIDecoderEvent.HDMIDecoderStatus;
import com.dji.industry.pilot.domain.event.HDMIDecoderEvent;
import com.hwangjr.rxbus.RxBus;
import dji.keysdk.AirLinkKey;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class SystemHDMIDecoderSettingSpinner extends SpinnerCell implements OnItemSelectedListener, KeyView {
    private static final String TAG;
    private DJIKey dFi;
    private ProductKey dYb;
    private KeyPresenter drg;
    private List eaA;
    private final int eaB;
    private boolean eaC;
    private CompositeDisposable mCompositeDisposable;

    static {
    }

    public SystemHDMIDecoderSettingSpinner(Context context0) {
    }

    public SystemHDMIDecoderSettingSpinner(Context context0, AttributeSet attributeSet0) {
    }

    public SystemHDMIDecoderSettingSpinner(Context context0, AttributeSet attributeSet0, int v) {
    }

    public SystemHDMIDecoderSettingSpinner(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void IIlllllllll(Integer integer0) throws Exception {
    }

    private static void O00(ObservableEmitter observableEmitter0) throws Exception {
        observableEmitter0.onNext(Integer.valueOf(SharedPreferencesUtil.getInt("pref_key_system_hdmi_decoder_status", HDMIDecoderStatus.ONLY_MASTER.getValue(), false)));
        observableEmitter0.onComplete();
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, ObservableEmitter observableEmitter0) throws Exception {
        SharedPreferencesUtil.putInt("pref_key_system_hdmi_decoder_status", v, false);
        observableEmitter0.onNext(Integer.valueOf(v));
        observableEmitter0.onComplete();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Integer integer0) throws Exception {
        this.iL(integer0.intValue());
        HDMIDecoderEvent hDMIDecoderEvent0 = new HDMIDecoderEvent();
        hDMIDecoderEvent0.setStatus(v);
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("event_hdmi_display_decoder_status", hDMIDecoderEvent0);
    }

    private void aFK() {
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dFi = AirLinkKey.createOcuSyncLinkKey("SdrVideoStreamCameras");
        this.dYb = ProductKey.create("Connection");
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dFi);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dYb);
    }

    public void aGB() {
        this.setVisibility((this.eaA.size() <= 2 ? 8 : 0));
    }

    private void getDecoderSetting() {
        Disposable disposable0 = Observable.create(-..Lambda.SystemHDMIDecoderSettingSpinner.65LsueAT9tzgsM0oAo99cfY_tr0.INSTANCE).subscribeOn(Schedulers.ekL()).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.SystemHDMIDecoderSettingSpinner.Zhk44A_BdBlES_uQFqQZv0CZ-A4(this));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private void init() {
    }

    public static void lambda$5fJOvXV-z-7-H-Y2POmN3TM_7AI(SystemHDMIDecoderSettingSpinner systemHDMIDecoderSettingSpinner0, int v, Integer integer0) {
    }

    public static void lambda$65LsueAT9tzgsM0oAo99cfY_tr0(ObservableEmitter observableEmitter0) {
        SystemHDMIDecoderSettingSpinner.O00(observableEmitter0);
    }

    public static void lambda$8nNECh1gB8m7do-wuq8XPrAfB3k(int v, ObservableEmitter observableEmitter0) {
    }

    private int oJ(int v) {
        switch(com.dji.industry.pilot.flightbase.setting.hd.items.SystemHDMIDecoderSettingSpinner.1.dYq[HDMIDecoderStatus.find(v).ordinal()]) {
            case 2: {
                return 1;
            }
            case 3: {
                return 2;
            }
            case 4: {
                return 3;
            }
            default: {
                return 0;
            }
        }
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStart();
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    private void setDecoderSetting(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.setting.hd.items.SystemHDMIDecoderSettingSpinner.1 {
        static final int[] dYq;

        static {
        }
    }

}

