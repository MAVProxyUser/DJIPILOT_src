package dji.midware.media.transcode.offline;

import dji.midware.media.MediaLogger;
import dji.midware.media.metadata.VideoRecordInfo;

public abstract class TranscoderBase implements TranscoderInterface {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TranscoderStatus extends Enum {
        public static final enum TranscoderStatus STANDBY;
        public static final enum TranscoderStatus TRANSCODING;
        private static final TranscoderStatus[] lft;

        static {
        }

        private TranscoderStatus(String s, int v) {
        }

        public static TranscoderStatus valueOf(String s) {
            return (TranscoderStatus)Enum.valueOf(TranscoderStatus.class, s);
        }

        public static TranscoderStatus[] values() {
        }
    }

    protected int jsp;
    protected TranscoderListener kQW;
    protected static boolean lfm;
    protected String lfn;
    protected String lfo;
    protected VideoRecordInfo lfp;
    protected Object lfq;
    protected TranscoderStatus lfr;
    protected Object lfs;

    static {
    }

    protected void G(String s, String s1) {
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranscoderListener transcoderListener0) {
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, TranscoderListener transcoderListener0) {
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderInterface
    public String dAE() {
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderInterface
    public int dAF() {
        return this.jsp;
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderInterface
    public boolean dAG() {
    }

    abstract String dCQ();

    protected abstract void dFc();

    protected void dFj() {
    }

    protected void dFk() {
    }

    protected void dFl() {
    }

    protected void dFm() {
    }

    protected void dFn() {
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderInterface
    public void onDestroy() {
    }

    protected abstract void onStart();

    @Override  // dji.midware.media.transcode.offline.TranscoderInterface
    public void stop() {
        Object object0 = this.lfs;
        synchronized(object0) {
            if(this.lfr == TranscoderStatus.TRANSCODING) {
                MediaLogger.z(this.dCQ(), "status=" + this.lfr + " event=STOP");
                this.dFc();
                this.lfr = TranscoderStatus.STANDBY;
            }
        }
        Object object1 = this.lfq;
        synchronized(object1) {
            if(this.kQW == null) {
                MediaLogger.yQ("Transcoder is stopped when UI is inactive");
            }
            else {
                MediaLogger.yQ("Transcoder is stopped when UI is active");
            }
            return;
        }
    }
}

