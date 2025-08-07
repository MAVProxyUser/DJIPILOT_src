package dji.logic.album.manager;

import dji.logic.album.manager.litchis.DJIFileListLoader;
import dji.logic.album.manager.litchis.DJIFileLoader;
import dji.logic.album.manager.litchis.DJIFileNailLoader;
import dji.logic.album.model.DJIAlbumDirInfo;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.config.litchis.DataConfig.SubType;
import dji.midware.data.model.P3.DataCameraSetStorageInfo.Storage;
import dji.midware.data.model.litchis.DataRequestList.Filter;
import java.util.ArrayList;

class DJIAlbumManagerDefault extends DJIAlbumManager {
    DJIFileListLoader jPp;
    DJIFileNailLoader jPq;
    DJIFileLoader jPr;

    @Override  // dji.logic.album.manager.DJIAlbumManager
    public void Destroy() {
        if(this.jPp != null) {
            this.jPp = null;
        }
        if(this.jPq != null) {
            this.jPq = null;
        }
        if(this.jPr != null) {
            this.jPr = null;
        }
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
        synchronized(this) {
            this.cancel();
            if(this.jPr == null) {
                this.jPr = new DJIFileLoader();
            }
            this.jPr.Wwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, dJIAlbumInterface$DJIAlbumPullListener0);
            this.jPr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubType.Pano);
            this.jPr.HL(this.jsx);
            this.jPr.start();
        }
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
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
        synchronized(this) {
            this.cancel();
            if(this.jPq == null) {
                this.jPq = new DJIFileNailLoader();
            }
            this.jPq.Wwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, dJIAlbumInterface$DJIAlbumPullListener0);
            this.jPq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubType.THM);
            this.jPq.HL(this.jsx);
            this.jPq.start();
        }
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
        this.cancel();
        if(this.jPq == null) {
            this.jPq = new DJIFileNailLoader();
        }
        this.jPq.Wwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, dJIAlbumInterface$DJIAlbumPullListener0);
        this.jPq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubType.SUPER_RES_THM);
        this.jPq.HL(this.jsx);
        this.jPq.start();
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
        this.cancel();
        if(this.jPq == null) {
            this.jPq = new DJIFileNailLoader();
        }
        this.jPq.Wwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, dJIAlbumInterface$DJIAlbumPullListener0);
        this.jPq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubType.Pano);
        this.jPq.start();
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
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
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
        synchronized(this) {
            this.cancel();
            if(this.jPp == null) {
                this.jPp = new DJIFileListLoader();
            }
            this.jPp.dhQ();
            this.jPp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumInterface$DJIAlbumPullListener0);
            this.jPp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType.CAMERA);
            this.jPp.HL(this.jsx);
            this.jPp.start();
        }
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0, int v) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0, int v, Storage dataCameraSetStorageInfo$Storage0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0, Storage dataCameraSetStorageInfo$Storage0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    private void cancel() {
        DJIFileListLoader dJIFileListLoader0 = this.jPp;
        if(dJIFileListLoader0 != null) {
            dJIFileListLoader0.qn(false);
        }
        DJIFileNailLoader dJIFileNailLoader0 = this.jPq;
        if(dJIFileNailLoader0 != null) {
            dJIFileNailLoader0.qn(false);
        }
        DJIFileLoader dJIFileLoader0 = this.jPr;
        if(dJIFileLoader0 != null) {
            dJIFileLoader0.qn(false);
        }
    }

    @Override  // dji.logic.album.manager.DJIAlbumInterface
    public void cancelTask() {
        synchronized(this) {
            this.cancel();
        }
    }

    @Override  // dji.logic.album.manager.DJIAlbumCacheInterface
    public void dhH() {
    }

    @Override  // dji.logic.album.manager.DJIAlbumCacheInterface
    public void dhI() {
    }
}

