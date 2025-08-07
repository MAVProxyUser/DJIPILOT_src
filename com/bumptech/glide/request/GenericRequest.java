package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.Engine.LoadStatus;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.provider.LoadProvider;
import com.bumptech.glide.request.animation.GlideAnimationFactory;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Util;
import java.util.Queue;

public final class GenericRequest implements Request, ResourceCallback, SizeReadyCallback {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class Status extends Enum {
        public static final enum Status bAM;
        public static final enum Status bAN;
        public static final enum Status bAO;
        public static final enum Status bAP;
        public static final enum Status bAQ;
        public static final enum Status bAR;
        public static final enum Status bAS;
        public static final enum Status bAT;
        private static final Status[] bAU;

        static {
        }

        private Status(String s, int v) {
        }

        public static Status valueOf(String s) {
        }

        public static Status[] values() {
        }
    }

    private static final String TAG;
    private int bAA;
    private int bAB;
    private int bAC;
    private LoadProvider bAD;
    private RequestCoordinator bAE;
    private boolean bAF;
    private Target bAG;
    private float bAH;
    private Drawable bAI;
    private boolean bAJ;
    private LoadStatus bAK;
    private Status bAL;
    private static final Queue bAy;
    private static final double bAz;
    private Class bqC;
    private Object bqG;
    private Key bqH;
    private RequestListener bqL;
    private Drawable bqP;
    private GlideAnimationFactory bqS;
    private int bqT;
    private int bqU;
    private DiskCacheStrategy bqV;
    private Transformation bqW;
    private Drawable bqZ;
    private Engine brg;
    private Resource bvs;
    private Context context;
    private Priority priority;
    private long startTime;
    private final String tag;

    static {
    }

    @Override  // com.bumptech.glide.request.Request
    public boolean Dr() {
    }

    private Drawable Ds() {
    }

    private Drawable Dt() {
    }

    private Drawable Du() {
    }

    private boolean Dv() {
    }

    private boolean Dw() {
    }

    private boolean Dx() {
    }

    private void Dy() {
        RequestCoordinator requestCoordinator0 = this.bAE;
        if(requestCoordinator0 != null) {
            requestCoordinator0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
    }

    @Override  // com.bumptech.glide.request.target.SizeReadyCallback
    public void Llll(int v, int v1) {
    }

    private void Mmmmmmmmmmm(String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(Resource resource0) {
    }

    @Override  // com.bumptech.glide.request.ResourceCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0) {
        if(resource0 == null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Exception("Expected to receive a Resource<R> with an object of " + this.bqC + " inside, but instead got null."));
            return;
        }
        Object object0 = resource0.get();
        if(object0 != null && (this.bqC.isAssignableFrom(object0.getClass()))) {
            if(!this.Dv()) {
                this.Wwwwwwwwwwwwwwwwwwwwwwww(resource0);
                this.bAL = Status.bAP;
                return;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resource0, object0);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwww(resource0);
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("Expected to receive an object of ");
        stringBuilder0.append(this.bqC);
        stringBuilder0.append(" but instead got ");
        String s = "";
        Class class0 = object0 == null ? "" : object0.getClass();
        stringBuilder0.append(class0);
        stringBuilder0.append("{");
        stringBuilder0.append(object0);
        stringBuilder0.append("}");
        stringBuilder0.append(" inside Resource{");
        stringBuilder0.append(resource0);
        stringBuilder0.append("}.");
        if(object0 == null) {
            s = " To indicate failure return a null Resource object, rather than a Resource object containing null data.";
        }
        stringBuilder0.append(s);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Exception(stringBuilder0.toString()));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
        if(!this.Dw()) {
            return;
        }
        Drawable drawable0 = this.bqG == null ? this.Ds() : null;
        if(drawable0 == null) {
            drawable0 = this.Dt();
        }
        if(drawable0 == null) {
            drawable0 = this.Du();
        }
        this.bAG.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(exception0, drawable0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadProvider loadProvider0, Object object0, Key key0, Context context0, Priority priority0, Target target0, float f, Drawable drawable0, int v, Drawable drawable1, int v1, Drawable drawable2, int v2, RequestListener requestListener0, RequestCoordinator requestCoordinator0, Engine engine0, Transformation transformation0, Class class0, boolean z, GlideAnimationFactory glideAnimationFactory0, int v3, int v4, DiskCacheStrategy diskCacheStrategy0) {
    }

    @Override  // com.bumptech.glide.request.ResourceCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
    }

    public static GenericRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadProvider loadProvider0, Object object0, Key key0, Context context0, Priority priority0, Target target0, float f, Drawable drawable0, int v, Drawable drawable1, int v1, Drawable drawable2, int v2, RequestListener requestListener0, RequestCoordinator requestCoordinator0, Engine engine0, Transformation transformation0, Class class0, boolean z, GlideAnimationFactory glideAnimationFactory0, int v3, int v4, DiskCacheStrategy diskCacheStrategy0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0, Object object0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, String s1) {
    }

    @Override  // com.bumptech.glide.request.Request
    public void begin() {
    }

    void cancel() {
    }

    @Override  // com.bumptech.glide.request.Request
    public void clear() {
        Util.DS();
        if(this.bAL == Status.bAS) {
            return;
        }
        this.cancel();
        Resource resource0 = this.bvs;
        if(resource0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwww(resource0);
        }
        if(this.Dw()) {
            this.bAG.Kkkkkkkkkkkkkkk(this.Du());
        }
        this.bAL = Status.bAS;
    }

    @Override  // com.bumptech.glide.request.Request
    public boolean isCancelled() {
    }

    @Override  // com.bumptech.glide.request.Request
    public boolean isComplete() {
        return this.bAL == Status.bAP;
    }

    @Override  // com.bumptech.glide.request.Request
    public boolean isFailed() {
        return this.bAL == Status.bAQ;
    }

    @Override  // com.bumptech.glide.request.Request
    public boolean isPaused() {
    }

    @Override  // com.bumptech.glide.request.Request
    public boolean isRunning() {
    }

    @Override  // com.bumptech.glide.request.Request
    public void pause() {
    }

    @Override  // com.bumptech.glide.request.Request
    public void recycle() {
    }
}

