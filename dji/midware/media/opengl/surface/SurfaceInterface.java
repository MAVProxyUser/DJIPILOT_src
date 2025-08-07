package dji.midware.media.opengl.surface;

import android.graphics.SurfaceTexture.OnFrameAvailableListener;
import android.view.Surface;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.media.DJIDecodeServer.FrameFovType;
import dji.midware.media.IDJIVideoDecoder;

public interface SurfaceInterface extends SurfaceTexture.OnFrameAvailableListener {
    void Illlllllllllllllllllllll(String arg1, int arg2);

    void Kkkkkkkkkkkkkkkkkk(int arg1, int arg2, int arg3, int arg4);

    void Wwwwwwwwwwwwwww(boolean arg1, int arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, int arg2, int arg3);

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, Object arg2, int arg3, int arg4, int arg5);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, int arg2, BitmapCallback arg3);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType arg1, int arg2, int arg3, int arg4, FrameFovType arg5);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IDJIVideoDecoder arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, int arg2, int arg3, int arg4, int arg5);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, int arg2, int arg3, int arg4, int arg5, boolean arg6, boolean arg7);

    void cV(int arg1, int arg2);

    void dDq();

    void dDr();

    void destroy();

    void dn(float arg1);

    void fh(Object arg1);

    Surface getInputSurface();

    long getLastExtraDrawTime(String arg1);

    boolean getPeakFocusEnable();

    float getPeakFocusThreshold();

    byte[] getRgbaData(int arg1, int arg2);

    int getSecondaryOutputInterval(String arg1);

    byte[] getYuvData(int arg1, int arg2);

    void setPeakFocusEnable(boolean arg1);

    void setPeakFocusThreshold(float arg1);

    void setSecondaryOutputInterval(String arg1, int arg2);

    void setSecondaryOutputSurface(String arg1, Object arg2, int arg3, int arg4, int arg5, int arg6);

    void uQ(boolean arg1);

    void uS(boolean arg1);

    int zs(String arg1);
}

