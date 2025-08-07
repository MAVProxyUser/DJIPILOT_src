package dji.internal.camera;

import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.airlink.CameraVideoStream;
import dji.sdk.media.MediaFile;

public class M200V3RemoteAlbumPlayer extends RemoteAlbumPlayer {
    private M200V3StreamHelper jrp;

    public M200V3RemoteAlbumPlayer(int v, CameraVideoStream cameraVideoStream0) {
    }

    @Override  // dji.internal.camera.RemoteAlbumPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.jrp.cYg();
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaFile0, commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.internal.camera.RemoteAlbumPlayer
    public void stop(CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

