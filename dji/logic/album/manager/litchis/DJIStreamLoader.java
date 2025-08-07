package dji.logic.album.manager.litchis;

import dji.log.DJILogHelper;
import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.model.DJIAlbumFile;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.midware.data.config.litchis.DataConfig.CmdId;
import dji.midware.data.manager.P3.DJIVideoPackManager;
import dji.midware.data.model.litchis.DataAppRequest;
import dji.midware.data.model.litchis.DataCameraFileSystemPush;
import dji.midware.data.model.litchis.DataCameraFileSystemStreamData;
import dji.midware.data.model.litchis.DataRequestAbort.AbortReason;
import dji.midware.data.model.litchis.DataRequestAck;
import java.io.File;
import java.util.Timer;
import java.util.TimerTask;

public class DJIStreamLoader extends DJILoader {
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

    private boolean bE;
    protected byte[] buffer;
    public static final int bufferSize;
    private boolean isCached;
    protected DJIAlbumFile jPQ;
    protected long jPT;
    protected String jQK;
    private int jQL;
    private long jQM;
    private int jQS;
    private OnCacheRenameListener jRA;
    private long jRB;
    private boolean jRC;
    private int jRD;
    private boolean jRu;
    private Timer jRv;
    int jRw;
    private OnPreparedListener jRx;
    private OnSeekCompleteListener jRy;
    private OnCacheFileChangeListener jRz;
    protected DJIAlbumFileInfo jsl;
    protected String nameKey;

    public DJIStreamLoader() {
        this.buffer = new byte[0xC8000];
        this.jPT = 0L;
        this.jQL = 0;
        this.bE = false;
        this.isCached = false;
        this.jRu = false;
        this.jQM = 0L;
        this.jRw = 0x40000;
        this.jQS = 0;
        this.jRB = 0L;
        this.jRC = false;
        this.jRD = 0;
        this.jPQ = new DJIAlbumFile();
        this.jRd = 3;
        this.jQV = 4000;
    }

    private void M(long v) {

        class dji.logic.album.manager.litchis.DJIStreamLoader.1 extends TimerTask {
            final DJIStreamLoader jRE;

            dji.logic.album.manager.litchis.DJIStreamLoader.1(DJIStreamLoader dJIStreamLoader0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
        this.jsl = dJIAlbumFileInfo0;
        this.jRf = dJIAlbumInterface$DJIAlbumPullListener0;
        this.isCached = false;
        this.jPQ.duration = (long)dJIAlbumFileInfo0.duration;
        this.jPQ.index = dJIAlbumFileInfo0.index;
        this.nameKey = dJIAlbumFileInfo0.getStreamKey();
        this.jQK = this.nameKey + "_over";
        if(this.jRe.xd(this.jQK)) {
            this.isCached = true;
            this.nameKey = this.jQK;
        }
        DJIAlbumFile dJIAlbumFile0 = this.jPQ;
        dJIAlbumFile0.jRH = this.jRe.xh(this.nameKey);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCacheFileChangeListener dJIStreamLoader$OnCacheFileChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCacheRenameListener dJIStreamLoader$OnCacheRenameListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPreparedListener dJIStreamLoader$OnPreparedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSeekCompleteListener dJIStreamLoader$OnSeekCompleteListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbortReason dataRequestAbort$AbortReason0) {
    }

    private void cYD() {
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
        if(this.jQY) {
            return;
        }
        this.jQY = true;
        DJILogHelper.getInstance().LOGD(this.TAG, "重发 nextSeq=" + this.jRb + " 实际=" + this.jRD, true, false);
        DJIVideoPackManager.getInstance();
        ((DataAppRequest)DataRequestAck.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId.Stream).Qv(this.jRb).Qw(1).setReceiverId(this.dir(), DataAppRequest.class)).start(null);
        this.diw();
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dhW() {
    }

    private boolean dip() {
        return new File(this.jRe.xh(this.nameKey)).renameTo(new File(this.jRe.xh(this.jQK)));
    }

    public String getCachePath() {
        return this.jPQ.jRH;
    }

    public boolean isCached() {
        return this.isCached;
    }

    public boolean isPrepared() {
        return this.jPT > ((long)this.buffer.length) || this.jPT == this.jPQ.length;
    }

    public void onEvent3BackgroundThread(DataCameraFileSystemPush dataCameraFileSystemPush0) {
    }

    public void onEvent3BackgroundThread(DataCameraFileSystemStreamData dataCameraFileSystemStreamData0) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void qn(boolean z) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbortReason.Force);
    }

    public void restart() {
    }

    public void seek(long v) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void start() {
    }

    public void start(long v) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void stop() {
    }
}

