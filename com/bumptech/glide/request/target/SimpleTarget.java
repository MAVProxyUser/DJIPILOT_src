package com.bumptech.glide.request.target;

import com.bumptech.glide.util.Util;

public abstract class SimpleTarget extends BaseTarget {
    private final int height;
    private final int width;

    public SimpleTarget() {
        this(0x80000000, 0x80000000);
    }

    public SimpleTarget(int v, int v1) {
        this.width = v;
        this.height = v1;
    }

    @Override  // com.bumptech.glide.request.target.Target
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SizeReadyCallback sizeReadyCallback0) {
        if(Util.Uuuuuuuuuuuu(this.width, this.height)) {
            sizeReadyCallback0.Llll(this.width, this.height);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.width + " and height: " + this.height + ", either provide dimensions in the constructor" + " or call override()");
    }
}

