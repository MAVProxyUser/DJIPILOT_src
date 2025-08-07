package com.yalantis.ucrop.model;

import android.graphics.Bitmap.CompressFormat;

public class CropParameters {
    private Bitmap.CompressFormat iNX;
    private int iNY;
    private int iOg;
    private int iOh;
    private String iOi;
    private String iOj;
    private ExifInfo iOk;

    public CropParameters(int v, int v1, Bitmap.CompressFormat bitmap$CompressFormat0, int v2, String s, String s1, ExifInfo exifInfo0) {
    }

    public int cLS() {
    }

    public int cLT() {
    }

    public Bitmap.CompressFormat cLU() {
    }

    public int cLV() {
        return this.iNY;
    }

    public ExifInfo getExifInfo() {
        return this.iOk;
    }

    public String getImageInputPath() {
        return this.iOi;
    }

    public String getImageOutputPath() {
    }
}

