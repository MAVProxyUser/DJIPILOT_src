package dji.thirdparty.io.reactivex;

public interface Emitter {
    void onComplete();

    void onError(Throwable arg1);

    void onNext(Object arg1);
}

