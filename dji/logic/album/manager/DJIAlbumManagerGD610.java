package dji.logic.album.manager;

import dji.logic.album.manager.litchis.DJIFileListLoader;
import dji.logic.album.manager.litchis.DJIFileLoader;
import dji.logic.album.manager.litchis.DJIFileLoaderGD610;
import dji.logic.album.manager.litchis.DJIFileNailLoader;
import dji.logic.album.model.DJIAlbumDirInfo;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.config.litchis.DataConfig.SubType;
import dji.midware.data.model.P3.DataCameraSetStorageInfo.Storage;
import dji.midware.data.model.litchis.DataRequestList.Filter;
import java.util.ArrayList;

class DJIAlbumManagerGD610 extends DJIAlbumManager {
    DJIFileListLoader jPp;
    DJIFileNailLoader jPq;
    DJIFileLoader jPr;
    DJIFileLoaderGD610 jPs;

    @Override  // dji.logic.album.manager.DJIAlbumManager
    public void Destroy() {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
        __monitor_enter(this);
        __monitor_exit(this);
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
        this.cancel();
        if(this.jPs == null) {
            this.jPs = new DJIFileLoaderGD610();
        }
        this.jPs.Wwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, dJIAlbumInterface$DJIAlbumPullListener0);
        this.jPs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubType.JSON);
        this.jPs.HL(this.jsx);
        this.jPs.start();
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
        this.cancel();
        if(this.jPs == null) {
            this.jPs = new DJIFileLoaderGD610();
        }
        this.jPs.Wwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, dJIAlbumInterface$DJIAlbumPullListener0);
        this.jPs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubType.SUPER_RES_THM);
        this.jPs.HL(this.jsx);
        this.jPs.start();
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
        __monitor_enter(this);
        __monitor_exit(this);
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0, int v, Storage dataCameraSetStorageInfo$Storage0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0, Storage dataCameraSetStorageInfo$Storage0) {
        synchronized(this) {
            this.cancel();
            if(this.jPp == null) {
                this.jPp = new DJIFileListLoader();
            }
            this.jPp.dhQ();
            this.jPp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumInterface$DJIAlbumPullListener0);
            this.jPp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraSetStorageInfo$Storage0);
            this.jPp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType.OFDM);
            this.jPp.HL(this.jsx);
            this.jPp.HF(-1);
            this.jPp.start();
        }
    }

    @Override  // dji.logic.album.manager.DJIAlbumCacheInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumDirInfo dJIAlbumDirInfo0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumCacheInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, Filter dataRequestList$Filter0, Storage dataCameraSetStorageInfo$Storage0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
        this.cancel();
        if(this.jPp == null) {
            this.jPp = new DJIFileListLoader();
        }
        this.jPp.dhQ();
        this.jPp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumInterface$DJIAlbumPullListener0);
        this.jPp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType.CAMERA);
        this.jPp.HL(this.jsx);
        this.jPp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraSetStorageInfo$Storage0);
        this.jPp.HF(v1);
        this.jPp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataRequestList$Filter0);
        this.jPp.HG(v2);
        this.jPp.HH(v3);
        this.jPp.start(v);
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0, int v) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0, int v, Storage dataCameraSetStorageInfo$Storage0) {
        synchronized(this) {
            this.cancel();
            if(this.jPp == null) {
                this.jPp = new DJIFileListLoader();
            }
            this.jPp.dhQ();
            this.jPp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumInterface$DJIAlbumPullListener0);
            this.jPp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraSetStorageInfo$Storage0);
            this.jPp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType.OFDM);
            this.jPp.HL(this.jsx);
            this.jPp.HF(-1);
            this.jPp.start(v);
        }
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0, Storage dataCameraSetStorageInfo$Storage0) {
        synchronized(this) {
            this.cancel();
            if(this.jPp == null) {
                this.jPp = new DJIFileListLoader();
            }
            this.jPp.dhQ();
            this.jPp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumInterface$DJIAlbumPullListener0);
            this.jPp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType.CAMERA);
            this.jPp.HL(this.jsx);
            this.jPp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraSetStorageInfo$Storage0);
            this.jPp.HF(-1);
            this.jPp.start();
        }
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    private void cancel() {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void cancelTask() {
    }

    @Override  // dji.logic.album.manager.DJIAlbumCacheInterface
    public void dhH() {
    }

    @Override  // dji.logic.album.manager.DJIAlbumCacheInterface
    public void dhI() {
    }
}

