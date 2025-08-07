package com.dji.industry.pilot.common;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.dji.industry.pandora.uikit.BaseFragment;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.view.CommonLoadingDialog;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import io.reactivex.disposables.CompositeDisposable;

public abstract class AppFragment extends BaseFragment {
    protected OnBackPressedHandler ctE;
    protected boolean ctF;
    protected boolean isRcConnected;
    protected Object mBusListener;
    public CompositeDisposable mCompositeDisposable;
    protected CommonLoadingDialog mLoadingDialog;
    RemoteControllerInteractor mRcInteractor;

    private void IN() {

        class com.dji.industry.pilot.common.AppFragment.1 {
            final AppFragment ctG;

            com.dji.industry.pilot.common.AppFragment.1(AppFragment appFragment0) {
            }

            public void onEventDeviceDisconnected(DroneEvent droneEvent0) {
            }

            @Subscribe(tags = {@Tag("tag_restart_manual_flight_page")}, thread = EventThread.MAIN_THREAD)
            public void onEventRestartFlight(Boolean boolean0) {
            }
        }

    }

    protected boolean Kkkkkkkkkkk() {
    }

    protected AppActivity UI() {
        return (AppActivity)this.getActivity();
    }

    protected void UJ() {
    }

    protected void UK() {
    }

    public void hideLoadingDialog() {
    }

    public boolean isShowLoadingDialog() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public void onDestroyView() {
    }

    protected void onRcConnected() {
    }

    protected void onRcDisconnected() {
    }

    protected void onRestartFlight() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        OnBackPressedHandler onBackPressedHandler0 = this.ctE;
        if(onBackPressedHandler0 != null) {
            onBackPressedHandler0.setSelectedFragment(this);
        }
    }

    public void showLoadingDialog() {
    }
}

