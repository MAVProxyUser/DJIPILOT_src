package dji.dbox.upgrade.p4.utils;

import android.util.Log;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.server.DJIUpServerManager.TarCallBack;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xeustechnologies.jtar.TarEntry;
import org.xeustechnologies.jtar.TarOutputStream;

public class DJITarUtils {
    public interface Callback {
        void Wwwwwwwwwwwwwwwwwww(Exception arg1);

        void cPB();
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Callback dJITarUtils$Callback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, ArrayList arrayList0, TarCallBack dJIUpServerManager$TarCallBack0, Callback dJITarUtils$Callback0) {
        BufferedInputStream bufferedInputStream0;
        Iterator iterator1;
        int v2;
        long v1;
        Throwable throwable1;
        TarOutputStream tarOutputStream2;
        Callback dJITarUtils$Callback1;
        TarOutputStream tarOutputStream1;
        String s3;
        String s2 = s1;
        TarOutputStream tarOutputStream0 = null;
        try {
            s3 = s + ".b";
            DJIUpConstants.LOGD("tar", "tarFiles outpath=" + s3);
            File file0 = new File(s3);
            if(!file0.exists()) {
                file0.createNewFile();
            }
            tarOutputStream1 = new TarOutputStream(new BufferedOutputStream(new FileOutputStream(s3)));
        }
        catch(IOException iOException0) {
            dJITarUtils$Callback1 = dJITarUtils$Callback0;
            tarOutputStream2 = null;
            goto label_82;
        }
        catch(Throwable throwable0) {
            throwable1 = throwable0;
            tarOutputStream1 = null;
            goto label_103;
        }
        try {
            DJIUpConstants.LOGD("tar", "tarFiles dirpath=" + s2);
            File file1 = new File(s2);
            if(!file1.exists()) {
                file1.createNewFile();
            }
            Iterator iterator0 = arrayList0.iterator();
            long v;
            for(v = 0L; true; v += (s4.contains("/") ? new File(s4) : new File(s2, s4)).length()) {
                boolean z = iterator0.hasNext();
                if(!z) {
                    break;
                }
                Object object0 = iterator0.next();
                String s4 = (String)object0;
                DJIUpConstants.LOGD("tar", "tarFiles name=" + s4);
            }
            Log.d("tar", "tar totalSize=" + v);
            v1 = 0L;
            v2 = 0;
            iterator1 = arrayList0.iterator();
            while(true) {
            label_34:
                if(!iterator1.hasNext()) {
                    goto label_73;
                }
                Object object1 = iterator1.next();
                String s5 = (String)object1;
                DJIUpConstants.LOGD("tar", "tarFiles name=" + s5);
                File file2 = s5.contains("/") ? new File(s5) : new File(s2, s5);
                tarOutputStream1.putNextEntry(new TarEntry(file2, file2.getName()));
                bufferedInputStream0 = new BufferedInputStream(new FileInputStream(file2));
                break;
            }
        }
        catch(IOException iOException0) {
            goto label_78;
        }
        catch(Throwable throwable2) {
            goto label_101;
        }
        try {
            byte[] arr_b = new byte[0x200000];
            while(true) {
                int v3 = bufferedInputStream0.read(arr_b);
                if(v3 == -1) {
                    break;
                }
                Log.d("tar", "tar read=" + System.currentTimeMillis());
                ++v2;
                tarOutputStream1.write(arr_b, 0, v3);
                Log.d("tar", "tar write=" + System.currentTimeMillis());
                v1 += (long)v3;
                int v4 = Math.round(((float)v1) * 100.0f / ((float)v));
                if(v2 % 5 == 0) {
                    dJIUpServerManager$TarCallBack0.onZipProgress(v4);
                }
                Log.d("tar", "tar count=" + v3 + " " + System.currentTimeMillis());
                arr_b = arr_b;
                s3 = s3;
                iterator1 = iterator1;
            }
            tarOutputStream1.flush();
            bufferedInputStream0.close();
        }
        catch(IOException iOException0) {
            tarOutputStream2 = bufferedInputStream0;
            tarOutputStream0 = tarOutputStream1;
            dJITarUtils$Callback1 = dJITarUtils$Callback0;
            goto label_82;
        }
        catch(Throwable throwable2) {
            tarOutputStream0 = bufferedInputStream0;
            goto label_101;
        }
        tarOutputStream0 = bufferedInputStream0;
        s3 = s3;
        s2 = s1;
        iterator1 = iterator1;
        goto label_34;
        try {
        label_73:
            tarOutputStream1.close();
            Log.d("tar", "renameOK " + new File(s3).renameTo(new File(s)));
            dJITarUtils$Callback0.cPB();
            goto label_118;
        }
        catch(IOException iOException0) {
        }
        catch(Throwable throwable2) {
            goto label_101;
        }
    label_78:
        dJITarUtils$Callback1 = dJITarUtils$Callback0;
        tarOutputStream2 = tarOutputStream0;
        tarOutputStream0 = tarOutputStream1;
        try {
        label_82:
            dJITarUtils$Callback1.Wwwwwwwwwwwwwwwwwww(iOException0);
            iOException0.printStackTrace();
        }
        catch(Throwable throwable3) {
            throwable1 = throwable3;
            tarOutputStream1 = tarOutputStream0;
            tarOutputStream0 = tarOutputStream2;
            goto label_103;
        }
        if(tarOutputStream0 != null) {
            try {
                tarOutputStream0.close();
            }
            catch(IOException iOException1) {
                iOException1.printStackTrace();
            }
        }
        if(tarOutputStream2 != null) {
            try {
                ((BufferedInputStream)tarOutputStream2).close();
            }
            catch(IOException iOException2) {
                iOException2.printStackTrace();
                return;
            }
            return;
        label_101:
            throwable1 = throwable2;
        label_103:
            if(tarOutputStream1 != null) {
                try {
                    tarOutputStream1.close();
                    goto label_110;
                }
                catch(IOException iOException3) {
                }
                iOException3.printStackTrace();
            }
        label_110:
            if(tarOutputStream0 != null) {
                try {
                    ((BufferedInputStream)tarOutputStream0).close();
                    throw throwable1;
                }
                catch(IOException iOException4) {
                }
                iOException4.printStackTrace();
            }
            throw throwable1;
            try {
            label_118:
                tarOutputStream1.close();
            }
            catch(IOException iOException5) {
                iOException5.printStackTrace();
            }
            if(tarOutputStream0 != null) {
                try {
                    ((BufferedInputStream)tarOutputStream0).close();
                }
                catch(IOException iOException2) {
                    iOException2.printStackTrace();
                }
                return;
            }
        }
    }
}

