package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class XT2MsxLevelWidget extends FrameLayout {
    private int dym;
    private Presenter eWD;
    private static final int[] ftx;
    private TextView[] fty;
    private Disposable ftz;
    private CompositeDisposable mCompositeDisposable;
    TextView mHighBtn;
    TextView mLowBtn;
    TextView mMidBtn;
    TextView mOffBtn;

    static {
    }

    public XT2MsxLevelWidget(Context context0) {
    }

    public XT2MsxLevelWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public XT2MsxLevelWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void QQO(Integer integer0) throws Exception {
        this.dym = (int)integer0;
        if(this.dym != DisplayMode.MSX.value()) {
            this.hide();
        }
    }

    private void QQOO(Integer integer0) throws Exception {
        for(int v = XT2MsxLevelWidget.ftx.length - 1; v >= 0; --v) {
            if(((int)integer0) >= XT2MsxLevelWidget.ftx[v]) {
                this.rn(v);
                return;
            }
        }
    }

    public void bgH() {
        this.bjJ();
        this.setVisibility(8);
    }

    public void bgS() {
    }

    private void bjJ() {
    }

    private void bjQ() {
    }

    private void bjR() {
    }

    private void hide() {
    }

    private void init() {
    }

    public static void lambda$1B9AQAycNnkeKz2mJP7R0c7T8iE(XT2MsxLevelWidget xT2MsxLevelWidget0, Integer integer0) {
    }

    public static void lambda$A0o1q1sIOgpHVvVNslu80LGLfNY(XT2MsxLevelWidget xT2MsxLevelWidget0) {
        xT2MsxLevelWidget0.bjR();
    }

    public static void lambda$tK9TedtHqi1T87OTWdsxwGzPXUY(XT2MsxLevelWidget xT2MsxLevelWidget0, Integer integer0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @OnClick({0x7F0A1169, 0x7F0A1167, 0x7F0A1168, 0x7F0A1166})  // id:xt2_msx_level_off
    public void onClickLevelBtn(View view0) {
        this.bjQ();
        if(view0.isSelected()) {
            return;
        }
        for(int v = 0; true; ++v) {
            TextView[] arr_textView = this.fty;
            if(v >= arr_textView.length) {
                return;
            }
            if(view0 == arr_textView[v]) {
                this.eWD.qM(XT2MsxLevelWidget.ftx[v]).retry(3L).subscribe();
            }
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Subscribe(tags = {@Tag("tag_toggle_xt2_msx_setting")}, thread = EventThread.MAIN_THREAD)
    public void onEventShow(SimpleEvent simpleEvent0) {
        if(this.eWD != null && simpleEvent0.getCameraIndex() == this.eWD.getCameraIndex().value()) {
            if(((Boolean)simpleEvent0.getValue()).booleanValue()) {
                this.setVisibility(0);
                this.bjQ();
                return;
            }
            this.setVisibility(4);
        }
    }

    private void rn(int v) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
        this.eWD = liveVideoContract$Presenter0;
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
    }
}

