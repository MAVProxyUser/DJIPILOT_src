package dji.pilot.flyforbid;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class ZipHelper {
    private static String TAG;
    private static ZipHelper lxn;

    static {
    }

    public ArrayList ectract(String s, String s1) {
    }

    public static ZipHelper getInstance() {
    }

    public void unZip(Context context0, byte[] arr_b) {
    }

    private void zipCompress(ZipOutputStream zipOutputStream0, File file0, String s, BufferedOutputStream bufferedOutputStream0, boolean z) throws Exception {
        if(file0.isDirectory()) {
            File[] arr_file = file0.listFiles();
            if(arr_file.length == 0) {
                zipOutputStream0.putNextEntry(new ZipEntry(s + "/"));
            }
            for(int v = 0; v < arr_file.length; ++v) {
                this.zipCompress(zipOutputStream0, arr_file[v], s + "/" + arr_file[v].getName(), bufferedOutputStream0, z);
            }
        }
        else {
            zipOutputStream0.putNextEntry(new ZipEntry(s));
            FileInputStream fileInputStream0 = new FileInputStream(file0);
            BufferedInputStream bufferedInputStream0 = new BufferedInputStream(fileInputStream0);
            while(true) {
                int v1 = bufferedInputStream0.read();
                if(v1 == -1) {
                    break;
                }
                bufferedOutputStream0.write(v1);
            }
            bufferedInputStream0.close();
            fileInputStream0.close();
            if(z) {
                file0.delete();
            }
        }
    }

    public void zipCompress(File file0, File file1, boolean z) throws Exception {
    }
}

