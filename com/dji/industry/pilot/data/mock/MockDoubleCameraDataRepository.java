package com.dji.industry.pilot.data.mock;

import com.dji.industry.pilot.data.repository.CameraDataRepository;
import com.dji.industry.pilot.data.repository.CameraStreamRepository;
import com.dji.industry.pilot.domain.model.CameraIndex;
import dji.common.camera.SettingsDefinitions.CameraMode;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;

public class MockDoubleCameraDataRepository extends CameraDataRepository {
    public MockDoubleCameraDataRepository(CameraStreamRepository cameraStreamRepository0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.CameraDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
        if(cameraIndex0 == CameraIndex.CAMERA_1) {
            Scheduler scheduler0 = Schedulers.ekL();
            return Observable.just(Integer.valueOf(CameraMode.SHOOT_PHOTO.value())).subscribeOn(scheduler0);
        }
        Scheduler scheduler1 = Schedulers.ekL();
        return Observable.just(Integer.valueOf(CameraMode.RECORD_VIDEO.value())).subscribeOn(scheduler1);
    }

    @Override  // com.dji.industry.pilot.data.repository.CameraDataRepository
    public boolean Zi() {
        return true;
    }
}

