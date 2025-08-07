package com.bumptech.glide.provider;

import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;

public class ChildLoadProvider implements LoadProvider, Cloneable {
    private final LoadProvider bAu;
    private ResourceTranscoder buS;
    private ResourceEncoder bvB;
    private Encoder bvC;
    private ResourceDecoder bvz;
    private ResourceDecoder bzQ;

    public ChildLoadProvider(LoadProvider loadProvider0) {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public ResourceDecoder CA() {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public ResourceDecoder CB() {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public Encoder CC() {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public ResourceEncoder CD() {
    }

    @Override  // com.bumptech.glide.provider.LoadProvider
    public ModelLoader Dn() {
    }

    @Override  // com.bumptech.glide.provider.LoadProvider
    public ResourceTranscoder Do() {
    }

    public ChildLoadProvider Dp() {
        try {
            return (ChildLoadProvider)super.clone();
        }
        catch(CloneNotSupportedException cloneNotSupportedException0) {
            throw new RuntimeException(cloneNotSupportedException0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(ResourceDecoder resourceDecoder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(ResourceDecoder resourceDecoder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Encoder encoder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceEncoder resourceEncoder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceTranscoder resourceTranscoder0) {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }
}

