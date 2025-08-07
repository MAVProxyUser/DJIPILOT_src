package com.dji.industry.pilot.data.mock;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.keysdk.DJIKey;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import javax.inject.Inject;

public class MockSDCardKeyManagerDataRepository extends KeyManagerDataRepository {
    @Inject
    public MockSDCardKeyManagerDataRepository() {
        LogUtil.e("MockSDCardKeyManagerDataRepository", new Object[0]);
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.KeyManagerDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, ObservableEmitter observableEmitter0) throws Exception {
        LogUtil.e(("subscribe " + dJIKey0.toString()), new Object[0]);
        if(dJIKey0.toString().contains("SDCardIsInserted")) {
            if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0) != 0) {
            }
            observableEmitter0.onNext(Boolean.valueOf(true));
        }
        if(dJIKey0.toString().contains("SDCardAvailableCaptureCount")) {
            if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0) == 0) {
                observableEmitter0.onNext(Long.valueOf(10000L));
            }
            else {
                observableEmitter0.onNext(Long.valueOf(500L));
            }
        }
        if(dJIKey0.toString().contains("SDCardAvailableRecordingTimeInSeconds")) {
            observableEmitter0.onNext(Integer.valueOf(3600));
        }
        if(dJIKey0.toString().contains("Mode")) {
            if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0) == 0) {
                observableEmitter0.onNext(CameraMode.SHOOT_PHOTO);
                return;
            }
            observableEmitter0.onNext(CameraMode.RECORD_VIDEO);
        }
    }

    @Override  // com.dji.industry.pilot.data.repository.KeyManagerDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {
    }

    public static void lambda$Sa0VS1aYUojwJsEkg2nnzOw6DiU(MockSDCardKeyManagerDataRepository mockSDCardKeyManagerDataRepository0, DJIKey dJIKey0, ObservableEmitter observableEmitter0) {
        mockSDCardKeyManagerDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0, observableEmitter0);
    }
}

