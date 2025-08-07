package dji.midware.interfaces;

public interface RecvDataCallback {
    void oneFrameComeIn();

    void resetVideoSurface(int arg1, int arg2);
}

