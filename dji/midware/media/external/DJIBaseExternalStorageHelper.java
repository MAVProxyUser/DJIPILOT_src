package dji.midware.media.external;

import android.net.Uri;
import androidx.documentfile.provider.DocumentFile;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.util.FileStreamCopyController;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;

public abstract class DJIBaseExternalStorageHelper {
    private static final String TAG;
    protected String filePath;
    protected DocumentFile kTP;
    protected FileStreamCopyController kTQ;
    protected OutputStream kTR;

    protected DJIBaseExternalStorageHelper(String s) {
    }

    public DJIBaseExternalStorageHelper(String s, DocumentFile documentFile0) {
        this(s);
        this.kTP = documentFile0;
        try {
            Uri uri0 = documentFile0.getUri();
            this.kTR = ServiceManager.getContext().getContentResolver().openOutputStream(uri0);
        }
        catch(FileNotFoundException fileNotFoundException0) {
            fileNotFoundException0.printStackTrace();
        }
    }

    public void aD(boolean z) {
    }

    public void dBu() {
    }

    protected int dBv() throws IOException {
    }

    public void pause() {
        FileStreamCopyController fileStreamCopyController0 = this.kTQ;
        if(fileStreamCopyController0 != null) {
            fileStreamCopyController0.pause();
        }
    }

    public void resume() {
    }

    public void start() {
    }
}

