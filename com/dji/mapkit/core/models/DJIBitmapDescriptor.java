package com.dji.mapkit.core.models;

import android.graphics.Bitmap;
import android.view.View;

public final class DJIBitmapDescriptor {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        public static final enum Type BITMAP;
        public static final enum Type PATH_ABSOLUTE;
        public static final enum Type PATH_ASSET;
        public static final enum Type PATH_FILEINPUT;
        public static final enum Type RESOURCE_ID;
        public static final enum Type View;
        private static final Type[] gUy;

        static {
        }

        private Type(String s, int v) {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    private int QD;
    private static final String TAG;
    private Type gUw;
    private String gUx;
    private String id;
    private Bitmap mBitmap;
    private View mView;

    DJIBitmapDescriptor(int v) {
    }

    DJIBitmapDescriptor(Bitmap bitmap0) {
    }

    DJIBitmapDescriptor(View view0) {
    }

    DJIBitmapDescriptor(String s, Type dJIBitmapDescriptor$Type0) {
    }

    public void Kkkkkkkkkk(Bitmap bitmap0) {
    }

    public Type bSq() {
    }

    public int fW() {
    }

    public Bitmap getBitmap() {
    }

    public String getId() {
    }

    public String getPath() {
    }

    public View getView() {
    }

    public void setId(String s) {
    }
}

