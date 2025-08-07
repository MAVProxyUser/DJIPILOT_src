package dji.dbox.upgrade.p4.utils;

import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import java.io.File;
import java.io.FileFilter;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Pattern;

public class DJISdBigPackageScanHelper {
    public interface Callback {
        void eI(List arg1);
    }

    class ScanTask implements Runnable {
        final DJISdBigPackageScanHelper jbs;
        StorageManager jbt;

        public ScanTask(DJISdBigPackageScanHelper dJISdBigPackageScanHelper0, StorageManager storageManager0) {
        }

        @Override
        public void run() {
            int v1;
            try {
                Method method0 = this.jbt.getClass().getMethod("getVolumeList");
                Method method1 = StorageVolume.class.getMethod("getPath");
                Method method2 = StorageVolume.class.getMethod("isRemovable");
                Method method3 = StorageVolume.class.getMethod("getState");
                Object object0 = method0.invoke(this.jbt);
                int v = Array.getLength(object0);
                v1 = 0;
                while(true) {
                label_7:
                    if(v1 >= v) {
                        goto label_21;
                    }
                    Object object1 = Array.get(object0, v1);
                    String s = (String)method1.invoke(object1);
                    String s1 = (String)method3.invoke(object1);
                    boolean z = ((Boolean)method2.invoke(object1)).booleanValue();
                    DJIUpConstants.LOGD("BigPackage", "ScanTask path=" + s + " state=" + s1 + " removable=" + z);
                    if((z) && ("mounted".equals(s1))) {
                        DJISdBigPackageScanHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jbs).add(s);
                    }
                    break;
                }
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
                goto label_21;
            }
            ++v1;
            goto label_7;
        label_21:
            DJISdBigPackageScanHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jbs);
        }
    }

    public static class SdTarModel {
        public String deviceId;
        public String gBR;
        public String jbu;
        public String product_version;

    }

    private static final String TAG;
    private String gBR;
    private static final String jbc;
    private static final String jbd;
    private static final String jbe;
    private static final String jbf;
    private static final String jbg;
    private static final String jbh;
    private static String jbi;
    private static String jbj;
    private static String jbk;
    private static String jbl;
    private static String jbm;
    private static String jbn;
    private static String jbo;
    private List jbp;
    private DJIUpDeviceType jbq;
    private Callback jbr;
    private Pattern mPattern;

    static {
    }

    public DJISdBigPackageScanHelper(DJIUpDeviceType dJIUpDeviceType0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISdBigPackageScanHelper dJISdBigPackageScanHelper0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISdBigPackageScanHelper dJISdBigPackageScanHelper0, String s) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISdBigPackageScanHelper dJISdBigPackageScanHelper0, String s) {
        dJISdBigPackageScanHelper0.gBR = s;
        return s;
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISdBigPackageScanHelper dJISdBigPackageScanHelper0) {
        return dJISdBigPackageScanHelper0.jbp;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback dJISdBigPackageScanHelper$Callback0) {
    }

    public boolean cQU() {
    }

    private void cQV() {

        class dji.dbox.upgrade.p4.utils.DJISdBigPackageScanHelper.1 implements Runnable {
            final DJISdBigPackageScanHelper jbs;

            dji.dbox.upgrade.p4.utils.DJISdBigPackageScanHelper.1() {
                DJISdBigPackageScanHelper.this = dJISdBigPackageScanHelper0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    private void cQW() {
    }

    private void cQX() {

        class dji.dbox.upgrade.p4.utils.DJISdBigPackageScanHelper.2 implements FileFilter {
            final DJISdBigPackageScanHelper jbs;

            dji.dbox.upgrade.p4.utils.DJISdBigPackageScanHelper.2(DJISdBigPackageScanHelper dJISdBigPackageScanHelper0) {
            }

            @Override
            public boolean accept(File file0) {
            }
        }


        class dji.dbox.upgrade.p4.utils.DJISdBigPackageScanHelper.3 implements Comparator {
            final DJISdBigPackageScanHelper jbs;

            dji.dbox.upgrade.p4.utils.DJISdBigPackageScanHelper.3(DJISdBigPackageScanHelper dJISdBigPackageScanHelper0) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdTarModel dJISdBigPackageScanHelper$SdTarModel0, SdTarModel dJISdBigPackageScanHelper$SdTarModel1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        }

    }

    private List eQ(List list0) {
    }

    private boolean tC(String s) {
    }
}

