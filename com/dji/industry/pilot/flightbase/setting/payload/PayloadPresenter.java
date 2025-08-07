package com.dji.industry.pilot.flightbase.setting.payload;

import android.content.Context;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import com.dji.industry.pilot.utils.RxBusUtil;
import dji.common.payload.PayloadTextParam;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;

public class PayloadPresenter implements Presenter {
    private static final String TAG;
    private CompositeDisposable cCd;
    private View egX;
    PayloadDataRepository egY;
    private Context mContext;

    public PayloadPresenter(Context context0, View payloadContract$View0) {
    }

    private static void IIllllll(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.payload.PayloadContract$Presenter
    public Observable Kkkkkkkkkkkkkkkkk(byte[] arr_b) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadTextParam payloadTextParam0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.payload.PayloadContract$Presenter
    public Observable aID() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.payload.PayloadContract$Presenter
    public Observable aIE() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.payload.PayloadContract$Presenter
    public Observable afT() {
    }

    public static void lambda$66LZMqkSfKePwKV1CaqN319tRSw(Throwable throwable0) {
    }

    public static void lambda$tAveM7MNdvOZLCYbZxEj7YX9yAs(PayloadPresenter payloadPresenter0, PayloadTextParam payloadTextParam0) {
    }

    public void onEventClosePayLoadInfoWidget(Boolean boolean0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
        RxBusUtil.unregister(this);
        this.cCd.clear();
    }
}

