package com.dji.industry.pilot.flightbase.setting.accessory.speaker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import butterknife.ButterKnife;
import com.dji.industry.pandora.uikit.dialog.AlertDialog.DialogAction;
import com.dji.industry.pandora.uikit.dialog.AlertDialog;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.accessory.speaker.view.SpeakerInfoView.Action;
import com.dji.industry.pilot.flightbase.setting.accessory.speaker.view.SpeakerInfoView.Callback;
import com.dji.industry.pilot.flightbase.setting.accessory.speaker.view.SpeakerInfoView;

public class SpeakerSettingFragment extends MenuFragment implements View, Callback {
    Presenter dMx;
    SpeakerInfoView mSpeakerInfoView;

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.accessory.speaker.view.SpeakerInfoView$Callback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action speakerInfoView$Action0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$mIC9qZ56hatgmUVbX_GuCx34HJQ(AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.dMx.onStart();
        ButterKnife.bind(this, this.ceR);
        this.mSpeakerInfoView.setCallback(this);
        return this.ceR;
    }
}

