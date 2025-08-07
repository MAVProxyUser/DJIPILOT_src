package com.davemorrissey.labs.subscaleview;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;

public final class ImageSource {
    static final String ASSET_SCHEME;
    static final String FILE_SCHEME;
    private final Bitmap bitmap;
    private boolean cached;
    private final Integer resource;
    private int sHeight;
    private Rect sRegion;
    private int sWidth;
    private boolean tile;
    private final Uri uri;

    private ImageSource(int v) {
    }

    private ImageSource(Bitmap bitmap0, boolean z) {
    }

    private ImageSource(Uri uri0) {
    }

    public static ImageSource asset(String s) {
    }

    public static ImageSource bitmap(Bitmap bitmap0) {
    }

    public static ImageSource cachedBitmap(Bitmap bitmap0) {
    }

    public ImageSource dimensions(int v, int v1) {
    }

    protected final Bitmap getBitmap() {
    }

    protected final Integer getResource() {
    }

    protected final int getSHeight() {
        return this.sHeight;
    }

    protected final Rect getSRegion() {
        return this.sRegion;
    }

    protected final int getSWidth() {
    }

    protected final boolean getTile() {
    }

    protected final Uri getUri() {
    }

    protected final boolean isCached() {
    }

    public ImageSource region(Rect rect0) {
    }

    public static ImageSource resource(int v) {
        return new ImageSource(v);
    }

    private void setInvariants() {
    }

    public ImageSource tiling(boolean z) {
    }

    public ImageSource tilingDisabled() {
    }

    public ImageSource tilingEnabled() {
    }

    public static ImageSource uri(Uri uri0) {
    }

    public static ImageSource uri(String s) {
    }
}

