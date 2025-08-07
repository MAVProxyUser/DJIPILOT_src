package dji.midware.media;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SaveLogHelper {
    private static final String TAG;
    private Handler handler;
    private Handler.Callback handlerCallback;
    private long interval;
    private static final int kSc;
    private static final int kSd;
    private StringBuffer kSe;
    private DateFormat kSf;
    private String name;

    public SaveLogHelper(String s, long v) {
    }

    public SaveLogHelper(String s, long v, Looper looper0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SaveLogHelper saveLogHelper0) {
        return saveLogHelper0.name;
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SaveLogHelper saveLogHelper0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SaveLogHelper saveLogHelper0) {
    }

    static StringBuffer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SaveLogHelper saveLogHelper0) {
    }

    private String getTimeString() {
        if(this.kSf == null) {
            this.kSf = new SimpleDateFormat("HHmmss");
        }
        return this.kSf.format(new Date());
    }

    public void log(String s) {
    }

    class dji.midware.media.SaveLogHelper.1 implements Handler.Callback {
        final SaveLogHelper kSg;

        dji.midware.media.SaveLogHelper.1(SaveLogHelper saveLogHelper0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }

}

