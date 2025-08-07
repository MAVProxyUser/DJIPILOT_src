package dji.midware.media.HD;

import dji.midware.media.MediaLogger;
import dji.midware.media.metadata.VideoMetadataManager;
import dji.midware.media.metadata.VideoRecordInfo;
import dji.midware.media.transcode.offline.TranscoderInterface;
import dji.midware.media.transcode.offline.TranscoderListener;
import java.util.Vector;

public class HDConvTest implements TranscoderInterface {
    public class TestFileExistCallBack implements CallBackGetHD {
        final HDConvTest kQX;
        public int kQY;

        @Override  // dji.midware.media.HD.HDConversion$CallBackGetHD
        public void Wwwwwwwwwwwwwwwwww(Exception exception0) {
        }

        @Override  // dji.midware.media.HD.HDConversion$CallBackGetHD
        public void onProgress(int v) {
        }

        @Override  // dji.midware.media.HD.HDConversion$CallBackGetHD
        public void onStart() {
        }

        @Override  // dji.midware.media.HD.HDConversion$CallBackGetHD
        public void onSuccess() {
        }
    }

    TranscoderListener kQW;

    @Override  // dji.midware.media.transcode.offline.TranscoderInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranscoderListener transcoderListener0) {
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, TranscoderListener transcoderListener0) {
        this.kQW = transcoderListener0;
        try {
            new VideoRecordInfo().load(s.replace(".h264", ".info"));
            Vector vector0 = new Vector();
            VideoRecordInfo videoRecordInfo0 = new VideoRecordInfo();
            videoRecordInfo0.Rm(0);
            videoRecordInfo0.Rl(10000);
            VideoRecordInfo videoRecordInfo1 = new VideoRecordInfo();
            videoRecordInfo1.Rm(15000);
            videoRecordInfo1.Rl(25000);
            HDConversion.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(vector0, VideoMetadataManager.dBQ(), new CallBackGetHD() {
                final HDConvTest kQX;

                @Override  // dji.midware.media.HD.HDConversion$CallBackGetHD
                public void Wwwwwwwwwwwwwwwwww(Exception exception0) {
                }

                @Override  // dji.midware.media.HD.HDConversion$CallBackGetHD
                public void onProgress(int v) {
                }

                @Override  // dji.midware.media.HD.HDConversion$CallBackGetHD
                public void onStart() {
                }

                @Override  // dji.midware.media.HD.HDConversion$CallBackGetHD
                public void onSuccess() {
                }
            });
        }
        catch(Exception exception0) {
            MediaLogger.Wwwwwwwwwwwwwwwww(exception0);
            transcoderListener0.onFailure(exception0);
        }
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderInterface
    public String dAE() {
        return null;
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderInterface
    public int dAF() {
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderInterface
    public boolean dAG() {
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderInterface
    public void onDestroy() {
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderInterface
    public void stop() {
    }
}

