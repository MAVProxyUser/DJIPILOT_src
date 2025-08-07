package com.dji.industry.pilot.manualflight.livevideo.widgets.payload;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.dji.industry.pandora.media.FetchCompleteCallback;
import com.dji.industry.pandora.media.MediaFetcher;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.error.DJIError;
import dji.common.payload.PayloadFileInfo;
import dji.common.payload.PayloadWidget.PayloadWidgetType;
import dji.common.payload.PayloadWidget;
import dji.common.payload.PayloadWidgetDownloadListener;
import dji.common.payload.PayloadWidgetJson.IconFileSet;
import dji.common.payload.PayloadWidgetJson.Item;
import dji.keysdk.DJIKey;
import dji.sdk.payload.Payload;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;

public class PayloadSwitcher extends LinearLayout implements CompoundButton.OnCheckedChangeListener, KeyView {
    public interface OnCheckedChangedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadSwitcher arg1, boolean arg2);
    }

    private MediaFetcher cRw;
    protected ToggleButton cqh;
    private KeyPresenter drg;
    private File fmA;
    private File fmB;
    private boolean fmC;
    private int fmD;
    private boolean fmE;
    private byte[] fmF;
    private byte[] fmG;
    private DJIKey fmo;
    private PayloadWidget fmp;
    private static final String fmr;
    protected LinearLayout fms;
    private Payload fmu;
    private Bitmap[] fmv;
    private PayloadFileInfo[] fmw;
    private IconFileSet fmx;
    private Item fmy;
    private OnCheckedChangedListener fmz;
    private CompositeDisposable mCompositeDisposable;
    protected TextView mTitle;

    public PayloadSwitcher(Context context0) {
        this(context0, null);
    }

    public PayloadSwitcher(Context context0, AttributeSet attributeSet0) {
    }

    public PayloadSwitcher(Context context0, AttributeSet attributeSet0, int v) {
    }

    public PayloadSwitcher(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void IN() {
    }

    private void Wwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, MotionEvent motionEvent0) {
    }

    static PayloadWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadSwitcher payloadSwitcher0) {
    }

    static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadSwitcher payloadSwitcher0) {
        return payloadSwitcher0.fmB;
    }

    static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadSwitcher payloadSwitcher0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadFileInfo payloadFileInfo0) {
        this.cRw.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.PayloadSwitcher.rpofRuKBETtM4xHMBP3dHgzrcoc(this, payloadFileInfo0));
    }

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadSwitcher payloadSwitcher0, byte[] arr_b) {
    }

    static Bitmap[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadSwitcher payloadSwitcher0) {
    }

    public StateListDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, Drawable drawable1) {
    }

    static IconFileSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadSwitcher payloadSwitcher0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadSwitcher payloadSwitcher0, PayloadWidget payloadWidget0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadFileInfo payloadFileInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadFileInfo payloadFileInfo0, FetchCompleteCallback fetchCompleteCallback0) {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.payload.PayloadSwitcher.1 implements PayloadWidgetDownloadListener {
            final FetchCompleteCallback cRz;
            final PayloadFileInfo fmH;
            final PayloadSwitcher fmI;

            com.dji.industry.pilot.manualflight.livevideo.widgets.payload.PayloadSwitcher.1(FetchCompleteCallback fetchCompleteCallback0, PayloadFileInfo payloadFileInfo0) {
                PayloadSwitcher.this = payloadSwitcher0;
                this.cRz = fetchCompleteCallback0;
                this.fmH = payloadFileInfo0;
                super();
            }

            private void bjf() {
            }

            public static void lambda$nWw-L2RKUUpvYCQ8dJ7BoqpiPsk(com.dji.industry.pilot.manualflight.livevideo.widgets.payload.PayloadSwitcher.1 payloadSwitcher$10) {
            }

            @Override  // dji.common.payload.PayloadWidgetDownloadListener
            public void onDataDownloadSuccess(Object object0) {
            }

            @Override  // dji.common.payload.PayloadWidgetDownloadListener
            public void onFailure(DJIError dJIError0) {
                this.cRz.onComplete();
            }

            @Override  // dji.common.payload.PayloadWidgetDownloadListener
            public void onProgress(int v) {
            }

            @Override  // dji.common.payload.PayloadWidgetDownloadListener
            public void onSuccess() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconFileSet payloadWidgetJson$IconFileSet0, MediaFetcher mediaFetcher0) {
    }

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadSwitcher payloadSwitcher0, byte[] arr_b) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidget payloadWidget0, int v, MediaFetcher mediaFetcher0) {
        boolean z = true;
        this.fmC = true;
        this.fmD = v;
        if(payloadWidget0 != null && payloadWidget0.getDetailSubItems() != null && v <= payloadWidget0.getDetailSubItems().size() - 1 && !payloadWidget0.equals(this.fmp)) {
            if(payloadWidget0.getWidgetValue() != v) {
                z = false;
            }
            this.setListItemSelected(z);
            this.fmp = payloadWidget0;
            this.cRw = mediaFetcher0;
            this.fmy = (Item)payloadWidget0.getDetailSubItems().get(v);
            this.setTitle(((Item)payloadWidget0.getDetailSubItems().get(v)).item_name);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Item)payloadWidget0.getDetailSubItems().get(v)).icon_file_set, mediaFetcher0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidget payloadWidget0, MediaFetcher mediaFetcher0) {
        this.fmC = false;
        if(payloadWidget0 != null && !payloadWidget0.equals(this.fmp)) {
            this.fmp = payloadWidget0;
            this.cRw = mediaFetcher0;
            this.bjd();
            this.setValue(payloadWidget0.getWidgetValue());
            if(payloadWidget0.getWidgetType() == PayloadWidgetType.LIST && payloadWidget0.getWidgetValue() <= payloadWidget0.getDetailSubItems().size() - 1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Item)payloadWidget0.getDetailSubItems().get(payloadWidget0.getWidgetValue())).icon_file_set, this.cRw);
                return;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(payloadWidget0.getIconFileSets(), this.cRw);
        }
    }

    private static void Xxxxxxxxx(Throwable throwable0) throws Exception {
    }

    public void az(boolean z) {
    }

    private void bf(View view0) {
    }

    private void bjd() {
    }

    private void bje() {
    }

    public Item getListItem() {
    }

    public PayloadWidget getPayLoadWidget() {
    }

    private void initListener() {
    }

    public boolean isChecked() {
    }

    public static void lambda$25eupX4i7c12nKOrGwwObA2aX5A(PayloadSwitcher payloadSwitcher0) {
        payloadSwitcher0.bje();
    }

    public static void lambda$890P6PTBtXETtSCgooVDiWw-wxE(Throwable throwable0) {
    }

    public static void lambda$CGcL9420Nsl_dTSICxo1OMBi_-s(PayloadSwitcher payloadSwitcher0, int v, Boolean boolean0) {
    }

    public static void lambda$Di6bpbyHCcC8m5HjKJ-q6Hz8x2E(PayloadSwitcher payloadSwitcher0, View view0) {
        payloadSwitcher0.bf(view0);
    }

    public static boolean lambda$KCOumsQS3kKqVekg_6vQjyKVgD4(PayloadSwitcher payloadSwitcher0, View view0, MotionEvent motionEvent0) {
    }

    public static void lambda$rpofRuKBETtM4xHMBP3dHgzrcoc(PayloadSwitcher payloadSwitcher0, PayloadFileInfo payloadFileInfo0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.CompoundButton$OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    private void setActionBarItemSelected(PayloadWidget payloadWidget0) {
    }

    public void setChecked(boolean z) {
    }

    private void setListItemSelected(boolean z) {
    }

    public void setOnCheckedChangedListener(OnCheckedChangedListener payloadSwitcher$OnCheckedChangedListener0) {
    }

    private void setPayLoadValue(int v) {
    }

    public void setTitle(String s) {
    }

    public void setToggleEnabled(boolean z) {
    }

    public void setValue(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

