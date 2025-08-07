package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import com.bumptech.glide.util.Util;

class AttributeStrategy implements LruPoolStrategy {
    static class Key implements Poolable {
        private final KeyPool bvR;
        private Bitmap.Config bvS;
        private int height;
        private int width;

        public Key(KeyPool attributeStrategy$KeyPool0) {
        }

        @Override  // com.bumptech.glide.load.engine.bitmap_recycle.Poolable
        public void BM() {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap.Config bitmap$Config0) {
        }

        @Override
        public boolean equals(Object object0) {
            return ((object0 instanceof Key)) && this.width == ((Key)object0).width && this.height == ((Key)object0).height && this.bvS == ((Key)object0).bvS;
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    static class KeyPool extends BaseKeyPool {
        protected Key BN() {
        }

        @Override  // com.bumptech.glide.load.engine.bitmap_recycle.BaseKeyPool
        protected Poolable BO() {
        }

        public Key Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap.Config bitmap$Config0) {
            Key attributeStrategy$Key0 = (Key)this.BP();
            attributeStrategy$Key0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, bitmap$Config0);
            return attributeStrategy$Key0;
        }
    }

    private final KeyPool bvP;
    private final GroupedLinkedMap bvQ;

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public Bitmap BL() {
    }

    private static String Wwwwwwwwwwwwwww(Bitmap bitmap0) {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public int Wwwwwwwwwwwwwwww(Bitmap bitmap0) {
        return Util.Wwwwwwww(bitmap0);
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public String Wwwwwwwwwwwwwwwww(Bitmap bitmap0) {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public void Wwwwwwwwwwwwwwwwww(Bitmap bitmap0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap.Config bitmap$Config0) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap.Config bitmap$Config0) {
        return "[" + v + "x" + v1 + "], " + bitmap$Config0;
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap.Config bitmap$Config0) {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap.Config bitmap$Config0) {
    }

    @Override
    public String toString() {
    }
}

