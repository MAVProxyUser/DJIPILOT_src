package dji.midware.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.documentfile.provider.DocumentFile;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

public class FileStreamCopyController {
    class StopStreamCopyTask extends Thread {
        final FileStreamCopyController lqs;
        private Object lqt;
        private int lqu;

        public StopStreamCopyTask(Object object0, int v) {
            this.lqt = object0;
            this.lqu = v;
        }

        @Override
        public void run() {
        }
    }

    private static final int MSG_STOP;
    private static final String TAG;
    private boolean isPaused;
    private static final int jRm;
    private static final int lqj;
    private static final int lqk;
    private File lql;
    private FileInputStream lqm;
    private HandlerThread lqn;
    private Handler lqo;
    private byte[] lqp;
    private boolean lqq;
    private int lqr;
    private OutputStream outputStream;

    public FileStreamCopyController(String s) {
    }

    public void PK() {
        this.dJi();
        this.lqn = new HandlerThread("FileStreamCopyController_observingThread");
        this.lqn.start();
        this.lqo = new Handler(this.lqn.getLooper()) {
            final FileStreamCopyController lqs;

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        };
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileStreamCopyController fileStreamCopyController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileStreamCopyController fileStreamCopyController0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DocumentFile documentFile0) {
        this.dBu();
        if(documentFile0 != null) {
            documentFile0.delete();
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutputStream outputStream0) {
    }

    static FileInputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileStreamCopyController fileStreamCopyController0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v) throws IOException {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileStreamCopyController fileStreamCopyController0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileStreamCopyController fileStreamCopyController0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileOutputStream fileOutputStream0) {
        this.outputStream = fileOutputStream0;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileStreamCopyController fileStreamCopyController0, boolean z) throws IOException {
    }

    static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileStreamCopyController fileStreamCopyController0) {
    }

    static FileInputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileStreamCopyController fileStreamCopyController0, FileInputStream fileInputStream0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DocumentFile documentFile0, int v, boolean z) throws IOException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RandomAccessFile randomAccessFile0, int v) throws IOException {
    }

    public void dBu() {
    }

    public void dJi() {
    }

    private void dJj() {
    }

    public boolean isRunning() {
        return this.lqo != null;
    }

    public void pause() {
    }

    public void resume() {
    }

    private int vm(boolean z) throws IOException {
    }

    private void zG(String s) throws IOException {
    }
}

