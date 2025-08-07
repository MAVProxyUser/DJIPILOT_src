package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.load.model.ImageVideoModelLoader;
import com.bumptech.glide.load.model.ImageVideoWrapper;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.load.resource.gifbitmap.GifBitmapWrapper;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.RequestTracker;
import com.bumptech.glide.provider.DataLoadProvider;
import com.bumptech.glide.provider.FixedLoadProvider;
import com.bumptech.glide.request.FutureTarget;
import com.bumptech.glide.request.target.Target;

public class DrawableTypeRequest extends DrawableRequestBuilder implements DownloadOptions {
    private final OptionsApplier bqA;
    private final ModelLoader bqx;
    private final ModelLoader bqy;

    DrawableTypeRequest(Class class0, ModelLoader modelLoader0, ModelLoader modelLoader1, Context context0, Glide glide0, RequestTracker requestTracker0, Lifecycle lifecycle0, OptionsApplier requestManager$OptionsApplier0) {
        super(context0, class0, DrawableTypeRequest.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(glide0, modelLoader0, modelLoader1, GifBitmapWrapper.class, GlideDrawable.class, null), glide0, requestTracker0, lifecycle0);
        this.bqx = modelLoader0;
        this.bqy = modelLoader1;
        this.bqA = requestManager$OptionsApplier0;
    }

    public BitmapTypeRequest Ad() {
    }

    public GifTypeRequest Ae() {
    }

    private GenericTranscodeRequest Af() {
    }

    @Override  // com.bumptech.glide.DownloadOptions
    public FutureTarget Oooooo(int v, int v1) {
    }

    private static FixedLoadProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Glide glide0, ModelLoader modelLoader0, ModelLoader modelLoader1, Class class0, Class class1, ResourceTranscoder resourceTranscoder0) {
        if(modelLoader0 == null && modelLoader1 == null) {
            return null;
        }
        if(resourceTranscoder0 == null) {
            resourceTranscoder0 = glide0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(class0, class1);
        }
        DataLoadProvider dataLoadProvider0 = glide0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageVideoWrapper.class, class0);
        return new FixedLoadProvider(new ImageVideoModelLoader(modelLoader0, modelLoader1), resourceTranscoder0, dataLoadProvider0);
    }

    @Override  // com.bumptech.glide.DownloadOptions
    public Target Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Target target0) {
    }
}

