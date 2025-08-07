package dji.midware.media.HD;

import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.manager.litchis.DJILoader;
import dji.midware.data.config.litchis.DataConfig.CmdId;
import dji.midware.data.manager.P3.DJIVideoPackManager;
import dji.midware.data.model.litchis.DataAppRequest;
import dji.midware.data.model.litchis.DataCameraFileSystemFileData;
import dji.midware.data.model.litchis.DataCameraFileSystemPush;
import dji.midware.data.model.litchis.DataRequestAbort;
import dji.midware.data.model.litchis.DataRequestAck;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIClipFileLoader extends DJILoader {
    protected byte[] buffer;
    private int cttt;
    protected long jPT;
    private int jPU;
    private int jPV;
    private int jPW;
    private boolean jPX;
    protected DJIClipInfo kQG;
    protected DJIClipFile kQH;
    protected String nameKey;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIClipInfo dJIClipInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    private void cYD() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void destroy() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void dhS() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void dhT() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void dhU() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void dhW() {
    }

    protected void dhX() {
    }

    private long dhZ() {
    }

    private void diB() {
    }

    protected boolean dia() {
    }

    public void onEvent3BackgroundThread(DataCameraFileSystemFileData dataCameraFileSystemFileData0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraFileSystemPush dataCameraFileSystemPush0) {
        if(!this.iVi) {
            return;
        }
        if(this.jPT == this.kQH.length) {
            ((DataAppRequest)DataRequestAck.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId.File).Qv(this.jRa).Qw(0).setReceiverId(this.dir(), DataAppRequest.class)).start(null);
            this.stop();
        }
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void qn(boolean z) {
    }

    private void restart() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void start() {
        super.start();
        this.iVi = true;
        this.jRa = 0;
        this.offset = 0;
        this.jPT = 0L;
        this.jRc = 0L;
        this.jQY = false;
        if(this.dia()) {
            return;
        }
        ((DataAppRequest)DataRequestAbort.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId.File).setReceiverId(this.dir(), DataAppRequest.class)).start(null);
        DJIVideoPackManager.getInstance().start();
        this.diB();
        this.dis();
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void stop() {
    }
}

