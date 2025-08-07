package dji.sdk.media;

import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.logic.album.model.DJIAlbumFileInfo;

public final class -..Lambda.MediaFile.8B5rXF5ZSP04XZDo4UpjohnWVTU implements Runnable {
    private final MediaFile f$0;
    private final CompletionCallback f$1;
    private final DJIAlbumFileInfo f$2;
    private final boolean f$3;

    public -..Lambda.MediaFile.8B5rXF5ZSP04XZDo4UpjohnWVTU(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {
        this.f$0 = mediaFile0;
        this.f$1 = commonCallbacks$CompletionCallback0;
        this.f$2 = dJIAlbumFileInfo0;
        this.f$3 = z;
    }

    @Override
    public final void run() {
        MediaFile.lambda$8B5rXF5ZSP04XZDo4UpjohnWVTU(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}

