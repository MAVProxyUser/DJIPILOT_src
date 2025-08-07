package dji.logic.album.manager;

import dji.logic.album.model.DJIAlbumDirInfo;

public abstract class DJIAlbumManager implements DJIAlbumCacheInterface, DJIAlbumInterface {
    protected boolean jPn;
    protected DJIAlbumDirInfo jPo;
    protected int jsx;

    public abstract void Destroy();

    public DJIAlbumManager HD(int v) {
    }
}

