package dji.midware.util;

import java.io.File;
import okio.BufferedSink;
import okio.Okio;
import okio.Sink;

public class FileRecorder {
    private BufferedSink cTE;
    private String filePath;
    private Sink sink;

    public FileRecorder(String s) {
        this.filePath = s;
        try {
            File file0 = new File(this.filePath);
            if(file0.exists()) {
                file0.delete();
            }
            this.sink = Okio.sink(file0);
            this.cTE = Okio.buffer(this.sink);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
    }

    public void Kkkkkkk(byte[] arr_b, int v, int v1) {
    }

    public void release() {
    }
}

