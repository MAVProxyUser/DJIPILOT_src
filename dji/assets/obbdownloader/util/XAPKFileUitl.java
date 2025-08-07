package dji.assets.obbdownloader.util;

import android.content.Context;
import com.google.android.vending.expansion.downloader.Helpers;
import dji.assets.obbdownloader.common.XAPKFile;

public class XAPKFileUitl {
    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, XAPKFile[] arr_xAPKFile) {
        if(arr_xAPKFile.length == 0) {
            return false;
        }
        for(int v = 0; v < arr_xAPKFile.length; ++v) {
            XAPKFile xAPKFile0 = arr_xAPKFile[v];
            if(!Helpers.doesFileExist(context0, Helpers.getExpansionAPKFileName(context0, xAPKFile0.iSH, xAPKFile0.iSI), xAPKFile0.iSJ, "N/A", false)) {
                return false;
            }
        }
        return true;
    }

    public static XAPKFile[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XAPKFile[] arr_xAPKFile) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, XAPKFile[] arr_xAPKFile) {
    }

    public static XAPKFile[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XAPKFile[] arr_xAPKFile) {
        for(int v = 0; v < arr_xAPKFile.length; ++v) {
            XAPKFile xAPKFile0 = arr_xAPKFile[v];
            if(xAPKFile0.iSH) {
                return new XAPKFile[]{xAPKFile0};
            }
        }
        return new XAPKFile[0];
    }
}

