package com.dji.diagnostic.util;

import com.dji.diagnostic.log.processor.LogProcessModel;
import com.dji.diagnostic.log.processor.download.task.DownloadTask;
import com.dji.diagnostic.log.processor.upload.task.UploadTask;
import dji.common.error.DJIError;
import java.text.SimpleDateFormat;

public class InnerUtil {
    private static final boolean caC;
    public static String caD;
    public static String caE;
    private static String caF;
    private static String caG;
    private static String caH;
    private static String caI;
    private static final String caJ;
    private static final SimpleDateFormat caK;

    static {
    }

    public static void Pj() {
    }

    public static void Pk() {
    }

    public static void Wwwwwwwwwwwwwwwwwwwww(String s, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0, DJIError dJIError0) {
        String s = InnerUtil.caK.format(Long.valueOf(System.currentTimeMillis())) + "|";
        if(downloadTask0 != null) {
            s = s + downloadTask0.OQ();
        }
        InnerUtil.cn((s + dJIError0.getDescription()));
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0, String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadTask uploadTask0, DJIError dJIError0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadTask uploadTask0, String s) {
    }

    public static void cn(String s) {
        InnerUtil.Wwwwwwwwwwwwwwwwwwwww(s, false);
    }
}

