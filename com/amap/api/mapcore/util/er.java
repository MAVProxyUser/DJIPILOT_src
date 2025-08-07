package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.amap.api.maps.model.Tile;
import com.amap.api.maps.model.TileProvider;

public class er extends es {
    private TileProvider e;

    public er(Context context0, int v, int v1) {
        super(context0, v, v1);
        this.e = null;
        this.a(context0);
    }

    private void a(Context context0) {
    }

    @Override  // com.amap.api.mapcore.util.es
    protected Bitmap a(Object object0) {
    }

    public void a(TileProvider tileProvider0) {
    }

    private void b(Context context0) {
    }

    private Bitmap c(a dc$a0) {
        try {
            Tile tile0 = this.e.getTile(dc$a0.a, dc$a0.b, dc$a0.c);
            if(tile0 != null && tile0 != TileProvider.NO_TILE) {
                return BitmapFactory.decodeByteArray(tile0.data, 0, tile0.data.length);
            }
        }
        catch(Throwable unused_ex) {
        }
        return null;
    }
}

