package com.dji.industry.pilot.utils;

import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.log.DJILog;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;

public class CameraHelper {
    static class LazyHolder {
        private static final CameraHelper gCT;

        static {
        }

        static CameraHelper bNg() {
        }
    }

    private static final String TAG;
    private CompositeDisposable cCd;
    CameraInteractor dzs;
    private Map gCS;

    private CameraHelper() {
    }

    CameraHelper(com.dji.industry.pilot.utils.CameraHelper.1 cameraHelper$10) {
    }

    private static void Q(Throwable throwable0) throws Exception {
        DJILog.logWriteD("VideoPlayback", "exit fail.", "VideoPlayback");
    }

    public void Wwwwwwwwwwwwwww(Map map0) {
    }

    public Observable Wwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, CameraMode settingsDefinitions$CameraMode0) {
        if(this.dzs.Wwwwwwwwwwwwwwwwwwwwwwww(cameraIndex0)) {
            return this.dzs.Ssssssssss(cameraIndex0) ? this.ad(cameraIndex0) : this.Wwwwwwwwwwwwwwww(cameraIndex0, settingsDefinitions$CameraMode0.value()).flatMapCompletable(-..Lambda.CameraHelper.g7RON9hSPj2p4WzvTOcwaH859KI.INSTANCE);
        }
        return Completable.ehq();
    }

    public void aZS() {
    }

    public Completable ad(CameraIndex cameraIndex0) {
    }

    private void atQ() {
    }

    private void bNf() {
    }

    private static CompletableSource cY(Boolean boolean0) throws Exception {
    }

    private static void cZ(Boolean boolean0) throws Exception {
    }

    private static void da(Boolean boolean0) throws Exception {
    }

    public static CameraHelper getInstance() {
    }

    public static void lambda$0i1NEVaFMkbIHcgCXxxBuX5QMxM(Boolean boolean0) {
    }

    public static void lambda$LlxrEKMmYlE9s7TY5jaIA5s9DFE(Throwable throwable0) {
    }

    public static void lambda$TrXsd0l3dM0UW684DM2UjXL7EsA(Boolean boolean0) {
    }

    public static CompletableSource lambda$g7RON9hSPj2p4WzvTOcwaH859KI(Boolean boolean0) {
        return CameraHelper.cY(boolean0);
    }

    private void onStart() {
    }

    public void onStop() {
    }

    class com.dji.industry.pilot.utils.CameraHelper.1 {
    }

}

