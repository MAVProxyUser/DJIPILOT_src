package dji.midware.interfaces;

import android.media.MediaFormat;
import java.nio.ByteBuffer;

public interface YuvDataCallback {
    void onYuvDataReceived(MediaFormat arg1, ByteBuffer arg2, int arg3, int arg4, int arg5);
}

