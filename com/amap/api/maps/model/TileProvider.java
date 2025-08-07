package com.amap.api.maps.model;

public interface TileProvider {
    public static final Tile NO_TILE;

    static {
        TileProvider.NO_TILE = Tile.obtain(-1, -1, null);
    }

    Tile getTile(int arg1, int arg2, int arg3);

    int getTileHeight();

    int getTileWidth();
}

