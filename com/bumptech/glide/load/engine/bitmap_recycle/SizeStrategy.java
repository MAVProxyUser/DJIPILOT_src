package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import com.bumptech.glide.util.Util;
import java.util.TreeMap;

class SizeStrategy implements LruPoolStrategy {
    static final class Key implements Poolable {
        private final KeyPool bwu;
        private int size;

        Key(KeyPool sizeStrategy$KeyPool0) {
        }

        @Override  // com.bumptech.glide.load.engine.bitmap_recycle.Poolable
        public void BM() {
            this.bwu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key sizeStrategy$Key0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
            return this.size;
        }

        public void init(int v) {
        }

        @Override
        public String toString() {
            return SizeStrategy.dX(this.size);
        }
    }

    static class KeyPool extends BaseKeyPool {
        @Override  // com.bumptech.glide.load.engine.bitmap_recycle.BaseKeyPool
        protected Poolable BO() {
        }

        protected Key BV() {
        }

        public Key dZ(int v) {
        }
    }

    private final GroupedLinkedMap bvQ;
    private static final int bwj;
    private final KeyPool bws;
    private final TreeMap bwt;

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public Bitmap BL() {
    }

    private static String Wwwwwwwwwwwwwww(Bitmap bitmap0) {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public int Wwwwwwwwwwwwwwww(Bitmap bitmap0) {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public String Wwwwwwwwwwwwwwwww(Bitmap bitmap0) {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public void Wwwwwwwwwwwwwwwwww(Bitmap bitmap0) {
        int v = Util.Wwwwwwww(bitmap0);
        Key sizeStrategy$Key0 = this.bws.dZ(v);
        this.bvQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sizeStrategy$Key0, bitmap0);
        Integer integer0 = (Integer)this.bwt.get(Integer.valueOf(Key.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sizeStrategy$Key0)));
        this.bwt.put(Integer.valueOf(Key.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sizeStrategy$Key0)), Integer.valueOf((integer0 == null ? 1 : 1 + ((int)integer0))));
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap.Config bitmap$Config0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0) {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap.Config bitmap$Config0) {
    }

    private static String dX(int v) {
        return "[" + v + "]";
    }

    @Override
    public String toString() {
    }
}

