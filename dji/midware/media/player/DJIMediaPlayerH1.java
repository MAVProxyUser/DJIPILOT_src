package dji.midware.media.player;

import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.manager.h1.DJIMp4StreamLoader.Mp4PreReadListener;
import dji.logic.album.manager.h1.DJIMp4StreamLoader;
import dji.logic.album.manager.litchis.DJIFileStreamLoader.OnCacheFileChangeListener;
import dji.logic.album.manager.litchis.DJIFileStreamLoader.OnCacheRenameListener;
import dji.logic.album.manager.litchis.DJIFileStreamLoader.OnPreparedListener;
import dji.logic.album.model.DJIAlbumFile;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.logic.album.model.DJIAlbumPullErrorType;
import dji.midware.media.mp4.MP4Info;

public class DJIMediaPlayerH1 extends DJIMediaPlayer implements Mp4PreReadListener {
    class VideoThread extends Thread {
        final DJIMediaPlayerH1 lbL;

        private VideoThread(DJIMediaPlayerH1 dJIMediaPlayerH10) {
        }

        VideoThread(DJIMediaPlayerH1 dJIMediaPlayerH10, dji.midware.media.player.DJIMediaPlayerH1.1 dJIMediaPlayerH1$10) {
        }

        @Override
        public void run() {
        }
    }

    private long delay;
    protected DJIAlbumPullListener jRf;
    private DJIMp4StreamLoader lbH;
    private MP4Info lbI;
    private int lbJ;
    private long lbK;

    public DJIMediaPlayerH1(int[] arr_v) {
        super(arr_v);
        this.lbJ = 0;
        this.lbK = 0L;
        this.jRf = new DJIAlbumPullListener() {
            final DJIMediaPlayerH1 lbL;

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onStart() {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onSuccess(Object object0) {
            }
        };
        this.delay = 0L;
        this.lbH = new DJIMp4StreamLoader();
        this.lbH.HL(this.jsx);
    }

    private void Llll(byte[] arr_b) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void RA(int v) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayerH1 dJIMediaPlayerH10) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayerH1 dJIMediaPlayerH10) {
        int v = dJIMediaPlayerH10.lbJ;
        dJIMediaPlayerH10.lbJ = v + 1;
        return v;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayerH1 dJIMediaPlayerH10) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0) {

        class dji.midware.media.player.DJIMediaPlayerH1.2 implements OnCacheFileChangeListener {
            final DJIMediaPlayerH1 lbL;

            dji.midware.media.player.DJIMediaPlayerH1.2(DJIMediaPlayerH1 dJIMediaPlayerH10) {
            }

            @Override  // dji.logic.album.manager.litchis.DJIFileStreamLoader$OnCacheFileChangeListener
            public void L(long v) {
            }
        }


        class dji.midware.media.player.DJIMediaPlayerH1.3 implements OnCacheRenameListener {
            final DJIMediaPlayerH1 lbL;

            dji.midware.media.player.DJIMediaPlayerH1.3(DJIMediaPlayerH1 dJIMediaPlayerH10) {
            }

            @Override  // dji.logic.album.manager.litchis.DJIFileStreamLoader$OnCacheRenameListener
            public void diq() {
            }
        }


        class dji.midware.media.player.DJIMediaPlayerH1.4 implements OnPreparedListener {
            final DJIMediaPlayerH1 lbL;

            dji.midware.media.player.DJIMediaPlayerH1.4(DJIMediaPlayerH1 dJIMediaPlayerH10) {
            }

            @Override  // dji.logic.album.manager.litchis.DJIFileStreamLoader$OnPreparedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
            }
        }

    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayerH1 dJIMediaPlayerH10) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayerH1 dJIMediaPlayerH10, long v) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayerH1 dJIMediaPlayerH10, long v) {
    }

    static MP4Info Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayerH1 dJIMediaPlayerH10) {
        return dJIMediaPlayerH10.lbI;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayerH1 dJIMediaPlayerH10, byte[] arr_b) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected String dDB() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void dDC() {
    }

    protected void dDL() {
    }

    public byte[] dDM() {
    }

    @Override  // dji.logic.album.manager.h1.DJIMp4StreamLoader$Mp4PreReadListener
    public void dhP() {
        this.lbq = 1;
        this.dDD();
        this.startStream();
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    public void onDestroy() {
        DJIMp4StreamLoader dJIMp4StreamLoader0 = this.lbH;
        if(dJIMp4StreamLoader0 != null) {
            dJIMp4StreamLoader0.destroy();
            this.lbH = null;
            this.lbK = 0L;
        }
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    public void pause() {
        if(this.lbq == 0) {
            return;
        }
        this.lbq = 2;
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    public void resume() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    public void seekTo(int v) {
        this.position = v;
        if(this.lbI == null) {
            return;
        }
        this.RA(v);
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    public void start() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayer
    protected void startStream() {
    }
}

