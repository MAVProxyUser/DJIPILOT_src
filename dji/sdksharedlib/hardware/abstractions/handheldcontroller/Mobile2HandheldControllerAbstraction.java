package dji.sdksharedlib.hardware.abstractions.handheldcontroller;

import dji.midware.data.model.P3.DataCameraSetOpticsZoomMode;

public class Mobile2HandheldControllerAbstraction extends MobileHandheldControllerAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.handheldcontroller.MobileHandheldControllerAbstraction
    protected boolean dVm() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.handheldcontroller.MobileHandheldControllerAbstraction
    public void dej() {
        super.dej();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(false), "IsModeButtonBeingPressed");
        if(DataCameraSetOpticsZoomMode.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataCameraSetOpticsZoomMode.getInstance());
        }
    }

    public void onEvent3BackgroundThread(DataCameraSetOpticsZoomMode dataCameraSetOpticsZoomMode0) {
    }
}

