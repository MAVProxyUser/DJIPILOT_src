package com.dji.industry.pilot.missionflight.utils.kml;

import android.content.Context;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class KMLZipHelper {
    private static String TAG;

    static {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) throws Exception {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, ZipOutputStream zipOutputStream0) throws Exception {
        if(zipOutputStream0 == null) {
            return;
        }
        File file0 = new File(s + s1);
        if(file0.isFile()) {
            ZipEntry zipEntry0 = new ZipEntry(s1);
            InputStream inputStream0 = DocumentsUtils.Wwwwwwwwwwwwwwwwwwwwwwwww(context0, file0);
            zipOutputStream0.putNextEntry(zipEntry0);
            byte[] arr_b = new byte[0x1000];
            while(true) {
                int v1 = inputStream0.read(arr_b);
                if(v1 == -1) {
                    break;
                }
                zipOutputStream0.write(arr_b, 0, v1);
            }
            zipOutputStream0.closeEntry();
            return;
        }
        String[] arr_s = file0.list();
        if(arr_s.length <= 0) {
            zipOutputStream0.putNextEntry(new ZipEntry(s1 + File.separator));
            zipOutputStream0.closeEntry();
        }
        for(int v = 0; v < arr_s.length; ++v) {
            KMLZipHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, s, s1 + File.separator + arr_s[v], zipOutputStream0);
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, List list0, String s) throws Exception {
    }
}

