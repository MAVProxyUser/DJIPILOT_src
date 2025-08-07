package dji.common.util;

import android.util.SparseArray;

public class DJILensFeatureUtils {
    private static final String DEFAUL_PRODUCTNAME;
    private static final int MEMBERID_DJI;
    private static final int MEMBERID_JKIMAGING;
    private static final int MEMBERID_KENKO_TOKINA;
    private static final int MEMBERID_OLYMPUS;
    private static final int MEMBERID_PANASONIC2;
    private static final int MEMBERID_PANASONIC3;
    private static final int MEMBERID_SIGMA;
    private static final int MEMBERID_TAMRON;
    private static final SparseArray cameraInfoSpArray;

    static {
        DJILensFeatureUtils.cameraInfoSpArray = new SparseArray();
    }

    // String Decryptor: 4 succeeded, 0 failed
    private static int generateKey(int v, int v1) {
    }

    public static String getProductName(int v, int v1, int v2) {
    }

    private static SparseArray loadDJISp() {
        SparseArray sparseArray0 = new SparseArray();
        sparseArray0.put(0, "DJI MFT 15mm F1.7 ASPH");
        DJILensFeatureUtils.cameraInfoSpArray.put(8, sparseArray0);
        return sparseArray0;
    }

    private static SparseArray loadJKImagingSp() {
        SparseArray sparseArray0 = new SparseArray();
        sparseArray0.put(0, "PIXPRO SZ 12-45/F3.5-6.3 AF");
        sparseArray0.put(0, "PIXPRO SZ 42.5-160/F3.9-5.9 AF");
        DJILensFeatureUtils.cameraInfoSpArray.put(7, sparseArray0);
        return sparseArray0;
    }

    private static SparseArray loadKenkoTokinaSp() {
    }

    private static SparseArray loadOlympusSp() {
    }

    private static SparseArray loadPanasonic2Sp() {
    }

    private static SparseArray loadPanasonic3Sp() {
        SparseArray sparseArray0 = new SparseArray();
        sparseArray0.put(0, "LEICA D SUMMILUX 25mm F1.4 ASPH");
        DJILensFeatureUtils.cameraInfoSpArray.put(3, sparseArray0);
        return sparseArray0;
    }

    private static SparseArray loadSigmaSp() {
    }

    private static SparseArray loadTamronSp() {
    }
}

