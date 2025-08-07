package dji.internal.camera;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.callback.CallbackThreadMgr;
import dji.midware.media.player.DJIMediaPlayer.OnSeekCompleteListener;
import dji.midware.media.player.DJIMediaPlayer;
import dji.sdk.media.MediaFile;

public class RemoteAlbumPlayer extends Player {
    private static final String TAG;

    public RemoteAlbumPlayer(int v) {
    }

    @Override  // dji.internal.camera.Player
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0) {
    }

    @Override  // dji.internal.camera.Player
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.RemoteAlbumPlayer.1 implements OnSeekCompleteListener {
            final RemoteAlbumPlayer jsA;
            final CompletionCallback val$callback;

            dji.internal.camera.RemoteAlbumPlayer.1(CompletionCallback commonCallbacks$CompletionCallback0) {
                RemoteAlbumPlayer.this = remoteAlbumPlayer0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.midware.media.player.DJIMediaPlayer$OnSeekCompleteListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayer dJIMediaPlayer0) {
            }
        }

    }

    @Override  // dji.internal.camera.Player
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.internal.camera.Player
    public void pause(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.internal.camera.Player
    public void resume(CompletionCallback commonCallbacks$CompletionCallback0) {
        DJIError dJIError0 = this.cYF();
        if(dJIError0 != null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, dJIError0);
            return;
        }
        this.jss.resume();
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, null);
        this.cYM();
    }

    @Override  // dji.internal.camera.Player
    public void stop(CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

