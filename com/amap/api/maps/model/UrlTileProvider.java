package com.amap.api.maps.model;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;

public abstract class UrlTileProvider implements TileProvider {
    private final int height;
    private final int width;

    public UrlTileProvider(int v, int v1) {
        this.width = v;
        this.height = v1;
    }

    private static long a(InputStream inputStream0, OutputStream outputStream0) throws IOException {
        byte[] arr_b = new byte[0x1000];
        long v;
        for(v = 0L; true; v += (long)v1) {
            int v1 = inputStream0.read(arr_b);
            if(v1 == -1) {
                return v;
            }
            outputStream0.write(arr_b, 0, v1);
        }
        return v;
    }

    private static byte[] a(InputStream inputStream0) throws IOException {
    }

    @Override  // com.amap.api.maps.model.TileProvider
    public final Tile getTile(int v, int v1, int v2) {
    }

    @Override  // com.amap.api.maps.model.TileProvider
    public int getTileHeight() {
    }

    public abstract URL getTileUrl(int arg1, int arg2, int arg3);

    @Override  // com.amap.api.maps.model.TileProvider
    public int getTileWidth() {
    }
}

