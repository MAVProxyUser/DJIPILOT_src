package com.yalantis.ucrop;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap.CompressFormat;
import android.net.Uri;
import android.os.Bundle;
import com.yalantis.ucrop.model.AspectRatio;

public class UCrop {
    public static class Options {
        public static final String iMU;
        public static final String iMV;
        public static final String iMW;
        public static final String iMX;
        public static final String iMY;
        public static final String iMZ;
        public static final String iNa;
        public static final String iNb;
        public static final String iNc;
        public static final String iNd;
        public static final String iNe;
        public static final String iNf;
        public static final String iNg;
        public static final String iNh;
        public static final String iNi;
        public static final String iNj;
        public static final String iNk;
        public static final String iNl;
        public static final String iNm;
        public static final String iNn;
        public static final String iNo;
        public static final String iNp;
        public static final String iNq;
        public static final String iNr;
        public static final String iNs;
        public static final String iNt;
        private final Bundle iNu;

        public Options() {
            this.iNu = new Bundle();
        }

        public void EH(int v) {
        }

        public void EI(int v) {
        }

        public void EJ(int v) {
        }

        public void EK(int v) {
            this.iNu.putInt("com.yalantis.ucrop.ToolbarColor", v);
        }

        public void EL(int v) {
        }

        public void EM(int v) {
            this.iNu.putInt("com.yalantis.ucrop.UcropToolbarWidgetColor", v);
        }

        public void EN(int v) {
        }

        public void Illlllllllll(float f, float f1) {
        }

        public void Illlllllllllllllllllllllll(int v, int v1, int v2) {
            this.iNu.putIntArray("com.yalantis.ucrop.AllowedGestures", new int[]{v, v1, v2});
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, AspectRatio[] arr_aspectRatio) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap.CompressFormat bitmap$CompressFormat0) {
        }

        public void bF(int v, int v1) {
        }

        public Bundle cLB() {
        }

        public void cLC() {
        }

        public void pi(boolean z) {
        }

        public void pj(boolean z) {
        }

        public void sZ(String s) {
            this.iNu.putString("com.yalantis.ucrop.UcropToolbarTitleText", s);
        }

        public void setCircleDimmedLayer(boolean z) {
            this.iNu.putBoolean("com.yalantis.ucrop.CircleDimmedLayer", z);
        }

        public void setCropFrameColor(int v) {
        }

        public void setCropFrameStrokeWidth(int v) {
            this.iNu.putInt("com.yalantis.ucrop.CropFrameStrokeWidth", v);
        }

        public void setCropGridColor(int v) {
        }

        public void setCropGridColumnCount(int v) {
        }

        public void setCropGridRowCount(int v) {
        }

        public void setCropGridStrokeWidth(int v) {
        }

        public void setMaxBitmapSize(int v) {
        }

        public void setMaxScaleMultiplier(float f) {
        }

        public void setShowCropFrame(boolean z) {
        }

        public void setShowCropGrid(boolean z) {
            this.iNu.putBoolean("com.yalantis.ucrop.ShowCropGrid", z);
        }

        public void setStatusBarColor(int v) {
            this.iNu.putInt("com.yalantis.ucrop.StatusBarColor", v);
        }
    }

    public static final String EXTRA_ERROR;
    public static final int RESULT_ERROR;
    public static final int iMH;
    private static final String iMI;
    public static final String iMJ;
    public static final String iMK;
    public static final String iML;
    public static final String iMM;
    public static final String iMN;
    public static final String iMO;
    public static final String iMP;
    public static final String iMQ;
    public static final String iMR;
    private Intent iMS;
    private Bundle iMT;

    private UCrop(Uri uri0, Uri uri1) {
    }

    public UCrop Illllllllllll(float f, float f1) {
    }

    public void Kkkkkkkkkk(Activity activity0) {
    }

    public static Throwable Kkkkkkkkkkkkkkkkkkkkkkkk(Intent intent0) {
    }

    public static float Kkkkkkkkkkkkkkkkkkkkkkkkk(Intent intent0) {
    }

    public static Uri Kkkkkkkkkkkkkkkkkkkkkkkkkk(Intent intent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(Activity activity0, int v) {
    }

    public static UCrop Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, Uri uri1) {
    }

    public UCrop Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options uCrop$Options0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Fragment fragment0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Fragment fragment0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, androidx.fragment.app.Fragment fragment0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, fragment0, 69);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, androidx.fragment.app.Fragment fragment0, int v) {
    }

    public UCrop bE(int v, int v1) {
    }

    public UCrop cLA() {
    }

    public Intent cn(Context context0) {
    }
}

