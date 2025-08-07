package com.dji.industry.pandora.media;

import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore.Audio.Media;
import android.provider.MediaStore.Images.Media;
import android.provider.MediaStore.Video.Media;
import com.dji.industry.pandora.logger.LogUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;

public class FileUtils {
    public static final String MIME_TYPE_AUDIO;
    public static final String MIME_TYPE_VIDEO;
    static final String TAG;
    private static String bdI;
    public static final String ccQ;
    public static final String ccR;
    public static final String ccS;
    public static final String ccT;
    public static final String ccU;
    public static final String ccV;
    public static final String ccW;
    public static final char ccX;
    public static final int ccY;

    public static boolean Illll(String s, String s1) {
        return s == null || s1 == null ? false : FileUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new File(s), new File(s1));
    }

    public static boolean Illlll(String s, String s1) {
    }

    public static boolean Illllll(String s, String s1) {
    }

    public static boolean Illlllll(String s, String s1) {
    }

    public static String Illllllllllllllllllllllllllll(long v) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkk(File file0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkk(File file0) {
        if(file0 != null && (file0.exists())) {
            if(file0.isFile()) {
                file0.delete();
                return true;
            }
            if(file0.isDirectory()) {
                File[] arr_file = file0.listFiles();
                if(arr_file != null && arr_file.length > 0) {
                    for(int v = 0; v < arr_file.length; ++v) {
                        FileUtils.Kkkkkkkkkkkkkkkkkkkkk(arr_file[v]);
                    }
                }
                file0.delete();
            }
        }
        return true;
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkk(File file0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkkk(File file0) {
        return file0 != null && (file0.exists()) && (file0.isDirectory());
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkkkk(File file0) {
    }

    public static File O00000000(Context context0) {
    }

    public static File O000000000(Context context0) {
    }

    public static File O0000000000(Context context0) {
    }

    public static boolean Wwwwwwwww(Uri uri0) {
    }

    public static boolean Wwwwwwwwww(Uri uri0) {
    }

    public static boolean Wwwwwwwwwww(Uri uri0) {
    }

    public static boolean Wwwwwwwwwwww(Uri uri0) {
    }

    public static File Wwwwwwwwwwwwwww(Context context0, Uri uri0) {
    }

    public static String Wwwwwwwwwwwwwwww(Context context0, Uri uri0) {
        LogUtil.d("FileUtils File -", "Authority: " + uri0.getAuthority() + ", Fragment: " + uri0.getFragment() + ", Port: " + uri0.getPort() + ", Query: " + uri0.getQuery() + ", Scheme: " + uri0.getScheme() + ", Host: " + uri0.getHost() + ", Segments: " + uri0.getPathSegments().toString());
        Uri uri1 = null;
        if(Build.VERSION.SDK_INT >= 19 && (DocumentsContract.isDocumentUri(context0, uri0))) {
            if(FileUtils.Wwwwwwwwwwww(uri0)) {
                String[] arr_s = DocumentsContract.getDocumentId(uri0).split(":");
                return "primary".equalsIgnoreCase(arr_s[0]) ? Environment.getExternalStorageDirectory() + "/" + arr_s[1] : null;
            }
            if(FileUtils.Wwwwwwwwww(uri0)) {
                String s = DocumentsContract.getDocumentId(uri0);
                return FileUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(s).longValue()), null, null);
            }
            if(FileUtils.Wwwwwwwww(uri0)) {
                String[] arr_s1 = DocumentsContract.getDocumentId(uri0).split(":");
                String s1 = arr_s1[0];
                if("image".equals(s1)) {
                    return FileUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id=?", new String[]{arr_s1[1]});
                }
                if("video".equals(s1)) {
                    return FileUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, MediaStore.Video.Media.EXTERNAL_CONTENT_URI, "_id=?", new String[]{arr_s1[1]});
                }
                if("audio".equals(s1)) {
                    uri1 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                return FileUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, uri1, "_id=?", new String[]{arr_s1[1]});
            }
            return null;
        }
        if("content".equalsIgnoreCase(uri0.getScheme())) {
            return FileUtils.Wwwwwwwwwww(uri0) ? uri0.getLastPathSegment() : FileUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, uri0, null, null);
        }
        return "file".equalsIgnoreCase(uri0.getScheme()) ? uri0.getPath() : null;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, String s) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, String s) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, long v) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1) {
        int v = 0;
        if(file0 != null && file1 != null && (FileUtils.Kkkkkkkkkkkkkkkkkkkkkkk(file0)) && (FileUtils.Kkkkkkkkkkkkkkkkkkkk(file1))) {
            File[] arr_file = file0.listFiles();
            if(arr_file != null && arr_file.length > 0) {
                while(v < arr_file.length) {
                    File file2 = arr_file[v];
                    if(file2.isFile()) {
                        FileUtils.Illlll(file2.getAbsolutePath(), file1.getAbsolutePath() + "/" + file2.getName());
                    }
                    else if(file2.isDirectory()) {
                        FileUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file2, new File(file1.getAbsolutePath() + File.separator + file2.getName()));
                    }
                    ++v;
                }
            }
            v = 1;
        }
        return v != 0;
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, FilenameFilter filenameFilter0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0, String s, String[] arr_s) {
    }

    public static boolean X(String s) {
    }

    public static String bytesToHexString(byte[] arr_b) {
    }

    public static boolean cG(String s) {
    }

    public static boolean cH(String s) {
    }

    public static boolean cI(String s) {
    }

    public static boolean cJ(String s) {
        if(s != null) {
            FileUtils.Kkkkkkkkkkkkkkkkkkkkk(new File(s));
        }
        return false;
    }

    public static boolean cK(String s) {
    }

    public static String cL(String s) {
    }

    public static String cM(String s) {
    }

    public static String getFileMD5(File file0) {
        String s;
        FileInputStream fileInputStream0;
        MessageDigest messageDigest0;
        if((file0.isFile()) && (file0.exists())) {
            byte[] arr_b = new byte[0x400];
            try {
                messageDigest0 = MessageDigest.getInstance("MD5");
                fileInputStream0 = new FileInputStream(file0);
            }
            catch(Exception exception0) {
                fileInputStream0 = null;
                goto label_19;
            }
            catch(Throwable throwable0) {
                fileInputStream0 = null;
                goto label_29;
            }
            try {
                while(true) {
                    int v = fileInputStream0.read(arr_b, 0, 0x400);
                    if(v == -1) {
                        break;
                    }
                    messageDigest0.update(arr_b, 0, v);
                }
                s = FileUtils.bytesToHexString(messageDigest0.digest());
                goto label_37;
            }
            catch(Exception exception0) {
                try {
                label_19:
                    exception0.printStackTrace();
                }
                catch(Throwable throwable0) {
                    goto label_29;
                }
                if(fileInputStream0 != null) {
                    try {
                        fileInputStream0.close();
                        return null;
                    }
                    catch(IOException iOException0) {
                    }
                    iOException0.printStackTrace();
                    return null;
                }
                return null;
            }
            catch(Throwable throwable0) {
            }
        label_29:
            if(fileInputStream0 != null) {
                try {
                    fileInputStream0.close();
                }
                catch(IOException iOException1) {
                    iOException1.printStackTrace();
                }
            }
            throw throwable0;
            try {
            label_37:
                fileInputStream0.close();
            }
            catch(IOException iOException2) {
                iOException2.printStackTrace();
            }
            return s;
        }
        return null;
    }

    public static boolean renameFile(String s, String s1) {
        return new File(s).renameTo(new File(s1));
    }
}

