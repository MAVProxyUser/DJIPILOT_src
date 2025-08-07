package dji.midware.media.player;

import dji.logic.album.manager.litchis.DJIStreamLoader.OnCacheFileChangeListener;
import dji.logic.album.manager.litchis.DJIStreamLoader.OnCacheRenameListener;
import dji.logic.album.manager.litchis.DJIStreamLoader.OnPreparedListener;
import dji.logic.album.manager.litchis.DJIStreamLoader.OnSeekCompleteListener;
import dji.logic.album.manager.litchis.DJIStreamLoader;
import dji.logic.album.model.DJIAlbumFile;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.midware.parser.plugins.DJIPlaybackChanneParser;

class DJIMediaPlayerLitchix extends DJIMediaPlayer {
    private DJIStreamLoader lbX;
    private volatile boolean lbY;
    private float lbZ;
    private long lca;
    private DJIPlaybackChanneParser lcb;
    boolean lcc;
    boolean lcd;
    long lce;

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void Kkkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void RA(int v) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0) {

        class dji.midware.media.player.DJIMediaPlayerLitchix.1 implements OnPreparedListener {
            final DJIMediaPlayerLitchix lcf;

            dji.midware.media.player.DJIMediaPlayerLitchix.1() {
                DJIMediaPlayerLitchix.this = dJIMediaPlayerLitchix0;
                super();
            }

            @Override  // dji.logic.album.manager.litchis.DJIStreamLoader$OnPreparedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
            }
        }


        class dji.midware.media.player.DJIMediaPlayerLitchix.2 implements OnSeekCompleteListener {
            final DJIMediaPlayerLitchix lcf;

            dji.midware.media.player.DJIMediaPlayerLitchix.2(DJIMediaPlayerLitchix dJIMediaPlayerLitchix0) {
            }

            @Override  // dji.logic.album.manager.litchis.DJIStreamLoader$OnSeekCompleteListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
            }
        }


        class dji.midware.media.player.DJIMediaPlayerLitchix.3 implements OnCacheFileChangeListener {
            final DJIMediaPlayerLitchix lcf;

            dji.midware.media.player.DJIMediaPlayerLitchix.3(DJIMediaPlayerLitchix dJIMediaPlayerLitchix0) {
            }

            @Override  // dji.logic.album.manager.litchis.DJIStreamLoader$OnCacheFileChangeListener
            public void L(long v) {
            }
        }


        class dji.midware.media.player.DJIMediaPlayerLitchix.4 implements OnCacheRenameListener {
            final DJIMediaPlayerLitchix lcf;

            dji.midware.media.player.DJIMediaPlayerLitchix.4(DJIMediaPlayerLitchix dJIMediaPlayerLitchix0) {
            }

            @Override  // dji.logic.album.manager.litchis.DJIStreamLoader$OnCacheRenameListener
            public void diq() {
            }
        }

    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayerLitchix dJIMediaPlayerLitchix0, long v) {
    }

    static DJIStreamLoader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayerLitchix dJIMediaPlayerLitchix0) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected String dDB() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void dDC() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void dDJ() {
        synchronized(this) {
            if(!this.lbY) {
                super.dDJ();
            }
        }
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void dDK() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    public void onDestroy() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    public void pause() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    public void resume() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void startStream() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    public void stop() {
    }
}

