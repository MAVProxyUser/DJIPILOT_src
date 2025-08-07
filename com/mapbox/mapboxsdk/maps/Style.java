package com.mapbox.mapboxsdk.maps;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.util.Pair;
import com.mapbox.mapboxsdk.style.layers.Layer;
import com.mapbox.mapboxsdk.style.layers.TransitionOptions;
import com.mapbox.mapboxsdk.style.light.Light;
import com.mapbox.mapboxsdk.style.sources.Source;
import com.mapbox.mapboxsdk.utils.BitmapUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Style {
    static class BitmapImageConversionTask extends AsyncTask {
        private WeakReference ijU;

        BitmapImageConversionTask(NativeMap nativeMap0) {
            this.ijU = new WeakReference(nativeMap0);
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Image[] arr_image) {
        }

        protected Image[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageWrapper[] arr_style$Builder$ImageWrapper) {
        }

        @Override  // android.os.AsyncTask
        protected Object doInBackground(Object[] arr_object) {
        }

        @Override  // android.os.AsyncTask
        protected void onPostExecute(Object object0) {
        }
    }

    public static class Builder {
        public static class ImageWrapper {
            Bitmap bitmap;
            String id;
            List ika;
            List ikb;
            ImageContent ikc;
            boolean sdf;

            public ImageWrapper(String s, Bitmap bitmap0, boolean z) {
            }

            public ImageWrapper(String s, Bitmap bitmap0, boolean z, List list0, List list1, ImageContent imageContent0) {
            }

            public static ImageWrapper[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, boolean z) {
            }

            public static ImageWrapper[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, boolean z, List list0, List list1, ImageContent imageContent0) {
            }

            public boolean cvB() {
            }

            public List cvC() {
            }

            public List cvD() {
            }

            public ImageContent cvE() {
                return this.ikc;
            }

            public Bitmap getBitmap() {
            }

            public String getId() {
            }
        }

        public class LayerAboveWrapper extends LayerWrapper {
            String ikd;
            final Builder ike;

            LayerAboveWrapper(Builder style$Builder0, Layer layer0, String s) {
            }

            public String cvF() {
                return this.ikd;
            }
        }

        public class LayerAtWrapper extends LayerWrapper {
            final Builder ike;
            int index;

            LayerAtWrapper(Layer layer0, int v) {
                super(style$Builder0, layer0);
                this.index = v;
            }

            public int getIndex() {
            }
        }

        public class LayerBelowWrapper extends LayerWrapper {
            final Builder ike;
            String ikf;

            LayerBelowWrapper(Layer layer0, String s) {
                super(style$Builder0, layer0);
                this.ikf = s;
            }

            public String cvG() {
            }
        }

        public class LayerWrapper {
            Layer gZY;
            final Builder ike;

            LayerWrapper(Builder style$Builder0, Layer layer0) {
            }

            public Layer bVV() {
            }
        }

        private final List bcI;
        private final List ijV;
        private final List ijW;
        private TransitionOptions ijX;
        private String ijY;
        private String ijZ;

        public Builder() {
            this.ijV = new ArrayList();
            this.bcI = new ArrayList();
            this.ijW = new ArrayList();
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwww(TransitionOptions transitionOptions0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0) {
        }

        static TransitionOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder style$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0, String s) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Drawable drawable0) {
        }

        static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder style$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0) {
            LayerWrapper style$Builder$LayerWrapper0 = new LayerWrapper(this, layer0);
            this.bcI.add(style$Builder$LayerWrapper0);
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0, String s) {
        }

        static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder style$Builder0) {
            return style$Builder0.bcI;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Source source0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0, List list0, List list1, ImageContent imageContent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0, boolean z) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0, boolean z, List list0, List list1, ImageContent imageContent0) {
            ImageWrapper style$Builder$ImageWrapper0 = new ImageWrapper(s, bitmap0, z, list0, list1, imageContent0);
            this.ijW.add(style$Builder$ImageWrapper0);
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Drawable drawable0, List list0, List list1, ImageContent imageContent0) {
        }

        static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder style$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0, int v) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Pair[] arr_pair) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pair[] arr_pair) {
            for(int v = 0; v < arr_pair.length; ++v) {
                Pair pair0 = arr_pair[v];
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((String)pair0.first), ((Bitmap)pair0.second), false);
            }
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Drawable drawable0, boolean z) {
            Bitmap bitmap0 = BitmapUtils.Kkkkkkkkkk(drawable0);
            if(bitmap0 != null) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, bitmap0, z);
            }
            throw new IllegalArgumentException("Provided drawable couldn\'t be converted to a Bitmap.");
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Drawable drawable0, boolean z, List list0, List list1, ImageContent imageContent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Pair[] arr_pair) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pair[] arr_pair) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, arr_pair);
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer[] arr_layer) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Source[] arr_source) {
        }

        Style Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NativeMap nativeMap0) {
        }

        public List cvA() {
            return this.ijW;
        }

        public List cvq() {
            return this.ijV;
        }

        TransitionOptions cvr() {
        }

        public String cvy() {
        }

        public String getUri() {
        }

        public Builder qD(String s) {
        }

        public Builder qE(String s) {
        }

        public Builder qF(String s) {
            this.ijZ = s;
            return this;
        }

        public List tX() {
        }
    }

    public interface OnStyleLoaded {
        void onStyleLoaded(Style arg1);
    }

    public @interface StyleUrl {
    }

    private final NativeMap igi;
    static final String ijG;
    private final HashMap ijH;
    private final HashMap ijI;
    private final HashMap ijJ;
    private final Builder ijK;
    private boolean ijL;
    public static final String ijM;
    public static final String ijN;
    public static final String ijO;
    public static final String ijP;
    public static final String ijQ;
    public static final String ijR;
    public static final String ijS;
    public static final String ijT;

    private Style(Builder style$Builder0, NativeMap nativeMap0) {
    }

    Style(Builder style$Builder0, NativeMap nativeMap0, com.mapbox.mapboxsdk.maps.Style.1 style$10) {
    }

    public boolean BG(int v) {
        this.qC("removeLayerAt");
        return this.igi.BG(v);
    }

    public void Wwwwwwwwwwwwww(HashMap hashMap0) {
    }

    public void Wwwwwwwwwwwwwww(HashMap hashMap0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hashMap0, false);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(TransitionOptions transitionOptions0) {
        this.qC("setTransition");
        this.igi.Wwwwwwwwwwwwwwwwwwwwwwwwwww(transitionOptions0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Drawable drawable0) {
        Bitmap bitmap0 = BitmapUtils.Kkkkkkkkkk(drawable0);
        if(bitmap0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, bitmap0, false);
            return;
        }
        throw new IllegalArgumentException("Provided drawable couldn\'t be converted to a Bitmap.");
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Drawable drawable0) {
        Bitmap bitmap0 = BitmapUtils.Kkkkkkkkkk(drawable0);
        if(bitmap0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, bitmap0, false);
            return;
        }
        throw new IllegalArgumentException("Provided drawable couldn\'t be converted to a Bitmap.");
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0) {
        this.qC("addLayer");
        this.igi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(layer0);
        String s = layer0.getId();
        this.ijI.put(s, layer0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0, List list0, List list1, ImageContent imageContent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0, boolean z, List list0, List list1, ImageContent imageContent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Drawable drawable0, List list0, List list1, ImageContent imageContent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, List list0, List list1, ImageContent imageContent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, boolean z, List list0, List list1, ImageContent imageContent0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Source source0) {
    }

    public static Image Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageWrapper style$Builder$ImageWrapper0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Source source0) {
        this.qC("addSource");
        this.igi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(source0);
        String s = source0.getId();
        this.ijH.put(s, source0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0, List list0, List list1, ImageContent imageContent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0, boolean z, List list0, List list1, ImageContent imageContent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Drawable drawable0, List list0, List list1, ImageContent imageContent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, List list0, List list1, ImageContent imageContent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, boolean z, List list0, List list1, ImageContent imageContent0) {
        this.qC("addImage");
        Image[] arr_image = new Image[hashMap0.size()];
        ImageWrapper[] arr_style$Builder$ImageWrapper = ImageWrapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hashMap0, z, list0, list1, imageContent0);
        int v1 = 0;
        for(int v = 0; v < arr_style$Builder$ImageWrapper.length; ++v) {
            arr_image[v1] = Style.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_style$Builder$ImageWrapper[v]);
            ++v1;
        }
        this.igi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_image);
    }

    void clear() {
    }

    public boolean cvp() {
    }

    public List cvq() {
    }

    public Light cvs() {
    }

    public String cvy() {
        this.qC("getJson");
        return this.igi.cvo();
    }

    public TransitionOptions cvz() {
    }

    public String getUri() {
    }

    public String getUrl() {
    }

    public void no(String s) {
    }

    void onDidFinishLoadingStyle() {
    }

    public Source qA(String s) {
    }

    public Layer qB(String s) {
        this.qC("getLayerAs");
        return this.igi.qs(s);
    }

    private void qC(String s) {
    }

    public Layer qs(String s) {
    }

    public boolean qt(String s) {
        this.qC("removeLayer");
        this.ijI.remove(s);
        return this.igi.qt(s);
    }

    public Source qu(String s) {
    }

    public boolean qv(String s) {
    }

    public Bitmap qw(String s) {
    }

    public List tX() {
    }

    class com.mapbox.mapboxsdk.maps.Style.1 {
    }

}

