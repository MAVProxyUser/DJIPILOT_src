package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import com.bumptech.glide.util.Util;
import java.util.Map.Entry;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class SizeConfigStrategy implements LruPoolStrategy {
    static final class Key implements Poolable {
        private Bitmap.Config bvS;
        private final KeyPool bwr;
        private int size;

        public Key(KeyPool sizeConfigStrategy$KeyPool0) {
        }

        Key(KeyPool sizeConfigStrategy$KeyPool0, int v, Bitmap.Config bitmap$Config0) {
        }

        @Override  // com.bumptech.glide.load.engine.bitmap_recycle.Poolable
        public void BM() {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Bitmap.Config bitmap$Config0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key sizeConfigStrategy$Key0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    static class KeyPool extends BaseKeyPool {
        @Override  // com.bumptech.glide.load.engine.bitmap_recycle.BaseKeyPool
        protected Poolable BO() {
        }

        protected Key BU() {
        }

        public Key Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Bitmap.Config bitmap$Config0) {
            Key sizeConfigStrategy$Key0 = (Key)this.BP();
            sizeConfigStrategy$Key0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, bitmap$Config0);
            return sizeConfigStrategy$Key0;
        }
    }

    private final GroupedLinkedMap bvQ;
    private static final int bwj;
    private static final Bitmap.Config[] bwk;
    private static final Bitmap.Config[] bwl;
    private static final Bitmap.Config[] bwm;
    private static final Bitmap.Config[] bwn;
    private final KeyPool bwo;
    private final Map bwp;

    static {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public Bitmap BL() {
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

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap.Config bitmap$Config0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Bitmap.Config bitmap$Config0) {
    }

    private static Bitmap.Config[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap.Config bitmap$Config0) {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap.Config bitmap$Config0) {
        int v2 = Util.Wwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, bitmap$Config0);
        Key sizeConfigStrategy$Key0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bwo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v2, bitmap$Config0), v2, bitmap$Config0);
        Bitmap bitmap0 = (Bitmap)this.bvQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sizeConfigStrategy$Key0);
        if(bitmap0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(Util.Wwwwwwww(bitmap0)), bitmap0.getConfig());
            bitmap0.reconfigure(v, v1, (bitmap0.getConfig() == null ? Bitmap.Config.ARGB_8888 : bitmap0.getConfig()));
        }
        return bitmap0;
    }

    private Key Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key sizeConfigStrategy$Key0, int v, Bitmap.Config bitmap$Config0) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Bitmap.Config bitmap$Config0) {
    }

    private NavigableMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap.Config bitmap$Config0) {
        NavigableMap navigableMap0 = (NavigableMap)this.bwp.get(bitmap$Config0);
        if(navigableMap0 == null) {
            navigableMap0 = new TreeMap();
            this.bwp.put(bitmap$Config0, navigableMap0);
        }
        return navigableMap0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, Bitmap.Config bitmap$Config0) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("SizeConfigStrategy{groupedMap=");
        stringBuilder0.append(this.bvQ);
        stringBuilder0.append(", sortedSizes=(");
        for(Object object0: this.bwp.entrySet()) {
            stringBuilder0.append(((Map.Entry)object0).getKey());
            stringBuilder0.append('[');
            stringBuilder0.append(((Map.Entry)object0).getValue());
            stringBuilder0.append("], ");
        }
        if(!this.bwp.isEmpty()) {
            stringBuilder0.replace(stringBuilder0.length() - 2, stringBuilder0.length(), "");
        }
        stringBuilder0.append(")}");
        return stringBuilder0.toString();
    }

    class com.bumptech.glide.load.engine.bitmap_recycle.SizeConfigStrategy.1 {
        static final int[] bwq;

        static {
        }
    }

}

