package dji.midware.media.player;

import dji.logic.album.manager.litchis.DJIFileStreamLoader.OnCacheFileChangeListener;
import dji.logic.album.manager.litchis.DJIFileStreamLoader.OnCacheRenameListener;
import dji.logic.album.manager.litchis.DJIFileStreamLoader.OnPreparedListener;
import dji.logic.album.manager.litchis.DJIFileStreamLoader.OnSeekCompleteListener;
import dji.logic.album.manager.litchis.DJIFileStreamLoader;
import dji.logic.album.model.DJIAlbumFile;
import dji.logic.album.model.DJIAlbumFileInfo;

class DJIMediaPlayerLitchis extends DJIMediaPlayer {
    private DJIFileStreamLoader lbV;

    public DJIMediaPlayerLitchis(int[] arr_v) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void RA(int v) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0) {

        class dji.midware.media.player.DJIMediaPlayerLitchis.1 implements OnPreparedListener {
            final DJIMediaPlayerLitchis lbW;

            dji.midware.media.player.DJIMediaPlayerLitchis.1(DJIMediaPlayerLitchis dJIMediaPlayerLitchis0) {
            }

            @Override  // dji.logic.album.manager.litchis.DJIFileStreamLoader$OnPreparedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
            }
        }


        class dji.midware.media.player.DJIMediaPlayerLitchis.2 implements OnSeekCompleteListener {
            final DJIMediaPlayerLitchis lbW;

            dji.midware.media.player.DJIMediaPlayerLitchis.2(DJIMediaPlayerLitchis dJIMediaPlayerLitchis0) {
            }

            @Override  // dji.logic.album.manager.litchis.DJIFileStreamLoader$OnSeekCompleteListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
            }
        }


        class dji.midware.media.player.DJIMediaPlayerLitchis.3 implements OnCacheFileChangeListener {
            final DJIMediaPlayerLitchis lbW;

            dji.midware.media.player.DJIMediaPlayerLitchis.3() {
                DJIMediaPlayerLitchis.this = dJIMediaPlayerLitchis0;
                super();
            }

            @Override  // dji.logic.album.manager.litchis.DJIFileStreamLoader$OnCacheFileChangeListener
            public void L(long v) {
                DJIMediaPlayerLitchis.this.lbp = v;
                if(DJIMediaPlayerLitchis.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayerLitchis.this).isCached()) {
                    DJIMediaPlayerLitchis.this.lbm = DJIMediaPlayerLitchis.this.duration;
                    return;
                }
                long v1 = DJIMediaPlayerLitchis.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayerLitchis.this).din() + DJIMediaPlayerLitchis.this.lbp;
                if(DJIMediaPlayerLitchis.this.jsl.length > 0L) {
                    DJIMediaPlayerLitchis.this.lbm = (int)(((float)v1) * 1.0f / ((float)DJIMediaPlayerLitchis.this.jsl.length) * ((float)DJIMediaPlayerLitchis.this.duration));
                    return;
                }
                DJIMediaPlayerLitchis.this.lbm = (int)(((float)v1) * 1.0f / 262144.0f);
            }
        }


        class dji.midware.media.player.DJIMediaPlayerLitchis.4 implements OnCacheRenameListener {
            final DJIMediaPlayerLitchis lbW;

            dji.midware.media.player.DJIMediaPlayerLitchis.4(DJIMediaPlayerLitchis dJIMediaPlayerLitchis0) {
            }

            @Override  // dji.logic.album.manager.litchis.DJIFileStreamLoader$OnCacheRenameListener
            public void diq() {
            }
        }

    }

    static DJIFileStreamLoader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayerLitchis dJIMediaPlayerLitchis0) {
        return dJIMediaPlayerLitchis0.lbV;
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected String dDB() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void dDC() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void dDK() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    public void onDestroy() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void startStream() {
    }
}

