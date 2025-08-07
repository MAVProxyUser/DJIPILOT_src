package dji.thirdparty.rx;

public interface Observer {
    void onCompleted();

    void onError(Throwable arg1);

    void onNext(Object arg1);
}

