package com.dji.industry.pilot.data.mock;

import com.dji.industry.pilot.data.repository.CameraDataRepository;
import com.dji.industry.pilot.data.repository.CameraStreamRepository;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalMeasurementMode;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalProfile.Builder;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalResolution;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalVersion;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

public class MockCameraDataRepository extends CameraDataRepository {
    ThermalMeasurementMode cKL;
    DisplayMode cKM;
    ObservableEmitter cKN;
    int cKO;
    int cKP;
    boolean cKQ;

    public MockCameraDataRepository(CameraStreamRepository cameraStreamRepository0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.CameraDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.CameraDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.CameraDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
        return Observable.just(this.cKL);
    }

    @Override  // com.dji.industry.pilot.data.repository.CameraDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.CameraDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
        Builder cameraSetting$ThermalProfile$Builder0 = new Builder();
        cameraSetting$ThermalProfile$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalResolution.RESOLUTION_640x512);
        cameraSetting$ThermalProfile$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalVersion.XT_ADVANCED_RADIOMETRY_ENABLED);
        return Observable.just(cameraSetting$ThermalProfile$Builder0.apb());
    }

    @Override  // com.dji.industry.pilot.data.repository.CameraDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.CameraDataRepository
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.CameraDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.CameraDataRepository
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.CameraDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.mock.MockCameraDataRepository.1 implements ObservableOnSubscribe {
            final MockCameraDataRepository cKR;

            com.dji.industry.pilot.data.mock.MockCameraDataRepository.1(MockCameraDataRepository mockCameraDataRepository0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.data.repository.CameraDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.CameraDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) {
    }
}

