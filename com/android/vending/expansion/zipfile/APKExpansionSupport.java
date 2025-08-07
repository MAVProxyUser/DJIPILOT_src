package com.android.vending.expansion.zipfile;

import android.content.Context;
import java.io.IOException;

public class APKExpansionSupport {
    private static final String EXP_PATH;

    static String[] getAPKExpansionFiles(Context context0, int v, int v1) {
    }

    public static ZipResourceFile getAPKExpansionZipFile(Context context0, int v, int v1) throws IOException {
        return APKExpansionSupport.getResourceZipFile(APKExpansionSupport.getAPKExpansionFiles(context0, v, v1));
    }

    public static ZipResourceFile getResourceZipFile(String[] arr_s) throws IOException {
    }
}

