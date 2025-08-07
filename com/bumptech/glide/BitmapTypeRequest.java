package com.bumptech.glide;

import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap;
import com.bumptech.glide.load.model.ImageVideoModelLoader;
import com.bumptech.glide.load.model.ImageVideoWrapper;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.provider.DataLoadProvider;
import com.bumptech.glide.provider.FixedLoadProvider;

public class BitmapTypeRequest extends BitmapRequestBuilder {
    private final OptionsApplier bqA;
    private final ModelLoader bqx;
    private final ModelLoader bqy;
    private final Glide bqz;

    BitmapTypeRequest(GenericRequestBuilder genericRequestBuilder0, ModelLoader modelLoader0, ModelLoader modelLoader1, OptionsApplier requestManager$OptionsApplier0) {
    }

    private static FixedLoadProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Glide glide0, ModelLoader modelLoader0, ModelLoader modelLoader1, Class class0, ResourceTranscoder resourceTranscoder0) {
        if(modelLoader0 == null && modelLoader1 == null) {
            return null;
        }
        if(resourceTranscoder0 == null) {
            resourceTranscoder0 = glide0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap.class, class0);
        }
        DataLoadProvider dataLoadProvider0 = glide0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageVideoWrapper.class, Bitmap.class);
        return new FixedLoadProvider(new ImageVideoModelLoader(modelLoader0, modelLoader1), resourceTranscoder0, dataLoadProvider0);
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap.CompressFormat bitmap$CompressFormat0, int v) {
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceTranscoder resourceTranscoder0, Class class0) {
        BitmapRequestBuilder bitmapRequestBuilder0 = new BitmapRequestBuilder(BitmapTypeRequest.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bqz, this.bqx, this.bqy, class0, resourceTranscoder0), class0, this);
        return (BitmapRequestBuilder)this.bqA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(bitmapRequestBuilder0);
    }

    public BitmapRequestBuilder zV() {
    }
}

