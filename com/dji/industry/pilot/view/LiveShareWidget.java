package com.dji.industry.pilot.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pilot.common.ErrorConsumer;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.event.LiveVideoEvent;
import com.dji.industry.pilot.domain.model.LiveVideoInfo;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;

public class LiveShareWidget extends LinearLayout {
    static class LiveShareWidgetHandler extends Handler {
        private WeakReference gIi;

        public LiveShareWidgetHandler(LiveShareWidget liveShareWidget0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static final String TAG;
    private boolean eYY;
    private Disposable ffD;
    private Observable gHX;
    private LiveShareWidgetHandler gHY;
    private Disposable gHZ;
    private volatile int gIa;
    private int gIb;
    private static final int gIc;
    private static final int gId;
    private static final int gIe;
    private static final int gIf;
    private static final int gIg;
    private static final int gIh;
    private CompositeDisposable mCompositeDisposable;
    TextView mConnectTv;
    TextView mFpsTipsTv;
    TextView mFpsValueTv;
    ImageView mMicIv;
    ImageView mStreamIv;
    TextView mTimeTv;
    private View mView;
    ImageView mVolumeIv;

    public LiveShareWidget(Context context0) {
        this(context0, null);
    }

    public LiveShareWidget(Context context0, AttributeSet attributeSet0) {
    }

    public LiveShareWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void IN() {
    }

    private void O0000(Long long0) throws Exception {
        this.bPv();
    }

    private void O00000(Long long0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoInfo liveVideoInfo0) throws Exception {
    }

    private static void X(Throwable throwable0) throws Exception {
    }

    private void bPu() {
    }

    private void bPv() {
    }

    private void bPw() {
        if(this.gHZ != null && !this.gHZ.isDisposed()) {
            this.gHZ.dispose();
        }
        this.gHZ = this.gHX.observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.LiveShareWidget.3ZipHoSr40oWjTALyaJEYIWNnq8(this), new ErrorConsumer("Refresh Timer error"));
    }

    private void bPx() {
    }

    private void bPy() {
    }

    private void bcX() {
    }

    public void clearData() {
    }

    private int getLayoutId() {
    }

    private void init() {
    }

    public static void lambda$3ZipHoSr40oWjTALyaJEYIWNnq8(LiveShareWidget liveShareWidget0, Long long0) {
    }

    public static void lambda$CK739lSu0iCU4KEt91VOS0UPfD4(Throwable throwable0) {
    }

    public static void lambda$LJIsHsuMWQeWo3q1F3XXKqh9q5s(LiveShareWidget liveShareWidget0, Long long0) {
    }

    public static void lambda$dd8Kbpp4NvjYOs54etJ1MhPls_I(LiveShareWidget liveShareWidget0, LiveVideoInfo liveVideoInfo0) {
        liveShareWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveVideoInfo0);
    }

    public void lv(boolean z) {
        if(z) {
            this.showView();
            return;
        }
        this.bcX();
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @OnClick({0x7F0A0711})  // id:live_share_widget_layout
    public void onClick() {
        new SimpleEvent("fpv_live_share_widget_show", Boolean.valueOf(true)).send();
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.bPu();
        this.clearData();
    }

    public void onEventAircraftStatus(DroneEvent droneEvent0) {
    }

    public void onEventLiveRunning(LiveVideoEvent liveVideoEvent0) {
    }

    public void onEventVolumeChange(Double double0) {
    }

    private void showView() {
        if(this.mView.getVisibility() != 0) {
            this.mView.setVisibility(0);
            this.IN();
            this.xF(0x7F080592);  // drawable:liveshare_streaming_lost
        }
    }

    private String xD(int v) {
    }

    private String xE(int v) {
    }

    private void xF(int v) {
    }
}

