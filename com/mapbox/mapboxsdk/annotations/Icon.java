package com.mapbox.mapboxsdk.annotations;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;

public class Icon {
    private Bitmap mBitmap;
    private String mId;

    Icon(String s, Bitmap bitmap0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Bitmap getBitmap() {
    }

    public String getId() {
    }

    public float getScale() {
    }

    @Override
    public int hashCode() {
    }

    public byte[] toBytes() {
        Bitmap bitmap0 = this.mBitmap;
        if(bitmap0 != null) {
            ByteBuffer byteBuffer0 = ByteBuffer.allocate(bitmap0.getRowBytes() * this.mBitmap.getHeight());
            this.mBitmap.copyPixelsToBuffer(byteBuffer0);
            return byteBuffer0.array();
        }
        throw new IllegalStateException("Required to set a Icon before calling toBytes");
    }
}

