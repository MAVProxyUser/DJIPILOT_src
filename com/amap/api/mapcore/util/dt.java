package com.amap.api.mapcore.util;

import android.text.TextUtils;
import com.amap.api.maps.model.Tile;
import com.amap.api.maps.model.TileProvider;
import com.autonavi.base.amap.mapcore.MapConfig;
import java.io.IOException;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

public class dt implements TileProvider {
    class a extends dp {
        final dt d;
        private int e;
        private int f;
        private int g;
        private String h;
        private String i;

        public a(dt dt0, int v, int v1, int v2, String s) {
        }

        private String a() {
        }

        private String a(String s) {
        }

        private String b(String s) {
        }

        private String e() {
        }

        @Override  // com.amap.api.mapcore.util.ii
        public String getIPV6URL() {
            return this.getURL();
        }

        @Override  // com.amap.api.mapcore.util.dp
        public Map getParams() {
        }

        @Override  // com.amap.api.mapcore.util.dp
        public Map getRequestHead() {
            Map map0 = new Hashtable(16);
            map0.put("User-Agent", m.c);
            map0.put("Accept-Encoding", "gzip");
            map0.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", "7.3.0", "3dmap"));
            map0.put("x-INFO", gf.a(t.a));
            map0.put("key", gc.f(t.a));
            map0.put("logversion", "2.1");
            return map0;
        }

        @Override  // com.amap.api.mapcore.util.ii
        public String getURL() {
            return TextUtils.isEmpty(this.i) ? null : this.i + this.a();
        }

        @Override  // com.amap.api.mapcore.util.ii
        public boolean isSupportIPV6() {
            return false;
        }
    }

    Random a;
    private final int b;
    private final int c;
    private MapConfig d;

    public dt(int v, int v1, MapConfig mapConfig0) {
        this.a = new Random();
        this.b = v;
        this.c = v1;
        this.d = mapConfig0;
    }

    private byte[] a(int v, int v1, int v2, String s) throws IOException {
    }

    @Override  // com.amap.api.maps.model.TileProvider
    public final Tile getTile(int v, int v1, int v2) {
    }

    @Override  // com.amap.api.maps.model.TileProvider
    public int getTileHeight() {
    }

    @Override  // com.amap.api.maps.model.TileProvider
    public int getTileWidth() {
        return this.b;
    }
}

