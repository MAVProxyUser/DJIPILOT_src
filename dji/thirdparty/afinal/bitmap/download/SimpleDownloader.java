package dji.thirdparty.afinal.bitmap.download;

import android.util.Log;
import java.io.File;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;

public class SimpleDownloader implements Downloader {
    public class FlushedInputStream extends FilterInputStream {
        public FlushedInputStream(SimpleDownloader simpleDownloader0, InputStream inputStream0) {
        }

        @Override
        public long skip(long v) throws IOException {
        }
    }

    private static final int IO_BUFFER_SIZE;
    private static final String TAG;

    static {
    }

    @Override  // dji.thirdparty.afinal.bitmap.download.Downloader
    public byte[] download(String s) {
        if(s == null) {
            return null;
        }
        if(s.trim().toLowerCase().startsWith("http")) {
            return this.getFromHttp(s);
        }
        if(s.trim().toLowerCase().startsWith("file:")) {
            try {
                File file0 = new File(new URI(s));
                return !file0.exists() || !file0.canRead() ? null : this.getFromFile(file0);
            }
            catch(URISyntaxException uRISyntaxException0) {
                Log.e(SimpleDownloader.TAG, "Error in read from file - " + s + " : " + uRISyntaxException0);
                return null;
            }
            return null;
        }
        File file1 = new File(s);
        return !file1.exists() || !file1.canRead() ? null : this.getFromFile(file1);
    }

    private byte[] getFromFile(File file0) {
    }

    private byte[] getFromHttp(String s) {
    }
}

