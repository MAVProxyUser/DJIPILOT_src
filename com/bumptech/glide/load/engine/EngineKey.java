package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

class EngineKey implements Key {
    private final Key bqH;
    private final Transformation bqW;
    private final ResourceTranscoder buS;
    private final ResourceDecoder bvA;
    private final ResourceEncoder bvB;
    private final Encoder bvC;
    private String bvD;
    private Key bvE;
    private static final String bvy;
    private final ResourceDecoder bvz;
    private int hashCode;
    private final int height;
    private final String id;
    private final int width;

    public EngineKey(String s, Key key0, int v, int v1, ResourceDecoder resourceDecoder0, ResourceDecoder resourceDecoder1, Transformation transformation0, ResourceEncoder resourceEncoder0, ResourceTranscoder resourceTranscoder0, Encoder encoder0) {
        this.id = s;
        this.bqH = key0;
        this.width = v;
        this.height = v1;
        this.bvz = resourceDecoder0;
        this.bvA = resourceDecoder1;
        this.bqW = transformation0;
        this.bvB = resourceEncoder0;
        this.buS = resourceTranscoder0;
        this.bvC = encoder0;
    }

    public Key BG() {
    }

    @Override  // com.bumptech.glide.load.Key
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MessageDigest messageDigest0) throws UnsupportedEncodingException {
        byte[] arr_b = ByteBuffer.allocate(8).putInt(this.width).putInt(this.height).array();
        this.bqH.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(messageDigest0);
        messageDigest0.update(this.id.getBytes("UTF-8"));
        messageDigest0.update(arr_b);
        String s = "";
        messageDigest0.update((this.bvz == null ? "" : this.bvz.getId()).getBytes("UTF-8"));
        messageDigest0.update((this.bvA == null ? "" : this.bvA.getId()).getBytes("UTF-8"));
        messageDigest0.update((this.bqW == null ? "" : this.bqW.getId()).getBytes("UTF-8"));
        messageDigest0.update((this.bvB == null ? "" : this.bvB.getId()).getBytes("UTF-8"));
        Encoder encoder0 = this.bvC;
        if(encoder0 != null) {
            s = encoder0.getId();
        }
        messageDigest0.update(s.getBytes("UTF-8"));
    }

    @Override  // com.bumptech.glide.load.Key
    public boolean equals(Object object0) {
    }

    @Override  // com.bumptech.glide.load.Key
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

