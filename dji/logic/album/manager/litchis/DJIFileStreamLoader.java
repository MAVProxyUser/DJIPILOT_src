package dji.logic.album.manager.litchis;

import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.model.DJIAlbumFile;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.midware.data.config.litchis.DataConfig.CmdId;
import dji.midware.data.config.litchis.DataConfig.SubType;
import dji.midware.data.manager.P3.DJIVideoPackManager;
import dji.midware.data.model.litchis.DataAppRequest;
import dji.midware.data.model.litchis.DataCameraFileSystemFileData;
import dji.midware.data.model.litchis.DataCameraFileSystemPush;
import dji.midware.data.model.litchis.DataRequestAbort;
import dji.midware.data.model.litchis.DataRequestFile;
import java.io.File;

public class DJIFileStreamLoader extends DJILoader {
    public interface OnCacheFileChangeListener {
        void L(long arg1);
    }

    public interface OnCacheRenameListener {
        void diq();
    }

    public interface OnPreparedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile arg1);
    }

    public interface OnSeekCompleteListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile arg1);
    }

    protected boolean bE;
    protected byte[] buffer;
    public static final int bufferSize;
    protected boolean isCached;
    protected DJIAlbumFile jPQ;
    protected long jPT;
    protected String jQK;
    protected int jQL;
    protected long jQM;
    public boolean jQN;
    protected OnPreparedListener jQO;
    protected OnSeekCompleteListener jQP;
    protected OnCacheFileChangeListener jQQ;
    protected OnCacheRenameListener jQR;
    protected int jQS;
    protected DJIAlbumFileInfo jsl;
    protected String nameKey;

    public void Wwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCacheFileChangeListener dJIFileStreamLoader$OnCacheFileChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCacheRenameListener dJIFileStreamLoader$OnCacheRenameListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPreparedListener dJIFileStreamLoader$OnPreparedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSeekCompleteListener dJIFileStreamLoader$OnSeekCompleteListener0) {
    }

    protected void cYD() {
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

    public long din() {
        return this.jQM;
    }

    public void dio() {
    }

    protected boolean dip() {
        return new File(this.jRe.xh(this.nameKey)).renameTo(new File(this.jRe.xh(this.jQK)));
    }

    public String getCachePath() {
    }

    public boolean isCached() {
    }

    public boolean isPrepared() {
    }

    public void onEvent3BackgroundThread(DataCameraFileSystemFileData dataCameraFileSystemFileData0) {
    }

    public void onEvent3BackgroundThread(DataCameraFileSystemPush dataCameraFileSystemPush0) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void qn(boolean z) {
    }

    public void restart() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void start() {
    }

    public void start(long v) {
        super.start();
        this.bE = false;
        this.jQM = v;
        this.jPT = v;
        this.iVi = true;
        this.jRa = 0;
        this.jQL = 0;
        this.jQY = false;
        this.offset = 0;
        if(this.isCached) {
            DJIAlbumFile dJIAlbumFile0 = this.jPQ;
            dJIAlbumFile0.length = this.jRe.xg(this.nameKey);
            this.jQO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jPQ);
            this.jQQ.L(this.jPQ.length);
            this.handler.sendMessage(this.handler.obtainMessage(0, this.jPQ));
            return;
        }
        ((DataAppRequest)DataRequestAbort.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId.File).setReceiverId(this.dir(), DataAppRequest.class)).start(null);
        DJIVideoPackManager.getInstance().start();
        this.jRe.xe(this.nameKey);
        ((DataAppRequest)DataRequestFile.getInstance().Qx(this.jsl.index).Qy(1).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubType.SCR).aa(-1L).Z(this.jPT).setReceiverId(this.dir(), DataAppRequest.class)).start(null);
        this.dis();
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void stop() {
    }
}

