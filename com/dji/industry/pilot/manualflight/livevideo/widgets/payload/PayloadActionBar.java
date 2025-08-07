package com.dji.industry.pilot.manualflight.livevideo.widgets.payload;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.dji.industry.pandora.media.MediaFetcher;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.PayloadRepository;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PayloadActionBar extends LinearLayout implements KeyView {
    private CompositeDisposable cCd;
    MediaFetcher cRw;
    PayloadRepository dDW;
    private KeyPresenter drg;
    private Presenter eWD;
    private static final int fmb;
    private static final int fmc;
    private Map fmd;
    private boolean fme;
    private DJIKey fmf;
    private DJIKey fmg;
    private DJIKey fmh;
    LinearLayout mPayLoadLayout;

    public PayloadActionBar(Context context0) {
    }

    public PayloadActionBar(Context context0, AttributeSet attributeSet0) {
    }

    public PayloadActionBar(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.fmd = new HashMap();
        this.fme = true;
        this.init();
    }

    private void ajs() {
    }

    private void atQ() {
    }

    private void bjb() {
    }

    private void init() {
    }

    private void initListener() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.payload.PayloadActionBar.1 implements Consumer {
            final PayloadActionBar fmi;

            com.dji.industry.pilot.manualflight.livevideo.widgets.payload.PayloadActionBar.1(PayloadActionBar payloadActionBar0) {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    public static void lambda$tDOD2JFi56fPIJvVjz-gPQtzayU(PayloadActionBar payloadActionBar0, List list0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void r(List list0) {
    }

    private boolean re(int v) {
        return v >= 1 && v <= 5;
    }

    private void s(List list0) throws Exception {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.payload.PayloadActionBar.2 {
        static final int[] fmj;

        static {
        }
    }

}

