package com.dji.diagnostic.util;

import dji.common.log.LogCmdReceiver;
import dji.log.DJILog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.io.CopyStreamListener;

public class FTPUtil {
    private static final int BUFFER_SIZE;
    public static final int PORT;
    private static final String TAG;
    public static final String USER;
    public static final String caA;
    private FTPClient caB;
    private static final String cav;
    public static final String caw;
    public static final String cax;
    public static final String cay;
    public static final String caz;

    public void Illllllllllllllll(String s, String s1) throws IOException {
    }

    public void Pi() {
    }

    public String Wwwwwwwwwwwwwwwwwwww(int v, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogCmdReceiver logCmdReceiver0) {
    }

    public FTPClient Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, String s2) throws IOException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, File file0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, OutputStream outputStream0, int v, long v1, CopyStreamListener copyStreamListener0) throws IOException {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, byte[] arr_b) {
        int v4;
        byte[] arr_b1 = s.getBytes();
        int v = s.length();
        int v1 = 0;
        for(int v2 = 0; v1 < arr_b.length; v2 = v4) {
            int v3 = arr_b[v1];
            if(v2 >= v) {
                v2 = 0;
                v4 = 0;
            }
            else {
                v4 = v2 + 1;
            }
            arr_b[v1] = (byte)(arr_b1[v2] ^ v3);
            ++v1;
        }
        return arr_b;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, File file0, CopyStreamListener copyStreamListener0) throws IOException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, CopyStreamListener copyStreamListener0) throws IOException {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, FTPClient fTPClient0) throws IOException {
    }

    public FTPFile ch(String s) throws IOException {
    }

    public String ci(String s) throws IOException {
    }

    public byte[] cj(String s) throws IOException {
        byte[] arr_b;
        ByteArrayOutputStream byteArrayOutputStream0;
        try {
            byteArrayOutputStream0 = new ByteArrayOutputStream();
        }
        catch(Exception exception0) {
            DJILog.e("FTPUtil", "下载任务出现异常 " + exception0, new Object[0]);
            throw new IOException(exception0);
        }
        try {
            this.caB.retrieveFile(s, byteArrayOutputStream0);
            arr_b = byteArrayOutputStream0.toByteArray();
            goto label_14;
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
        }
        try {
            byteArrayOutputStream0.close();
            throw throwable1;
        }
        catch(Throwable throwable2) {
        }
        try {
            throwable0.addSuppressed(throwable2);
            throw throwable1;
        label_14:
            byteArrayOutputStream0.close();
            return arr_b;
        }
        catch(Exception exception0) {
        }
        DJILog.e("FTPUtil", "下载任务出现异常 " + exception0, new Object[0]);
        throw new IOException(exception0);
    }

    public List ck(String s) throws IOException {
    }

    public List cl(String s) throws IOException {
    }

    public List cm(String s) throws IOException {
    }

    public boolean deleteFile(String s) {
        try {
            return this.caB.deleteFile(s);
        }
        catch(IOException iOException0) {
            DJILog.e("FTPUtil", "ftp 删除文件失败 " + s, new Object[0]);
            iOException0.printStackTrace();
            return false;
        }
    }

    public void disconnect() {
    }

    public static String fm(int v) {
    }

    public boolean isAvailable() {
        try {
            if(this.caB.isAvailable()) {
                this.caB.listHelp();
                return true;
            }
        }
        catch(IOException unused_ex) {
        }
        return false;
    }

    public boolean isConnected() {
    }

    class com.dji.diagnostic.util.FTPUtil.1 {
        static final int[] cau;

        static {
        }
    }

}

