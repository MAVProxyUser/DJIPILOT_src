package com.dji.industry.pilot.flighthub.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.keysdk.DJIKey;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import javax.annotation.Nonnull;

public class FlightHubStatusView extends RelativeLayout implements View.OnClickListener, KeyView {
    private View bOP;
    private DJIKey dAY;
    private KeyPresenter dtQ;
    FlightHubInteractor eyC;
    private boolean eyD;
    private boolean eyE;
    private String eyb;
    private boolean isConnected;
    ImageView mAircraftBindImg;
    TextView mAircraftBindTv;
    RelativeLayout mBindTipsLayout;
    ImageView mCloudSyncImg;
    RelativeLayout mCloudSyncTipsLayout;
    TextView mCloudSyncTv;
    private CompositeDisposable mCompositeDisposable;
    View mDividerView;
    ImageView mLogoImg;
    RelativeLayout mTipsLayout;
    private Unbinder mUnbinder;

    public FlightHubStatusView(Context context0) {
    }

    public FlightHubStatusView(Context context0, AttributeSet attributeSet0) {
    }

    public FlightHubStatusView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public FlightHubStatusView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private Boolean Mmm(Boolean boolean0) throws Exception {
    }

    private static boolean Mmmm(Boolean boolean0) throws Exception {
    }

    private void Mmmmm(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwww(boolean z, boolean z1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, @Nonnull View view0) {
        ObjectAnimator objectAnimator0 = ObjectAnimator.ofInt(view0, "visibility", new int[]{(z ? 0 : 8)});
        objectAnimator0.setDuration(800L);
        objectAnimator0.setInterpolator(new DecelerateInterpolator());
        objectAnimator0.start();
        this.aPn();
    }

    private void aOL() {
    }

    private void aOU() {
    }

    private void aPn() {
    }

    private void ajs() {
    }

    private void fV(boolean z) {
        this.setEnabled(false);
        Disposable disposable0 = this.eyC.ct(z).fF(Boolean.valueOf(false)).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Kkkkkkk(new -..Lambda.FlightHubStatusView.h4_GRe9KEk5jkziLYFHyYN-8WVw(this)).Wwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.FlightHubStatusView.KGMmUjWQUt1WEJXqCt8rUXam394.INSTANCE).subscribe(new -..Lambda.FlightHubStatusView.JMwQuR4sbSvOEVldZ3BGcYshhsg(this));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private void fW(boolean z) {
        if(z) {
            this.fX(this.eyC.aoI());
            return;
        }
        this.fX(false);
        this.mDividerView.setVisibility(8);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, this.mTipsLayout);
    }

    private void fX(boolean z) {
    }

    private void fY(boolean z) {
    }

    private void initView() {
    }

    public static void lambda$JMwQuR4sbSvOEVldZ3BGcYshhsg(FlightHubStatusView flightHubStatusView0, Boolean boolean0) {
        flightHubStatusView0.Mmmmm(boolean0);
    }

    public static boolean lambda$KGMmUjWQUt1WEJXqCt8rUXam394(Boolean boolean0) {
    }

    public static void lambda$TSHRpbeJgCZPen0kQXIH3icUYic(FlightHubStatusView flightHubStatusView0, boolean z) {
    }

    public static Boolean lambda$h4_GRe9KEk5jkziLYFHyYN-8WVw(FlightHubStatusView flightHubStatusView0, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Subscribe(tags = {@Tag("tag_start_refresh_bind_drone"), @Tag("event_flight_hub_bind_drone")}, thread = EventThread.MAIN_THREAD)
    public void onBindEvent(Boolean boolean0) {
        this.fY(boolean0.booleanValue());
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventCloudSync(Boolean boolean0) {
    }

    public void onEventDeviceDisconnected(DroneEvent droneEvent0) {
    }

    public void onEventNetChanged(Integer integer0) {
    }

    public void onEventRcModeChange(RemoteControllerMode remoteControllerMode0) {
    }

    public void onSignInEvent(SimpleEvent simpleEvent0) {
    }

    public void onSignOutEvent(SimpleEvent simpleEvent0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

