package com.dji.industry.pilot.pano.texture;

import android.graphics.Bitmap;
import android.opengl.GLES30;
import com.dji.industry.pilot.pano.util.GLUtils;

public class BitmapTexture {
    private int gbe;

    public void Kkkkkkkkkkkkkkkkk(Bitmap bitmap0) {
        if(bitmap0 != null && !bitmap0.isRecycled()) {
            int[] arr_v = new int[1];
            GLES30.glGenTextures(1, arr_v, 0);
            GLUtils.kE("glGenTextures");
            this.gbe = arr_v[0];
            GLES30.glBindTexture(0xDE1, this.gbe);
            GLUtils.kE("glBindTexture");
            GLES30.glTexParameteri(0xDE1, 0x2802, 0x812F);
            GLES30.glTexParameteri(0xDE1, 0x2803, 0x812F);
            GLES30.glTexParameteri(0xDE1, 0x2801, 0x2601);
            GLES30.glTexParameteri(0xDE1, 0x2800, 0x2601);
            android.opengl.GLUtils.texImage2D(0xDE1, 0, bitmap0, 0);
            GLUtils.kE("texImage2D");
            GLES30.glBindTexture(0xDE1, 0);
            return;
        }
        GLUtils.loge("bitmap is null or is recycled!");
    }

    public void destroy() {
    }

    public int getTextureId() {
    }
}

