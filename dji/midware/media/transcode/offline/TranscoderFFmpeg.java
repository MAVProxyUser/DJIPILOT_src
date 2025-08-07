package dji.midware.media.transcode.offline;

public class TranscoderFFmpeg extends TranscoderBase implements TranscoderInterface {
    class ThreadFFMpegMonitor extends Thread {
        final TranscoderFFmpeg lfy;

        private ThreadFFMpegMonitor(TranscoderFFmpeg transcoderFFmpeg0) {
        }

        ThreadFFMpegMonitor(TranscoderFFmpeg transcoderFFmpeg0, dji.midware.media.transcode.offline.TranscoderFFmpeg.1 transcoderFFmpeg$10) {
        }

        @Override
        public void run() {
        }
    }

    class TranscodeThread extends Thread {
        final TranscoderFFmpeg lfy;

        private TranscodeThread(TranscoderFFmpeg transcoderFFmpeg0) {
        }

        TranscodeThread(TranscoderFFmpeg transcoderFFmpeg0, dji.midware.media.transcode.offline.TranscoderFFmpeg.1 transcoderFFmpeg$10) {
        }

        @Override
        public void run() {
        }
    }

    public static String TAG;
    private Exception lfu;
    ThreadFFMpegMonitor lfv;
    TranscodeThread lfw;
    boolean lfx;

    static {
    }

    static Exception Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranscoderFFmpeg transcoderFFmpeg0) {
    }

    static Exception Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranscoderFFmpeg transcoderFFmpeg0, Exception exception0) {
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderBase
    String dCQ() {
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderBase
    public void dFc() {
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderBase
    public void onStart() {
        super.G(this.lfn, this.lfo);
        this.lfx = true;
        Object object0 = this.lfq;
        synchronized(object0) {
            if(this.kQW != null) {
                this.kQW.onStart();
            }
        }
        this.lfw = new TranscodeThread(this, null);
        this.lfw.start();
        this.lfv = new ThreadFFMpegMonitor(this, null);
        this.lfv.start();
    }

    class dji.midware.media.transcode.offline.TranscoderFFmpeg.1 {
    }

}

