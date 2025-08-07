package com.dji.industry.pilot.playback.data.repository;

import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.internal.airlink.CameraVideoStream;
import dji.sdk.media.MediaManager;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.Single;

public interface CameraRepository {
    int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, StorageLocation arg2);

    int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, StorageLocation arg2);

    Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, StorageLocation arg2);

    Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, CameraMode arg2);

    boolean bAG();

    int bAH();

    CameraVideoStream[] bAI();

    CameraType getCameraType(int arg1);

    boolean isInPlaybackMode(int arg1);

    boolean kB(int arg1);

    boolean kC(int arg1);

    boolean kE(int arg1);

    boolean uR(int arg1);

    CameraMode uZ(int arg1);

    Observable va(int arg1);

    boolean vb(int arg1);

    Single vc(int arg1);

    boolean vd(int arg1);

    Single ve(int arg1);

    Single vf(int arg1);

    StorageLocation vg(int arg1);

    MediaManager vh(int arg1);

    String vi(int arg1);

    Observable vj(int arg1);

    Observable vk(int arg1);

    Observable vl(int arg1);

    Completable vm(int arg1);

    Completable vn(int arg1);

    boolean vo(int arg1);

    boolean vp(int arg1);
}

