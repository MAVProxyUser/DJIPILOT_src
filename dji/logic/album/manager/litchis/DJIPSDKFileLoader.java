package dji.logic.album.manager.litchis;

import dji.log.DJILogHelper;
import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.manager.DJIPSDKFileManager;
import dji.logic.album.model.DJIAlbumFile;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.midware.data.config.litchis.DataConfig.CmdId;
import dji.midware.data.model.litchis.DataAppRequest;
import dji.midware.data.model.litchis.DataCameraFileSystemFileData;
import dji.midware.data.model.litchis.DataCameraFileSystemPush;
import dji.midware.data.model.litchis.DataRequestAck;
import dji.midware.data.packages.litchis.FileRecvPack;
import dji.midware.media.MediaLogger;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIPSDKFileLoader extends DJILoader {
    protected byte[] buffer;
    private int cttt;
    protected long jPT;
    protected DJIAlbumFile jRt;
    protected DJIAlbumFileInfo jsl;

    public void Wwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
        this.jsl = dJIAlbumFileInfo0;
        this.jRt.fileType = dJIAlbumFileInfo0.fileType;
        this.jRt.fileName = dJIAlbumFileInfo0.customFileName;
        this.jRf = dJIAlbumInterface$DJIAlbumPullListener0;
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void destroy() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dhS() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dhT() {
        this.jRf.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jRt.length, this.jPT);
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dhU() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dhW() {
        ((DataAppRequest)new DataRequestAck().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId.File).Qv(this.jRa).Qw(0).Wwwwww(this.deviceType).setReceiverId(this.dir(), DataAppRequest.class)).start(null);
        this.dit();
        DJIPSDKFileManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jRt.fileName, this.buffer, this.offset);
        this.offset = 0;
        this.handler.sendMessage(this.handler.obtainMessage(0, this.jRt));
    }

    private void diA() {
    }

    private void diB() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraFileSystemFileData dataCameraFileSystemFileData0) {
        int v1;
        int v;
        if(!this.iVi) {
            return;
        }
        try {
            FileRecvPack fileRecvPack0 = dataCameraFileSystemFileData0.dyc();
            ++this.cttt;
            if(this.cttt % 200 == 0) {
                DJILogHelper.getInstance().LOGD(this.TAG, "seq=" + this.jRa + " 实际=" + fileRecvPack0.seq + " " + System.currentTimeMillis(), false, false);
            }
            if(fileRecvPack0.seq == this.jRa) {
                this.div();
                this.jQY = false;
                if(fileRecvPack0.seq == 0) {
                    v = dataCameraFileSystemFileData0.dye();
                    v1 = fileRecvPack0.data.length - v;
                    MediaLogger.yQ(("file size=" + dataCameraFileSystemFileData0.getSize()));
                    DJIAlbumFile dJIAlbumFile0 = this.jRt;
                    dJIAlbumFile0.length = (long)(dataCameraFileSystemFileData0.getSize() - v);
                }
                else {
                    v1 = fileRecvPack0.data.length;
                    v = 0;
                }
                System.arraycopy(fileRecvPack0.data, v, this.buffer, this.offset, v1);
                this.offset += v1;
                this.jPT += (long)v1;
                this.handler.sendEmptyMessage(2);
                if(fileRecvPack0.kIw != 1) {
                    ++this.jRa;
                    return;
                }
                DJILogHelper.getInstance().LOGD(this.TAG, "tOffset=" + this.jPT + " fileInfo.length=" + this.jRt.length, true, false);
                if(this.jPT == this.jRt.length) {
                    this.dhW();
                    return;
                }
                if(this.jPT <= this.jRt.length) {
                    this.restart();
                    return;
                }
            }
            else if(fileRecvPack0.seq > this.jRa) {
                this.dhU();
                return;
            }
        }
        catch(Exception exception0) {
            MediaLogger.Wwwwwwwwwwwwwwwww(exception0);
            return;
        }
    }

    public void onEvent3BackgroundThread(DataCameraFileSystemPush dataCameraFileSystemPush0) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void qn(boolean z) {
    }

    private void restart() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void start() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void stop() {
    }
}

