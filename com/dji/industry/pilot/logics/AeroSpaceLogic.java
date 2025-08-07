package com.dji.industry.pilot.logics;

import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;
import dji.midware.data.model.P3.DataFlycDetection;
import io.reactivex.disposables.Disposable;

public final class AeroSpaceLogic implements KeyView, IBusinessLogic {
    static final class DataEnableRemoteId extends DataFlycDetection {
        private final boolean eNC;

        public DataEnableRemoteId(boolean z) {
        }

        public final boolean aWT() {
        }

        @Override  // dji.midware.data.model.P3.DataFlycDetection
        public void doPack() {
        }
    }

    private Disposable disposable;
    private KeyPresenter drg;
    private final ProductKey dvO;

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AeroSpaceLogic aeroSpaceLogic0) {
    }

    public final Disposable aWQ() {
    }

    public final ProductKey aWR() {
        return this.dvO;
    }

    private final void aWS() {
    }

    @Override  // com.dji.industry.pilot.logics.IBusinessLogic
    public void destroy() {
    }

    @Override  // com.dji.industry.pilot.logics.IBusinessLogic
    public void start() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        this.aWS();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

