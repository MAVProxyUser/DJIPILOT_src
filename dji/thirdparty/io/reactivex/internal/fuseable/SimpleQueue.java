package dji.thirdparty.io.reactivex.internal.fuseable;

public interface SimpleQueue {
    void clear();

    boolean isEmpty();

    boolean offer(Object arg1);

    boolean offer(Object arg1, Object arg2);

    Object poll() throws Exception;
}

