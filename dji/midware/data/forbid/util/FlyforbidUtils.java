package dji.midware.data.forbid.util;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Environment;
import com.dji.mapkit.core.models.DJILatLng;
import dji.common.DJIFlyForbidError;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.forbid.model.FlyForbidElement;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.util.Comparator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class FlyforbidUtils {
    public static class DataComparator implements Comparator {
        public int compare(FlyForbidElement flyForbidElement0, FlyForbidElement flyForbidElement1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    private static final int CONVERT_WORD;

    public static double convertCoord4Log(double f) {
    }

    public static DJILatLng convertMsgObjToLatLng(Object object0) {
        if((object0 instanceof DJILatLng)) {
            return (DJILatLng)object0;
        }
        throw new RuntimeException("Invalid position parameter, object can not convert to DJILatLng");
    }

    public static boolean copyDataBaseFromAssetOrInternal(Context context0, String s, String s1) {
    }

    public static boolean copyDatabaseFromAsset(Context context0, String s, String s1) {
        boolean z;
        FileOutputStream fileOutputStream0;
        InputStream inputStream1;
        AssetManager assetManager0 = context0.getAssets();
        DJILog.d("DatabaseUpdate", "coppy from asset！" + s1, new Object[0]);
        InputStream inputStream0 = null;
        try {
            inputStream1 = assetManager0.open(s1);
            fileOutputStream0 = new FileOutputStream(s);
            goto label_19;
        }
        catch(IOException iOException0) {
        }
        catch(Throwable throwable0) {
            fileOutputStream0 = null;
            goto label_40;
        }
        fileOutputStream0 = null;
        goto label_25;
        try {
            fileOutputStream0 = new FileOutputStream(s);
            goto label_19;
        }
        catch(IOException iOException0) {
        }
        catch(Throwable throwable0) {
            fileOutputStream0 = null;
            goto label_38;
        }
        fileOutputStream0 = null;
        goto label_23;
        try {
        label_19:
            FlyforbidUtils.copyFile(inputStream1, fileOutputStream0);
            goto label_46;
        }
        catch(IOException iOException0) {
        }
        catch(Throwable throwable0) {
            goto label_38;
        }
    label_23:
        inputStream0 = inputStream1;
        try {
        label_25:
            DJILog.d("DatabaseUpdate", "coppy from asset error: " + s1 + " - " + iOException0.getMessage(), new Object[0]);
            iOException0.printStackTrace();
        }
        catch(Throwable throwable0) {
            goto label_40;
        }
        if(inputStream0 != null) {
            try {
                inputStream0.close();
            }
            catch(IOException unused_ex) {
            }
        }
        if(fileOutputStream0 != null) {
            try {
                fileOutputStream0.close();
            }
            catch(IOException unused_ex) {
            }
            return false;
        label_38:
            inputStream0 = inputStream1;
        label_40:
            if(inputStream0 != null) {
                try {
                    inputStream0.close();
                }
                catch(IOException unused_ex) {
                }
            }
            if(fileOutputStream0 != null) {
                try {
                    fileOutputStream0.close();
                }
                catch(IOException unused_ex) {
                }
            }
            throw throwable0;
        label_46:
            if(inputStream1 != null) {
                try {
                    inputStream1.close();
                    goto label_52;
                }
                catch(IOException unused_ex) {
                }
                z = false;
                goto label_53;
            }
        label_52:
            z = true;
            try {
            label_53:
                fileOutputStream0.close();
                return z;
            }
            catch(IOException unused_ex) {
            }
        }
        return false;
    }

    public static boolean copyDatabaseFromPath(String s, String s1) {
        boolean z;
        FileOutputStream fileOutputStream0;
        FileInputStream fileInputStream1;
        FileInputStream fileInputStream0 = null;
        try {
            fileInputStream1 = new FileInputStream(s);
            fileOutputStream0 = new FileOutputStream(s1);
            goto label_17;
        }
        catch(IOException iOException0) {
        }
        catch(Throwable throwable0) {
            fileOutputStream0 = null;
            goto label_37;
        }
        fileOutputStream0 = null;
        goto label_23;
        try {
            fileOutputStream0 = new FileOutputStream(s1);
            goto label_17;
        }
        catch(IOException iOException0) {
        }
        catch(Throwable throwable0) {
            fileOutputStream0 = null;
            goto label_35;
        }
        fileOutputStream0 = null;
        goto label_21;
        try {
        label_17:
            FlyforbidUtils.copyFile(fileInputStream1, fileOutputStream0);
            goto label_43;
        }
        catch(IOException iOException0) {
        }
        catch(Throwable throwable0) {
            goto label_35;
        }
    label_21:
        fileInputStream0 = fileInputStream1;
        try {
        label_23:
            iOException0.printStackTrace();
        }
        catch(Throwable throwable0) {
            goto label_37;
        }
        if(fileInputStream0 != null) {
            try {
                fileInputStream0.close();
            }
            catch(IOException unused_ex) {
            }
        }
        if(fileOutputStream0 != null) {
            try {
                fileOutputStream0.close();
            }
            catch(IOException unused_ex) {
            }
            return false;
        label_35:
            fileInputStream0 = fileInputStream1;
        label_37:
            if(fileInputStream0 != null) {
                try {
                    fileInputStream0.close();
                }
                catch(IOException unused_ex) {
                }
            }
            if(fileOutputStream0 != null) {
                try {
                    fileOutputStream0.close();
                }
                catch(IOException unused_ex) {
                }
            }
            throw throwable0;
            try {
            label_43:
                fileInputStream1.close();
            }
            catch(IOException unused_ex) {
                z = false;
                goto label_49;
            }
            z = true;
            try {
            label_49:
                fileOutputStream0.close();
                return z;
            }
            catch(IOException unused_ex) {
            }
        }
        return false;
    }

    public static boolean copyDatabaseToDatabasePath(File file0, String s) {
        boolean z;
        FileChannel fileChannel2;
        FileChannel fileChannel1;
        FileChannel fileChannel0 = null;
        try {
            fileChannel1 = new FileInputStream(file0).getChannel();
        }
        catch(IOException iOException0) {
            fileChannel2 = null;
            goto label_27;
        }
        catch(Throwable throwable0) {
            fileChannel2 = null;
            goto label_50;
        }
        try {
            fileChannel2 = new FileOutputStream(s).getChannel();
        }
        catch(IOException iOException1) {
            fileChannel0 = fileChannel1;
            iOException0 = iOException1;
            fileChannel2 = null;
            goto label_27;
        }
        catch(Throwable throwable1) {
            fileChannel0 = fileChannel1;
            throwable0 = throwable1;
            fileChannel2 = null;
            goto label_50;
        }
        try {
            fileChannel2.transferFrom(fileChannel1, 0L, fileChannel1.size());
            goto label_65;
        }
        catch(IOException iOException2) {
            fileChannel0 = fileChannel1;
            iOException0 = iOException2;
            try {
            label_27:
                DJILog.d("DatabaseUpdate", "copyDatabaseToDatabasePath catch : " + iOException0.getMessage(), new Object[0]);
            }
            catch(Throwable throwable0) {
                goto label_50;
            }
            if(fileChannel0 != null) {
                try {
                    fileChannel0.close();
                }
                catch(Exception exception0) {
                    DJILog.d("DatabaseUpdate", "copyDatabaseToDatabasePath src catch : " + exception0.getMessage(), new Object[0]);
                }
            }
            if(fileChannel2 != null) {
                try {
                    fileChannel2.close();
                }
                catch(Exception exception1) {
                    DJILog.d("DatabaseUpdate", "copyDatabaseToDatabasePath dst catch : " + exception1.getMessage(), new Object[0]);
                }
                return false;
            }
            return false;
        }
        catch(Throwable throwable2) {
            fileChannel0 = fileChannel1;
            throwable0 = throwable2;
        }
    label_50:
        if(fileChannel0 != null) {
            try {
                fileChannel0.close();
            }
            catch(Exception exception2) {
                DJILog.d("DatabaseUpdate", "copyDatabaseToDatabasePath src catch : " + exception2.getMessage(), new Object[0]);
            }
        }
        if(fileChannel2 != null) {
            try {
                fileChannel2.close();
            }
            catch(Exception exception3) {
                DJILog.d("DatabaseUpdate", "copyDatabaseToDatabasePath dst catch : " + exception3.getMessage(), new Object[0]);
            }
        }
        throw throwable0;
    label_65:
        if(fileChannel1 != null) {
            try {
                fileChannel1.close();
            }
            catch(Exception exception4) {
                DJILog.d("DatabaseUpdate", "copyDatabaseToDatabasePath src catch : " + exception4.getMessage(), new Object[0]);
                z = false;
                goto label_74;
            }
        }
        z = true;
    label_74:
        if(fileChannel2 != null) {
            try {
                fileChannel2.close();
                return z;
            }
            catch(Exception exception5) {
                DJILog.d("DatabaseUpdate", "copyDatabaseToDatabasePath dst catch : " + exception5.getMessage(), new Object[0]);
                return false;
            }
        }
        return z;
    }

    private static void copyFile(InputStream inputStream0, OutputStream outputStream0) throws IOException {
        byte[] arr_b = new byte[0x400];
        while(true) {
            int v = inputStream0.read(arr_b);
            if(v == -1) {
                return;
            }
            outputStream0.write(arr_b, 0, v);
        }
    }

    public static List extractValidArea(List list0, Context context0, double f, double f1) {
    }

    public static List extractValidSubArea(List list0, Context context0, double f, double f1) {
    }

    public static void generateConfuMixDb(String s, File file0, String s1) {
    }

    public static long getAvailableInternalStorageInMb() {
    }

    public static long getAvailableStorageInMb() {
        try {
            return FlyforbidUtils.getAvailableInternalStorageInMb();
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            try {
                if(Environment.getExternalStorageState().equals("mounted")) {
                    return FlyforbidUtils.getSDFreeSize();
                }
            }
            catch(Exception exception1) {
                exception1.printStackTrace();
                return 0L;
            }
            return 0L;
        }
    }

    public static long getCurTimeStamp(Context context0) {
        return System.currentTimeMillis() / 1000L;
    }

    public static DJIFlyForbidError getDJIFlyForbidError(Ccode ccode0) {
    }

    public static float getDistance(double f, double f1, double f2, double f3) {
    }

    public static long getSDFreeSize() {
    }

    public static DJILatLng handleGpsAnonymous(double f, double f1) {
    }

    public static boolean isSpecialUnlockEnable() {
    }

    public static boolean isThereFrbAreaAround(int v) {
    }

    public static int[] listToIntArray(List list0) {
    }

    public static boolean renameFile(String s, String s1) {
    }

    public static void unZipFolder(String s, String s1) {
        FileOutputStream fileOutputStream0;
        ZipInputStream zipInputStream1;
        ZipInputStream zipInputStream0 = null;
        try {
            zipInputStream1 = new ZipInputStream(new FileInputStream(s));
        }
        catch(IOException iOException0) {
            fileOutputStream0 = null;
            goto label_36;
        }
        catch(Throwable throwable0) {
            zipInputStream1 = null;
            goto label_54;
        }
        try {
            while(true) {
            label_9:
                ZipEntry zipEntry0 = zipInputStream1.getNextEntry();
                if(zipEntry0 == null) {
                    goto label_71;
                }
                String s2 = zipEntry0.getName();
                if(zipEntry0.isDirectory()) {
                    new File(s1 + "/" + s2.substring(0, s2.length() - 1)).mkdirs();
                    goto label_9;
                }
                File file0 = new File(s1 + "/" + s2);
                file0.createNewFile();
                fileOutputStream0 = new FileOutputStream(file0);
                break;
            }
        }
        catch(IOException iOException0) {
            fileOutputStream0 = zipInputStream0;
            goto label_34;
        }
        catch(Throwable throwable0) {
            goto label_54;
        }
        try {
            byte[] arr_b = new byte[0x400];
            while(true) {
                int v = zipInputStream1.read(arr_b);
                if(v == -1) {
                    break;
                }
                fileOutputStream0.write(arr_b, 0, v);
                fileOutputStream0.flush();
            }
            fileOutputStream0.close();
            zipInputStream0 = fileOutputStream0;
            goto label_9;
        }
        catch(IOException iOException0) {
        }
        catch(Throwable throwable0) {
            goto label_53;
        }
    label_34:
        zipInputStream0 = zipInputStream1;
        try {
        label_36:
            iOException0.printStackTrace();
        }
        catch(Throwable throwable0) {
            zipInputStream1 = zipInputStream0;
            goto label_53;
        }
        if(zipInputStream0 != null) {
            try {
                zipInputStream0.close();
            }
            catch(IOException iOException1) {
                iOException1.printStackTrace();
            }
        }
        if(fileOutputStream0 != null) {
            try {
                fileOutputStream0.close();
            }
            catch(IOException iOException2) {
                iOException2.printStackTrace();
                return;
            }
            return;
        label_53:
            zipInputStream0 = fileOutputStream0;
        label_54:
            if(zipInputStream1 != null) {
                try {
                    zipInputStream1.close();
                    goto label_61;
                }
                catch(IOException iOException3) {
                }
                iOException3.printStackTrace();
            }
        label_61:
            if(zipInputStream0 != null) {
                try {
                    ((FileOutputStream)zipInputStream0).close();
                    throw throwable0;
                }
                catch(IOException iOException4) {
                }
                iOException4.printStackTrace();
            }
            throw throwable0;
            try {
            label_71:
                zipInputStream1.close();
            }
            catch(IOException iOException5) {
                iOException5.printStackTrace();
            }
            if(zipInputStream0 != null) {
                try {
                    ((FileOutputStream)zipInputStream0).close();
                }
                catch(IOException iOException2) {
                    iOException2.printStackTrace();
                }
                return;
            }
        }
    }

    class dji.midware.data.forbid.util.FlyforbidUtils.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;

        static {
        }
    }

}

