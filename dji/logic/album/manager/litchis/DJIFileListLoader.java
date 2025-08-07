package dji.logic.album.manager.litchis;

import dji.log.DJILog;
import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.manager.accessory.DJICustomizeDCFFileInfo.FileSource;
import dji.logic.album.manager.accessory.DJICustomizeDCFFileInfo.StreamSourceCamera;
import dji.logic.album.model.DJIAlbumDirInfo;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.logic.album.model.DJIAlbumPullErrorType;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIVideoPackManager;
import dji.midware.data.model.P3.DataCameraSetStorageInfo.Storage;
import dji.midware.data.model.litchis.DataAppRequest;
import dji.midware.data.model.litchis.DataCameraFileSystemListInfo;
import dji.midware.data.model.litchis.DataCameraFileSystemPush;
import dji.midware.data.model.litchis.DataRequestList.Filter;
import dji.midware.data.model.litchis.DataRequestList;
import dji.midware.data.queue.P3.PackUtil;
import dji.midware.util.BytesUtil;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIFileListLoader extends DJILoader {
    private static final String TAG;
    private volatile byte[] buffer;
    private volatile DJIAlbumDirInfo jPG;
    private int jPH;
    private int jPI;
    private Filter jPJ;
    private Storage mStorage;
    private int num;
    private int startIndex;

    static {
        DJIFileListLoader.TAG = DJIFileListLoader.class.getSimpleName();
    }

    public void HF(int v) {
        this.num = v;
    }

    public void HG(int v) {
    }

    public void HH(int v) {
    }

    protected void HI(int v) {
        this.abortRequest();
        DJILog.logWriteD(DJIFileListLoader.TAG, "DJIFileListLoader start() index: " + v + " abort last session: " + PackUtil.sessionId(), "playback");
        DJIVideoPackManager.getInstance().start();
        this.Kkkkkkkkkkkk(v, false);
        this.dis();
    }

    private void Kkkkkkkkkkkk(int v, boolean z) {
        DataRequestList dataRequestList0 = new DataRequestList();
        if(z) {
            dataRequestList0.dyj();
        }
        ((DataAppRequest)dataRequestList0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mStorage).QB(v).QC(this.num).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jQe).QD(this.jPH).QE(this.jPI).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jPJ).setReceiverId(this.dir(), DataAppRequest.class)).Wwwwww(this.getDeviceType()).start(null);
    }

    private boolean Kkkkkkkkkkkkkkkkk(ProductType productType0) {
    }

    private boolean Wwwwwwwwwwwwww(byte[] arr_b, int v) {
    }

    private boolean Wwwwwwwwwwwwwww(byte[] arr_b, int v) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, byte[] arr_b, int v) {
        if(!this.Wwwwwwwwwwwwww(arr_b, v)) {
            return dJIAlbumFileInfo0.pathLength;
        }
        dJIAlbumFileInfo0.dcfCustomKey = BytesUtil.Wwwwwwwwwwwwwwwwwww(arr_b, v, 8);
        dJIAlbumFileInfo0.fileSource = FileSource.find(arr_b[v + 8]);
        dJIAlbumFileInfo0.sourceCamera = StreamSourceCamera.find(arr_b[v + 9]);
        dJIAlbumFileInfo0.departureTime = DJIAlbumFileInfo.getParsedTime(BytesUtil.Kkkkkkkkkkkkkkkkkk(arr_b, v + 10));
        dJIAlbumFileInfo0.dcfDirectoryIndex = arr_b[v + 14];
        dJIAlbumFileInfo0.dcfFileIndex = BytesUtil.getInt(arr_b, v + 15);
        dJIAlbumFileInfo0.dcfFileSetId = BytesUtil.getInt(arr_b, v + 19);
        return v + 23;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, byte[] arr_b, int v) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Storage dataCameraSetStorageInfo$Storage0) {
        this.mStorage = dataCameraSetStorageInfo$Storage0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Filter dataRequestList$Filter0) {
    }

    private void abortRequest() {
    }

    private int cm(int v, int v1) {
    }

    private void cn(int v, int v1) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void destroy() {
    }

    public void dhQ() {
    }

    public void dhR() {
        DJIVideoPackManager.getInstance().start();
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
    protected void dhV() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dhW() {
        this.cn(this.jRa + 1, 0);
        this.stop();
        this.jPG.jRG.clear();
        int v1 = 8;
        for(int v = 0; v < this.jPG.jRF && v1 < this.buffer.length; ++v) {
            try {
                v1 = this.cm(v1, v);
            }
            catch(Exception exception0) {
                DJILog.logWriteE(DJIFileListLoader.TAG, "fetch file failure index = " + v, "playback");
                DJILog.logWriteE(DJIFileListLoader.TAG, "fetch file failure error = " + exception0.getMessage(), "playback");
                this.handler.sendMessage(this.handler.obtainMessage(1, DJIAlbumPullErrorType.DATA_NOMATCH));
            }
        }
        if(this.jPG.jRG.size() == this.jPG.jRF) {
            this.handler.sendMessage(this.handler.obtainMessage(0, this.jPG));
            return;
        }
        DJILog.logWriteE(DJIFileListLoader.TAG, "fetch file list failure. " + this.jPG, "playback");
        this.handler.sendMessage(this.handler.obtainMessage(1, DJIAlbumPullErrorType.DATA_NOMATCH));
    }

    public void onEvent3BackgroundThread(DataCameraFileSystemListInfo dataCameraFileSystemListInfo0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraFileSystemPush dataCameraFileSystemPush0) {
        if(!this.iVi) {
            return;
        }
        this.cn(this.jRa, 0);
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void qn(boolean z) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void start() {
    }

    public void start(int v) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void stop() {
    }

    class dji.logic.album.manager.litchis.DJIFileListLoader.1 {
        static final int[] jPK;

        static {
        }
    }

}

