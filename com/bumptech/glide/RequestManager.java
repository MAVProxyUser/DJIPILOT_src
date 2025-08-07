package com.bumptech.glide;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.file_descriptor.FileDescriptorModelLoader;
import com.bumptech.glide.load.model.stream.StreamByteArrayLoader;
import com.bumptech.glide.load.model.stream.StreamModelLoader;
import com.bumptech.glide.manager.ConnectivityMonitor.ConnectivityListener;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.bumptech.glide.manager.RequestTracker;
import com.bumptech.glide.signature.ApplicationVersionSignature;
import com.bumptech.glide.signature.MediaStoreSignature;
import com.bumptech.glide.util.Util;
import java.io.File;
import java.net.URL;

public class RequestManager implements LifecycleListener {
    public interface DefaultOptions {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GenericRequestBuilder arg1);
    }

    public final class GenericModelRequest {
        public final class GenericTypeRequest {
            private final Class bqB;
            private final Object bqG;
            private final boolean brL;
            final GenericModelRequest brM;

            GenericTypeRequest(GenericModelRequest requestManager$GenericModelRequest0, Class class0) {
            }

            GenericTypeRequest(GenericModelRequest requestManager$GenericModelRequest0, Object object0) {
            }

            public GenericTranscodeRequest Wwwwwwww(Class class0) {
            }
        }

        final RequestManager brK;
        private final ModelLoader brc;
        private final Class brd;

        GenericModelRequest(RequestManager requestManager0, ModelLoader modelLoader0, Class class0) {
        }

        public GenericTypeRequest Illllllllllllllllll(Object object0) {
        }

        public GenericTypeRequest Wwwwwwwww(Class class0) {
        }

        static Class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GenericModelRequest requestManager$GenericModelRequest0) {
        }

        static ModelLoader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GenericModelRequest requestManager$GenericModelRequest0) {
        }
    }

    public final class ImageModelRequest {
        final RequestManager brK;
        private final ModelLoader brN;

        ImageModelRequest(RequestManager requestManager0, ModelLoader modelLoader0) {
        }

        public DrawableTypeRequest Illlllllllllllllllllll(Object object0) {
        }

        public DrawableTypeRequest Wwwwwwwwwww(Class class0) {
            Context context0 = RequestManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.brK);
            Glide glide0 = RequestManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.brK);
            RequestTracker requestTracker0 = RequestManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.brK);
            Lifecycle lifecycle0 = this.brK.bqE;
            OptionsApplier requestManager$OptionsApplier0 = RequestManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.brK);
            return (DrawableTypeRequest)RequestManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.brK).Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DrawableTypeRequest(class0, this.brN, null, context0, glide0, requestTracker0, lifecycle0, requestManager$OptionsApplier0));
        }
    }

    class OptionsApplier {
        final RequestManager brK;

        public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(GenericRequestBuilder genericRequestBuilder0) {
        }
    }

    static class RequestManagerConnectivityListener implements ConnectivityListener {
        private final RequestTracker bqD;

        public RequestManagerConnectivityListener(RequestTracker requestTracker0) {
        }

        @Override  // com.bumptech.glide.manager.ConnectivityMonitor$ConnectivityListener
        public void Zzzzzzzz(boolean z) {
            if(z) {
                this.bqD.Dl();
            }
        }
    }

    public final class VideoModelRequest {
        final RequestManager brK;
        private final ModelLoader brN;

        VideoModelRequest(ModelLoader modelLoader0) {
            this.brN = modelLoader0;
        }

        public DrawableTypeRequest Illlllllllllllllllllll(Object object0) {
        }
    }

    private final OptionsApplier bqA;
    private final RequestTracker bqD;
    private final Lifecycle bqE;
    private final Glide bqz;
    private final RequestManagerTreeNode brH;
    private DefaultOptions brI;
    private final Context context;

    public RequestManager(Context context0, Lifecycle lifecycle0, RequestManagerTreeNode requestManagerTreeNode0) {
    }

    RequestManager(Context context0, Lifecycle lifecycle0, RequestManagerTreeNode requestManagerTreeNode0, RequestTracker requestTracker0, ConnectivityMonitorFactory connectivityMonitorFactory0) {

        class com.bumptech.glide.RequestManager.1 implements Runnable {
            final Lifecycle brJ;
            final RequestManager brK;

            com.bumptech.glide.RequestManager.1(RequestManager requestManager0, Lifecycle lifecycle0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void AC() {
    }

    public void AD() {
    }

    public void AE() {
    }

    public void AF() {
        Util.DS();
        this.AE();
        for(Object object0: this.brH.De()) {
            ((RequestManager)object0).AE();
        }
    }

    public DrawableTypeRequest AG() {
    }

    public DrawableTypeRequest AH() {
    }

    public DrawableTypeRequest AI() {
    }

    public DrawableTypeRequest AJ() {
        return this.Wwwwwwwwww(File.class);
    }

    public DrawableTypeRequest AK() {
        return (DrawableTypeRequest)this.Wwwwwwwwww(Integer.class).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ApplicationVersionSignature.Illlllllllllllllllll(this.context));
    }

    public DrawableTypeRequest AL() {
    }

    public DrawableTypeRequest AM() {
    }

    public DrawableTypeRequest Ccccccccccc(String s) {
    }

    static Class Illlllllllllllllllll(Object object0) {
        return RequestManager.Illllllllllllllllllll(object0);
    }

    private static Class Illllllllllllllllllll(Object object0) {
    }

    public DrawableTypeRequest Illlllllllllllllllllll(Object object0) {
        return (DrawableTypeRequest)this.Wwwwwwwwww(RequestManager.Illllllllllllllllllll(object0)).Illllllllllllllllllllllllll(object0);
    }

    private DrawableTypeRequest Wwwwwwwwww(Class class0) {
        ModelLoader modelLoader0 = Glide.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(class0, this.context);
        ModelLoader modelLoader1 = Glide.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(class0, this.context);
        if(class0 != null && modelLoader0 == null && modelLoader1 == null) {
            throw new IllegalArgumentException("Unknown type " + class0 + ". You must provide a Model of a type for" + " which there is a registered ModelLoader, if you are using a custom model, you must first call" + " Glide#register with a ModelLoaderFactory for your custom model class");
        }
        DrawableTypeRequest drawableTypeRequest0 = new DrawableTypeRequest(class0, modelLoader0, modelLoader1, this.context, this.bqz, this.bqD, this.bqE, this.bqA);
        return (DrawableTypeRequest)this.bqA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawableTypeRequest0);
    }

    public DrawableTypeRequest Wwwwwwwwwww(Class class0) {
    }

    public DrawableTypeRequest Wwwwwwwwwwwwwwwwwww(byte[] arr_b) {
    }

    public DrawableTypeRequest Wwwwwwwwwwwwwwwwwwwww(Uri uri0) {
    }

    public DrawableTypeRequest Wwwwwwwwwwwwwwwwwwwww(File file0) {
    }

    public DrawableTypeRequest Wwwwwwwwwwwwwwwwwwwwww(Uri uri0) {
    }

    static DefaultOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestManager requestManager0) {
    }

    static OptionsApplier Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestManager requestManager0) {
        return requestManager0.bqA;
    }

    static RequestTracker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestManager requestManager0) {
    }

    static Glide Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestManager requestManager0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestManager requestManager0) {
        return requestManager0.context;
    }

    @Deprecated
    public DrawableTypeRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, String s, long v, int v1) {
        MediaStoreSignature mediaStoreSignature0 = new MediaStoreSignature(s, v, v1);
        return (DrawableTypeRequest)this.Wwwwwwwwwwwwwwwwwwwww(uri0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaStoreSignature0);
    }

    public DrawableTypeRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0) {
    }

    public DrawableTypeRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(URL uRL0) {
    }

    public DrawableTypeRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, String s) {
    }

    public GenericModelRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ModelLoader modelLoader0, Class class0) {
    }

    public ImageModelRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StreamByteArrayLoader streamByteArrayLoader0) {
    }

    public ImageModelRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StreamModelLoader streamModelLoader0) {
    }

    public VideoModelRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileDescriptorModelLoader fileDescriptorModelLoader0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultOptions requestManager$DefaultOptions0) {
    }

    public boolean isPaused() {
    }

    @Override  // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    public void onLowMemory() {
    }

    @Override  // com.bumptech.glide.manager.LifecycleListener
    public void onStart() {
    }

    @Override  // com.bumptech.glide.manager.LifecycleListener
    public void onStop() {
        this.AC();
    }

    public void onTrimMemory(int v) {
        this.bqz.dJ(v);
    }
}

