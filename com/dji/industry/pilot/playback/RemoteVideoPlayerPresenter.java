package com.dji.industry.pilot.playback;

import android.content.Context;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.media.Media;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import javax.inject.Inject;

public class RemoteVideoPlayerPresenter extends BaseLiveVideoPresenter implements Presenter {
    private static final String TAG;
    KeyManagerDataRepository dew;
    MediaRepository eTY;

    static {
    }

    @Inject
    public RemoteVideoPlayerPresenter(Context context0, View remoteVideoPlayerContract$View0, CameraInteractor cameraInteractor0, MediaRepository mediaRepository0, AircraftInteractor aircraftInteractor0) {
        super(context0, remoteVideoPlayerContract$View0, cameraInteractor0, aircraftInteractor0);
        this.eTY = mediaRepository0;
    }

    @Override  // com.dji.industry.pilot.playback.RemoteVideoPlayerContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    @Override  // com.dji.industry.pilot.playback.RemoteVideoPlayerContract$Presenter
    public VideoStreamSource Z(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter, com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public void avS() {
    }

    @Override  // com.dji.industry.pilot.playback.RemoteVideoPlayerContract$Presenter
    public boolean byF() {
    }

    @Override  // com.dji.industry.pilot.playback.RemoteVideoPlayerContract$Presenter
    public Observable byW() {
    }

    @Override  // com.dji.industry.pilot.playback.RemoteVideoPlayerContract$Presenter
    public Observable byX() {
        return this.eTY.Xx(this.duJ).observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(Boolean.valueOf(false));
    }

    @Override  // com.dji.industry.pilot.playback.RemoteVideoPlayerContract$Presenter
    public Observable byY() {
    }

    @Override  // com.dji.industry.pilot.playback.RemoteVideoPlayerContract$Presenter
    public Observable byZ() {
        return this.eTY.Zzzzzzzzzz(this.duJ).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter, com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
        super.onStart();
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter, com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.playback.RemoteVideoPlayerContract$Presenter
    public Observable uN(int v) {
    }
}

