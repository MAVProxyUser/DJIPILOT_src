package dji.logic.album.manager.h1;

import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.manager.litchis.DJIFileStreamLoader;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.litchis.DataCameraFileSystemFileData;
import dji.midware.interfaces.DJIDataCallBack;

public class DJIMp4StreamLoader extends DJIFileStreamLoader {
    public interface Mp4PreReadListener {
        void dhP();
    }

    private Mp4PreReadListener jPC;
    private boolean jPD;
    private boolean jPE;

    public void HE(int v) {
    }

    @Override  // dji.logic.album.manager.litchis.DJIFileStreamLoader
    public void Wwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Mp4PreReadListener dJIMp4StreamLoader$Mp4PreReadListener0) {
        this.jPC = dJIMp4StreamLoader$Mp4PreReadListener0;
    }

    public void dhO() {
    }

    @Override  // dji.logic.album.manager.litchis.DJIFileStreamLoader
    public void onEvent3BackgroundThread(DataCameraFileSystemFileData dataCameraFileSystemFileData0) {
    }

    @Override  // dji.logic.album.manager.litchis.DJIFileStreamLoader
    public void start() {
    }

    @Override  // dji.logic.album.manager.litchis.DJIFileStreamLoader
    public void start(long v) {

        class dji.logic.album.manager.h1.DJIMp4StreamLoader.1 implements DJIDataCallBack {
            final DJIMp4StreamLoader jPF;

            dji.logic.album.manager.h1.DJIMp4StreamLoader.1(DJIMp4StreamLoader dJIMp4StreamLoader0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }
}

