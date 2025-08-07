package dji.thirdparty.io.reactivex.internal.fuseable;

public interface QueueFuseable extends SimpleQueue {
    public static final int ANY;
    public static final int ASYNC;
    public static final int BOUNDARY;
    public static final int NONE;
    public static final int SYNC;

    int requestFusion(int arg1);
}

