package com.dji.industry.pilot.manualflight.camera.mfdemarcate;

import com.dji.industry.pandora.Pandora;
import com.dji.industry.pilot.PilotApplication;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.injection.components.DaggerObjectComponent;
import dji.common.camera.SettingsDefinitions.ExposureSensitivityMode;
import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class MFDemarcateHelper {
    private KeyPresenter drg;
    private CameraIndex duJ;
    CameraInteractor dzs;
    private DJIKey eZe;
    private CameraKey eZf;
    private FocusMode eZg;
    private ExposureSensitivityMode eZh;
    private CompositeDisposable mCompositeDisposable;

    public MFDemarcateHelper(CameraIndex cameraIndex0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusMode settingsDefinitions$FocusMode0) {
        this.eZg = settingsDefinitions$FocusMode0;
    }

    private void asD() {
    }

    private void atQ() {
        DaggerObjectComponent.aVx().Kkkk(((PilotApplication)Pandora.getContext().getApplicationContext()).getAppComponent()).aVC().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    public void bdg() {
        this.eZh = (ExposureSensitivityMode)this.drg.getValue(this.eZf);
        if(this.eZh == ExposureSensitivityMode.EI) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eZf, ExposureSensitivityMode.ISO).subscribe());
        }
        this.eZg = (FocusMode)this.drg.getValue(this.eZe);
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dzs.O0(CameraIndex.find(this.dzs.acz())).subscribe());
    }

    public void bdh() {
    }

    private void bdi() {
    }

    private void br(Boolean boolean0) throws Exception {
    }

    public static void lambda$8kW55iqK4sX20doQaN0QS_6iwTY(MFDemarcateHelper mFDemarcateHelper0, Boolean boolean0) {
        mFDemarcateHelper0.br(boolean0);
    }
}

