package com.bumptech.glide.load.resource.transcode;

import com.bumptech.glide.util.MultiClassKey;
import java.util.HashMap;
import java.util.Map;

public class TranscoderRegistry {
    private static final MultiClassKey bzT;
    private final Map bzU;

    static {
        TranscoderRegistry.bzT = new MultiClassKey();
    }

    public TranscoderRegistry() {
        this.bzU = new HashMap();
    }

    public ResourceTranscoder Wwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, Class class1) {
        ResourceTranscoder resourceTranscoder0;
        if(class0.equals(class1)) {
            return UnitTranscoder.Dd();
        }
        MultiClassKey multiClassKey0 = TranscoderRegistry.bzT;
        synchronized(multiClassKey0) {
            TranscoderRegistry.bzT.Wwwwwwwwwwwwwwwwwwwwwwww(class0, class1);
            resourceTranscoder0 = (ResourceTranscoder)this.bzU.get(TranscoderRegistry.bzT);
        }
        if(resourceTranscoder0 != null) {
            return resourceTranscoder0;
        }
        throw new IllegalArgumentException("No transcoder registered for " + class0 + " and " + class1);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, Class class1, ResourceTranscoder resourceTranscoder0) {
    }
}

