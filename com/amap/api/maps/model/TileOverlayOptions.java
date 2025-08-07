package com.amap.api.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

public final class TileOverlayOptions implements Parcelable {
    public static final TileOverlayOptionsCreator CREATOR;
    private String diskCacheDir;
    private boolean diskCacheEnabled;
    private long diskCacheSize;
    private TileProvider mTileProvider;
    private final int mVersionCode;
    private boolean mVisible;
    private float mZIndex;
    private int memCacheSize;
    private boolean memoryCacheEnabled;

    static {
    }

    public TileOverlayOptions() {
    }

    TileOverlayOptions(int v, IBinder iBinder0, boolean z, float f) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public TileOverlayOptions diskCacheDir(String s) {
    }

    public TileOverlayOptions diskCacheEnabled(boolean z) {
        this.diskCacheEnabled = z;
        return this;
    }

    public TileOverlayOptions diskCacheSize(int v) {
    }

    public String getDiskCacheDir() {
        return this.diskCacheDir;
    }

    public boolean getDiskCacheEnabled() {
    }

    public long getDiskCacheSize() {
    }

    public int getMemCacheSize() {
    }

    public boolean getMemoryCacheEnabled() {
        return this.memoryCacheEnabled;
    }

    public TileProvider getTileProvider() {
    }

    public float getZIndex() {
        return this.mZIndex;
    }

    public boolean isVisible() {
    }

    public TileOverlayOptions memCacheSize(int v) {
        this.memCacheSize = v;
        return this;
    }

    public TileOverlayOptions memoryCacheEnabled(boolean z) {
        this.memoryCacheEnabled = z;
        return this;
    }

    public TileOverlayOptions tileProvider(TileProvider tileProvider0) {
    }

    public TileOverlayOptions visible(boolean z) {
        this.mVisible = z;
        return this;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.mVersionCode);
        parcel0.writeValue(this.mTileProvider);
        parcel0.writeByte(((byte)this.mVisible));
        parcel0.writeFloat(this.mZIndex);
        parcel0.writeInt(this.memCacheSize);
        parcel0.writeLong(this.diskCacheSize);
        parcel0.writeString(this.diskCacheDir);
        parcel0.writeByte(((byte)this.memoryCacheEnabled));
        parcel0.writeByte(((byte)this.diskCacheEnabled));
    }

    public TileOverlayOptions zIndex(float f) {
    }
}

