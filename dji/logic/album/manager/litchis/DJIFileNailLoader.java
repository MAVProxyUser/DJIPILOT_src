package dji.logic.album.manager.litchis;

import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.model.DJIAlbumFile;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.midware.data.config.litchis.DataConfig.SubType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.litchis.DataCameraFileSystemFileData;
import dji.midware.data.model.litchis.DataCameraFileSystemPush;

public class DJIFileNailLoader extends DJILoader {
    protected byte[] buffer;
    private volatile int fileLength;
    protected DJIAlbumFile jPQ;
    private boolean jQF;
    private volatile byte[] jQI;
    protected SubType jQe;
    protected DJIAlbumFileInfo jsl;
    protected String nameKey;

    public void Wwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, SubType dataConfig$SubType0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, SubType dataConfig$SubType0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubType dataConfig$SubType0) {
    }

    private void abortRequest() {
    }

    private void cn(int v, int v1) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void destroy() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dhS() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dhT() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dhU() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dhW() {
    }

    private boolean dia() {
        if(this.jRe.xb(this.nameKey)) {
            DJIAlbumFile dJIAlbumFile0 = this.jPQ;
            dJIAlbumFile0.bitmap = this.jRe.xa(this.nameKey);
            this.handler.sendMessage(this.handler.obtainMessage(0, this.jPQ));
            return true;
        }
        if(this.jRe.xd(this.nameKey)) {
            DJIAlbumFile dJIAlbumFile1 = this.jPQ;
            dJIAlbumFile1.bitmap = this.jRe.xc(this.nameKey);
            if(this.jPQ.bitmap == null) {
                return false;
            }
            this.jRe.Wwwwwwwwwwwwwwwwwwwwwwww(this.nameKey, this.jPQ.bitmap);
            this.handler.sendMessage(this.handler.obtainMessage(0, this.jPQ));
            return true;
        }
        return false;
    }

    public void onEvent3BackgroundThread(DataCameraFileSystemFileData dataCameraFileSystemFileData0) {
    }

    public void onEvent3BackgroundThread(DataCameraFileSystemPush dataCameraFileSystemPush0) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void qn(boolean z) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void start() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void stop() {
    }

    class dji.logic.album.manager.litchis.DJIFileNailLoader.1 {
        static final int[] jQH;
        static final int[] jQs;

        static {
            dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQH = new int[DJIFileType.values().length];
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQH[DJIFileType.MOV.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQH[DJIFileType.MP4.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQH[DJIFileType.TIF.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQH[DJIFileType.TIFF_SEQ.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQH[DJIFileType.SEQ.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQH[DJIFileType.BOKEH.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQH[DJIFileType.PANO.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs = new int[SubType.values().length];
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs[SubType.THM.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs[SubType.Pano_SCR.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs[SubType.TIMELAPSE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs[SubType.SCR.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs[SubType.Pano_THM.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs[SubType.BOKEH.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs[SubType.BOKEH_SCR.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs[SubType.BOKEH_THM.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs[SubType.Pano.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs[SubType.EXIF.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs[SubType.EXIF_NEW.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs[SubType.SUPER_RES.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs[SubType.SUPER_RES_THM.ordinal()] = 13;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs[SubType.SUPER_RES_SCR.ordinal()] = 14;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileNailLoader.1.jQs[SubType.JSON.ordinal()] = 15;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

