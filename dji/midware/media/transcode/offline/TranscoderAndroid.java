package dji.midware.media.transcode.offline;

import android.util.Log;
import dji.midware.media.MediaLogger;
import dji.midware.natives.FPVController;
import java.io.File;

public class TranscoderAndroid extends TranscoderBase implements TranscoderInterface, Runnable {
    public static String TAG;
    private EncoderMuxer lfc;
    public OfflineDecoder lfj;
    private H264FileLoader lfk;

    static {
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderBase
    String dCQ() {
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderBase
    protected void dFc() {
    }

    private void dFd() {
        File file0 = new File(this.lfo + ".tmp");
        if(file0.exists()) {
            if(!file0.delete()) {
                Log.e(TranscoderAndroid.TAG, "Temp output File not deleted");
                return;
            }
            Log.i(TranscoderAndroid.TAG, "Temp output File has been deleted");
        }
    }

    private boolean dFe() {
    }

    private boolean dFf() {
    }

    private void dFg() {

        class dji.midware.media.transcode.offline.TranscoderAndroid.1 implements ProgressListener {
            final TranscoderAndroid lfl;

            dji.midware.media.transcode.offline.TranscoderAndroid.1(TranscoderAndroid transcoderAndroid0) {
            }

            @Override  // dji.midware.media.transcode.offline.H264FileLoader$ProgressListener
            public void onProgress(int v) {
            }
        }

    }

    private void dFh() {
    }

    private void dFi() {
    }

    private void onComplete() {
        while(FPVController.native_getQueueSize() != 0) {
            Log.i(TranscoderAndroid.TAG, "the queue size of FPVController is " + FPVController.native_getQueueSize());
            try {
                Thread.sleep(50L);
                continue;
            }
            catch(InterruptedException unused_ex) {
            }
            Log.e(TranscoderAndroid.TAG, "sleeping thread is interrupted when waiting for the FPVController to flush its queue");
        }
        this.dFj();
        this.dFi();
        Object object0 = this.lfq;
        synchronized(object0) {
            if(this.kQW != null) {
                this.kQW.onProgress(100);
            }
        }
        if(this.dFe()) {
            this.dFm();
            this.dFn();
            this.dFk();
        }
        else {
            MediaLogger.yQ("change file name failure");
        }
        Object object1 = this.lfq;
        synchronized(object1) {
            if(this.kQW == null) {
                MediaLogger.z("Background transcode", "transcoding completion when UI is Inactive");
            }
            else {
                this.kQW.onSuccess();
                MediaLogger.z("Background transcode", "transcoding completion when UI is active");
            }
            return;
        }
    }

    @Override  // dji.midware.media.transcode.offline.TranscoderBase
    protected void onStart() {
    }

    @Override
    public void run() {
    }
}

