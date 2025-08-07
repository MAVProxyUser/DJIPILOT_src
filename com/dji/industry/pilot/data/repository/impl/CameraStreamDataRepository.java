package com.dji.industry.pilot.data.repository.impl;

import com.dji.industry.pilot.data.repository.CameraStreamRepository;
import com.dji.industry.pilot.domain.model.CameraIndex;
import dji.common.airlink.PhysicalSource;
import dji.common.camera.CameraVideoStreamSource;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.KeyManager;

public class CameraStreamDataRepository implements CameraStreamRepository {
    private CameraIndex Ccccccccccc(CameraIndex cameraIndex0) {
        if((CommonUtil.isGD610Camera(cameraIndex0.value())) && KeyManager.getInstance() != null && cameraIndex0 != CameraIndex.CAMERA_2 && cameraIndex0 != CameraIndex.FPV && cameraIndex0 != CameraIndex.CAMERA_3 && cameraIndex0 != CameraIndex.UNKNOWN) {
            CameraVideoStreamSource cameraVideoStreamSource0 = (CameraVideoStreamSource)KeyManager.getInstance().getValue(CameraKey.create("CameraVideoStreamSource", cameraIndex0.value()));
            if(cameraVideoStreamSource0 == CameraVideoStreamSource.WIDE) {
                return CameraIndex.CAMERA_SLAVE;
            }
            if(cameraVideoStreamSource0 == CameraVideoStreamSource.ZOOM) {
                return CameraIndex.CAMERA_1;
            }
            return cameraVideoStreamSource0 == CameraVideoStreamSource.INFRARED_THERMAL ? CameraIndex.CAMERA_XT2 : cameraIndex0;
        }
        return cameraIndex0;
    }

    @Override  // com.dji.industry.pilot.data.repository.CameraStreamRepository
    public PhysicalSource Oooooooo(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.CameraStreamRepository
    public CameraIndex Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0) {
    }
}

