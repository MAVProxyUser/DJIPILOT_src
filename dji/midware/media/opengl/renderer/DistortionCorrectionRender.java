package dji.midware.media.opengl.renderer;

import androidx.core.util.Pools.SynchronizedPool;
import dji.log.DJILog;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.media.DJIDecodeServer.FrameFovType;
import dji.publics.DJIExecutor;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class DistortionCorrectionRender extends GLIdentityRender {
    class ParseLutTask implements Runnable {
        private int height;
        private File kYq;
        final DistortionCorrectionRender kYr;
        private int width;

        private ParseLutTask(DistortionCorrectionRender distortionCorrectionRender0, File file0, int v, int v1) {
        }

        ParseLutTask(DistortionCorrectionRender distortionCorrectionRender0, File file0, int v, int v1, dji.midware.media.opengl.renderer.DistortionCorrectionRender.1 distortionCorrectionRender$10) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, int v, int v1) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParseLutTask distortionCorrectionRender$ParseLutTask0, File file0, int v, int v1) {
        }

        private void recycle() {
        }

        @Override
        public void run() {
        }
    }

    private static final boolean DEBUG;
    private int height;
    private CameraType jqr;
    private FrameFovType kOy;
    private int kOz;
    private static final String kXZ;
    private static final int[] kYa;
    private static final int kYb;
    private static final int kYc;
    private static final int kYd;
    private boolean kYe;
    private Object kYf;
    private ArrayList kYg;
    private float[] kYh;
    private float[] kYi;
    private int[] kYj;
    private String kYk;
    private CountDownLatch kYl;
    private final SynchronizedPool kYm;
    private static final int kYn;
    private static final int kYo;
    private int width;

    static {
    }

    public DistortionCorrectionRender(boolean z) {
    }

    private void D(String s, String s1) {
    }

    private String Fv(int v) {
    }

    private String Kkkkkkkkkkkkkkkkkk(short v) {
    }

    private int Kkkkkkkkkkkkkkkkkkkkkk(CameraType dataCameraGetPushStateInfo$CameraType0) {
        if(dataCameraGetPushStateInfo$CameraType0 != CameraType.DJICameraTypeFC240 && dataCameraGetPushStateInfo$CameraType0 != CameraType.DJICameraTypeFC245_IMX477) {
            return dataCameraGetPushStateInfo$CameraType0 == CameraType.DJICameraTypeFC240_1 ? 1 : 0;
        }
        return 0x40;
    }

    private String Kkkkkkkkkkkkkkkkkkkkkkk(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    private String Www(byte b) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1, int v2) {
        return s + "_" + v + "x" + v1 + "_to_" + v + "x" + v1 + "_" + v2 + ".bin";
    }

    private float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, int v, int v1) throws IOException {
        FileInputStream fileInputStream0;
        float[] arr_f = new float[((int)(file0.length() / 2L))];
        try {
            fileInputStream0 = new FileInputStream(file0);
        }
        catch(Throwable throwable0) {
            fileInputStream0 = null;
            fileInputStream0.close();
            throw throwable0;
        }
        try {
            byte[] arr_b = new byte[0x32000];
            int v2 = fileInputStream0.read(arr_b);
            int v3 = 0;
            int v4 = 1;
            while(true) {
            label_10:
                if(v2 <= 0) {
                    goto label_39;
                }
                int v5 = v2 + v3;
                int v6 = 0;
                while(v6 < v5) {
                    if(v6 == v5 - 1) {
                        arr_b[0] = arr_b[v6];
                        v3 = 1;
                        goto label_29;
                    }
                    int v7 = arr_b[v6];
                    float f = ((float)((v7 >> 5 & 7) + ((arr_b[v6 + 1] & 0xFF) << 3))) + ((float)(v7 & 0x1F)) / 32.0f;
                    if(v4 % 2 == 0) {
                        arr_f[v4] = f / ((float)v);
                        v4 += 3;
                    }
                    else {
                        arr_f[v4] = f / ((float)v1);
                        --v4;
                    }
                    v6 += 2;
                }
                v3 = 0;
            label_29:
                if(v3 != 0) {
                    v2 = fileInputStream0.read(arr_b, 1, 0x31FFF);
                    goto label_10;
                }
                v2 = fileInputStream0.read(arr_b);
            }
        }
        catch(Throwable throwable0) {
        }
        fileInputStream0.close();
        throw throwable0;
    label_39:
        fileInputStream0.close();
        return arr_f;
    }

    private ParseLutTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, int v, int v1) {
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DistortionCorrectionRender distortionCorrectionRender0) {
        return distortionCorrectionRender0.kYg;
    }

    static SynchronizedPool Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DistortionCorrectionRender distortionCorrectionRender0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1, FrameFovType dJIDecodeServer$FrameFovType0) {
    }

    static CountDownLatch Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DistortionCorrectionRender distortionCorrectionRender0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DistortionCorrectionRender distortionCorrectionRender0, String s, String s1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1, String s1, int v2, int v3) throws IOException, RuntimeException, InterruptedException {
        long v6;
        File file1;
        this.dCU();
        File file0 = new File(s);
        File[] arr_file = file0.listFiles();
        long v4 = System.currentTimeMillis();
        if(arr_file.length <= 1) {
            for(int v5 = 0; v5 < arr_file.length; ++v5) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_file[v5], v, v1).run();
            }
            file1 = file0;
            v6 = v4;
        }
        else {
            int v7 = Math.max(0, v2 - 2);
            int v8 = Math.min(arr_file.length - 1, v2 + 2);
            this.kYl = new CountDownLatch(v8 - v7 + 1);
            int v9 = v7;
            while(v9 <= v8) {
                File file2 = new File(s + "/" + this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s1, v, v1, v9));
                if((file2.exists()) && (file2.isFile())) {
                    DJIExecutor.dMt().execute(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file2, v, v1));
                }
                else {
                    DJILog.saveLog(("first load error, file:" + file2.getPath() + "exist=" + file2.exists() + " isFile=" + file2.isFile()), "distrotion_correction");
                    this.kYl.countDown();
                }
                ++v9;
                file0 = file0;
            }
            file1 = file0;
            v6 = v4;
            this.kYl.await(2L, TimeUnit.SECONDS);
            for(int v10 = 0; v10 < v3; ++v10) {
                if(v10 < v7 || v10 > v8) {
                    File file3 = new File(s + "/" + this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s1, v, v1, v10));
                    if((file3.exists()) && (file3.isFile())) {
                        DJIExecutor.dMt().execute(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file3, v, v1));
                    }
                    else {
                        DJILog.saveLog(("second load error, file:" + file3.getPath() + "exist=" + file3.exists() + " isFile=" + file3.isFile()), "distrotion_correction");
                    }
                }
            }
        }
        long v11 = System.currentTimeMillis() - v6;
        this.D(DistortionCorrectionRender.TAG, "updateUvDataList: parseCost=" + v11);
        DJILog.saveLog(("width=" + v + " height=" + v1 + " dir=" + file1.getPath() + " parseCost=" + v11), "distrotion_correction");
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[] arr_f1, int[] arr_v) {
    }

    static float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DistortionCorrectionRender distortionCorrectionRender0, File file0, int v, int v1) throws IOException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, int v, int v1, int v2, FrameFovType dJIDecodeServer$FrameFovType0) {
    }

    private boolean cS(int v, int v1) {
    }

    private float[] cT(int v, int v1) {
    }

    private int[] cU(int v, int v1) {
    }

    private void dCU() {
    }

    private boolean dCV() {
    }

    private boolean dCW() {
        this.dCU();
        boolean z = this.kYV != this.kYh;
        this.kYV = this.kYh;
        this.kYW = this.kYi;
        this.kYX = this.kYj;
        return z;
    }

    @Override  // dji.midware.media.opengl.renderer.GLRenderBase
    public void init() {
    }

    public void uP(boolean z) {
        this.kYe = z;
    }

    class dji.midware.media.opengl.renderer.DistortionCorrectionRender.1 {
        static final int[] kYp;

        static {
        }
    }

}

