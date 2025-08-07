package dji.midware.media.HD;

import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.manager.litchis.DJILoader;
import dji.midware.data.config.litchis.DataConfig.CmdId;
import dji.midware.data.config.litchis.DataConfig.SubType;
import dji.midware.data.manager.P3.DJIVideoPackManager;
import dji.midware.data.model.litchis.DataAppRequest;
import dji.midware.data.model.litchis.DataCameraFileSystemListInfo;
import dji.midware.data.model.litchis.DataCameraFileSystemPush;
import dji.midware.data.model.litchis.DataRequestAbort;
import dji.midware.data.model.litchis.DataRequestAck;
import dji.midware.data.model.litchis.DataRequestList;
import dji.midware.media.MediaLogger;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIClipInfoListLoader extends DJILoader {
    private static final String TAG;
    private byte[] buffer;
    private DJIClipInfoList kQU;
    private int kQV;

    public void QW(int v) {
        this.kQV = v;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void destroy() {
    }

    public void dhR() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void dhS() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void dhT() {
        this.jRf.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((long)this.kQU.dataLength), ((long)this.offset));
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void dhU() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void dhV() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void dhW() {
    }

    public void onEvent3BackgroundThread(DataCameraFileSystemListInfo dataCameraFileSystemListInfo0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraFileSystemPush dataCameraFileSystemPush0) {
        if(!this.iVi) {
            return;
        }
        ((DataAppRequest)DataRequestAck.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId.List).Qv(this.jRa).setReceiverId(this.dir(), DataAppRequest.class)).start(null);
        this.stop();
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void qn(boolean z) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void start() {
        super.start();
        this.iVi = true;
        this.jRa = 0;
        this.offset = 0;
        this.jQY = false;
        ((DataAppRequest)DataRequestAbort.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId.List).setReceiverId(this.dir(), DataAppRequest.class)).start(null);
        DJIVideoPackManager.getInstance().start();
        this.uG(false);
        this.dis();
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void stop() {
    }

    private void uG(boolean z) {
        MediaLogger.i("DJIClipInfoListLoader", "send command index=" + this.kQV + " num=-1, subtype=Clip");
        DataRequestList dataRequestList0 = new DataRequestList();
        if(z) {
            dataRequestList0.dyj();
        }
        ((DataAppRequest)dataRequestList0.QB(this.kQV).QC(-1).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubType.CLIP).setReceiverId(this.dir(), DataAppRequest.class)).start(null);
    }
}

