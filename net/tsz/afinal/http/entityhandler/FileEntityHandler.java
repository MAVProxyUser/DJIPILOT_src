package net.tsz.afinal.http.entityhandler;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.HttpEntity;

public class FileEntityHandler {
    private boolean mStop;

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HttpEntity httpEntity0, EntityCallBack entityCallBack0, String s, boolean z) throws IOException {
        FileOutputStream fileOutputStream0;
        if(!TextUtils.isEmpty(s) && s.trim().length() != 0) {
            Object object0 = new File(s);
            if(!((File)object0).exists()) {
                ((File)object0).createNewFile();
            }
            if(this.mStop) {
                return object0;
            }
            long v = 0L;
            if(z) {
                v = ((File)object0).length();
                fileOutputStream0 = new FileOutputStream(s, true);
            }
            else {
                fileOutputStream0 = new FileOutputStream(s);
            }
            if(this.mStop) {
                return object0;
            }
            InputStream inputStream0 = httpEntity0.getContent();
            long v1 = httpEntity0.getContentLength() + v;
            if(v < v1 && !this.mStop) {
                byte[] arr_b = new byte[0x400];
                while(!this.mStop && v < v1) {
                    int v2 = inputStream0.read(arr_b, 0, 0x400);
                    if(v2 <= 0) {
                        break;
                    }
                    fileOutputStream0.write(arr_b, 0, v2);
                    v += (long)v2;
                    entityCallBack0.callBack(v1, v, false);
                }
                entityCallBack0.callBack(v1, v, true);
                if(!this.mStop || v >= v1) {
                    return object0;
                }
                throw new IOException("user stop download thread");
            }
            return object0;
        }
        return null;
    }

    public boolean isStop() {
    }

    public void setStop(boolean z) {
    }
}

