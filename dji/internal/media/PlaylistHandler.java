package dji.internal.media;

import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.model.DJIAlbumDirInfo;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.logic.album.model.DJIAlbumPullErrorType;
import dji.midware.data.model.P3.DataCameraSetStorageInfo.Storage;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdk.media.order.MediaRequest;
import java.util.ArrayList;

public class PlaylistHandler extends FileListHandlerBase {
    @Override  // dji.internal.media.FileListHandlerBase
    protected void Wwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
        this.jBA.HD(3).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, commonCallbacks$CompletionCallback0), Storage.INNER_STORAGE);
    }

    @Override  // dji.internal.media.FileListHandlerBase
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0) {
    }

    @Override  // dji.internal.media.FileListHandlerBase
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.internal.media.FileListHandlerBase
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, DJIDataCallBack dJIDataCallBack0) {
    }

    @Override  // dji.internal.media.FileListHandlerBase
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaRequest mediaRequest0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.media.PlaylistHandler.1 implements DJIAlbumPullListener {
            final PlaylistHandler jBS;
            final CompletionCallbackWith val$callback;

            dji.internal.media.PlaylistHandler.1(PlaylistHandler playlistHandler0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumDirInfo dJIAlbumDirInfo0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
                DJIError dJIError0 = DJICameraError.getDJIError(dJIAlbumPullErrorType0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onStart() {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.internal.media.FileListHandlerBase
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, DJIDataCallBack dJIDataCallBack0) {
    }

    @Override  // dji.internal.media.FileListHandlerBase
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, DJIAlbumDirInfo dJIAlbumDirInfo0) {
    }

    private int dbH() {
    }
}

