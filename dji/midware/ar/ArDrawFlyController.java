package dji.midware.ar;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import dji.logic.vision.DJITrajectoryHelper.TrajectoryEvent;
import dji.logic.vision.DJITrajectoryHelper.TrajectoryInfo;
import dji.midware.ar.min3d.Shared;
import dji.midware.ar.min3d.Utils;
import dji.midware.ar.min3d.core.Object3d;
import dji.midware.ar.min3d.core.Object3dContainer;
import dji.midware.ar.min3d.objectPrimitives.Box;
import dji.midware.ar.min3d.vos.Color4;
import dji.midware.ar.min3d.vos.Number3d;
import dji.midware.data.model.P3.DataEyeGetPushTrajectory.PolynomialTrajectory;
import dji.midware.data.model.P3.DataEyeGetPushUAVState;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.opengles.GL10;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class ArDrawFlyController extends ArControllerBase {
    public interface ArDrawFlyControllerListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, float arg2, float arg3, float arg4);

        void cA(float arg1);
    }

    static class ArPointInfo {
        public float jVP;
        public float jVQ;
        public float jVR;
        public float jVS;
        public float jVT;
        public float jVU;

        public ArPointInfo() {
        }

        public ArPointInfo(float f, float f1, float f2, float f3, float f4, float f5) {
            this.jVP = f1;
            this.jVQ = f;
            this.jVR = -f2;
            this.jVR = 0.0f;
            this.jVS = f4;
            this.jVT = f3;
            this.jVU = -f5;
            this.jVU = 0.0f;
        }

        public Number3d djL() {
        }

        @Override
        public String toString() {
        }
    }

    private static final String TAG;
    private static ArDrawFlyController jUR;
    private GL10 jUS;
    private List jUT;
    private List jUU;
    private Object3dContainer jUV;
    private Object3d jUW;
    private Object3d jUX;
    private Object3dContainer jUY;
    private Object3d jUZ;
    private long jVA;
    private static final String jVB;
    private static final String jVC;
    private int jVD;
    private float jVE;
    private static final String jVF;
    private static final String jVG;
    private static final String jVH;
    int jVI;
    Box jVJ;
    private AtomicBoolean jVa;
    private float jVb;
    private float jVc;
    private float jVd;
    private float jVe;
    private float jVf;
    private float jVg;
    private AtomicBoolean jVh;
    private AtomicBoolean jVi;
    private float jVj;
    private float jVk;
    private float jVl;
    private int jVm;
    private float jVn;
    private boolean jVo;
    private float jVp;
    private float jVq;
    private float jVr;
    private float jVs;
    private Object jVt;
    private ArDrawFlyControllerListener jVu;
    private static final String jVv;
    private static final String jVw;
    private float jVx;
    private static final float jVy;
    private boolean jVz;
    private Handler mainHandler;
    private List vertices;

    static {
    }

    public void IIllllllll(float f, float f1) {
        if(this.jUQ != null) {
            this.jUQ.dlw().kav = f;
            this.jUQ.dlw().kau = f1;
        }
    }

    public static List Illlllllllllllll(File file0) throws IOException {
    }

    private void Illllllllllllllll(File file0) throws IOException {
        if(file0 != null && !file0.isDirectory()) {
            if(!file0.exists()) {
                file0.createNewFile();
            }
            BufferedWriter bufferedWriter0 = new BufferedWriter(new FileWriter(file0, false));
            bufferedWriter0.write(this.jVb + "");
            bufferedWriter0.newLine();
            bufferedWriter0.write(this.jVc + "");
            bufferedWriter0.newLine();
            bufferedWriter0.write(this.jVd + "");
            bufferedWriter0.newLine();
            bufferedWriter0.write(this.jVe + "");
            bufferedWriter0.newLine();
            bufferedWriter0.write(this.jVf + "");
            bufferedWriter0.newLine();
            bufferedWriter0.write(this.jVg + "");
            bufferedWriter0.flush();
            bufferedWriter0.close();
        }
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(int v, float f) {
    }

    static void Wwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static void Wwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static Object Wwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static float Wwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static int Wwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static float Wwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static float Wwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static float Wwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static AtomicBoolean Wwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static Object3d Wwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static Object3d Wwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static Object3d Wwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    private static float Wwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
    }

    static List Wwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
        return arDrawFlyController0.vertices;
    }

    static float Wwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
        return arDrawFlyController0.jVx;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
        return Math.abs(f - f1) <= f2;
    }

    private float[] Wwwwwwwwwwwwwwwwwwwww(float[] arr_f) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    public float[] Wwwwwwwwwwwwwwwwwwwwww(float[] arr_f) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static Object3dContainer Wwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
        return arDrawFlyController0.jUV;
    }

    static AtomicBoolean Wwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
        return arDrawFlyController0.jVg;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s) throws IOException {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
        return arDrawFlyController0.jVe;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, float f4, float f5) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
        return arDrawFlyController0.jVc;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, float f4, float f5) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, float f4) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, float f4, float f5) {
    }

    private Object3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, float f4) {
    }

    static Object3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, Object3d object3d0) {
    }

    static AtomicBoolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, float f4, float f5) {
    }

    private Object3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, float f4) {
    }

    static Object3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, float f) {
    }

    static Object3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, Object3d object3d0) {
    }

    static Object3dContainer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static Object3dContainer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, Object3dContainer object3dContainer0) {
        arDrawFlyController0.jUV = object3dContainer0;
        return object3dContainer0;
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Collection collection0) throws IOException {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPointInfo arDrawFlyController$ArPointInfo0, float f, Number3d number3d0, Number3d number3d1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, float f4, float f5) {
        if(this.jUQ != null && this.jUQ.dlw() != null) {
            double f6 = 1.570796 - Math.toRadians(f5);
            double f7 = Math.toRadians(f3);
            this.jUQ.dlw().kaq.Wwwwwwwwwwwwwww(f, f1, f2);
            this.jUQ.dlw().kar.Wwwwwwwwwwwwwww(f + ((float)(Math.cos(f6) * Math.cos(f7))), f1 + ((float)Math.sin(f7)), f2 - ((float)(Math.sin(f6) * Math.cos(f7))));
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, float f, float f1) {

        class dji.midware.ar.ArDrawFlyController.1 extends Min3dView {
            long jVK;
            int jVL;
            final float jVM;
            final float jVN;
            final ArDrawFlyController jVO;
            float pitch;
            float roll;
            float yaw;

            dji.midware.ar.ArDrawFlyController.1(ArDrawFlyController arDrawFlyController0, Context context0, float f, float f1) {
            }

            @Override  // dji.midware.ar.Min3dView
            public void djJ() {
            }

            @Override  // dji.midware.ar.Min3dView
            public void djK() {
            }
        }

    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, float f) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3d number3d0, Number3d number3d1) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, float f1, float f2, float f3) {
        return this.jUU == null || f2 < f1 || v < 0 ? -1 : ((int)(((float)(((int)((f2 - f1) / f3 + 1.0f)) * v)) + (f / f3 + 1.0f)));
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, int v, float f, float f1, float f2, float f3) {
    }

    private ArPointInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolynomialTrajectory dataEyeGetPushTrajectory$PolynomialTrajectory0, float f) {
    }

    private Object3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Color4 color40) {
    }

    private Object3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPointInfo arDrawFlyController$ArPointInfo0, float f, Color4 color40) {
    }

    static Object3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, Object3d object3d0) {
    }

    static Object3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, List list0, String s, int v) {
        return arDrawFlyController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, s, v);
    }

    private Object3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, float f, float f1) {
    }

    private Object3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, String s, int v) {
    }

    private Object3dContainer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, int v, int v1, float f2) {
    }

    static Object3dContainer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, float f, float f1, int v, int v1, float f2) {
    }

    static Object3dContainer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, Object3dContainer object3dContainer0) {
    }

    private Object3dContainer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, float f, Color4 color40) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, float f1, int v1, float f2) {
        if(this.jUU != null && this.jUU.size() >= v1 && (this.vertices != null && this.vertices.size() >= v1 * 2)) {
            List list0 = new LinkedList();
            Bitmap bitmap0 = Utils.Illllllllllllllllllllllll(this.context, v);
            if(!Shared.djV().contains("arrow") && Shared.djV().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bitmap0, "arrow", false) == null) {
                return null;
            }
            int v2 = -1;
            int v3 = v1;
            while(v3 < this.jUU.size() - 1) {
                ArPointInfo[] arr_arDrawFlyController$ArPointInfo = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ArPointInfo)this.jUU.get(v3)), f1 / 2.0f);
                ArPointInfo arDrawFlyController$ArPointInfo0 = arr_arDrawFlyController$ArPointInfo[1];
                ArPointInfo arDrawFlyController$ArPointInfo1 = arr_arDrawFlyController$ArPointInfo[0];
                float f3 = v2 < 0 ? -1.0f : ArDrawFlyController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Number3d(arDrawFlyController$ArPointInfo0.jVP, arDrawFlyController$ArPointInfo0.jVQ, arDrawFlyController$ArPointInfo0.jVR), ((ArPointInfo)this.jUU.get(v2)).djL());
                if(((f3 > 0.0f && f3 < f2 * f2)) || arDrawFlyController$ArPointInfo0.jVS == 0.0f && arDrawFlyController$ArPointInfo0.jVT == 0.0f) {
                    v3 -= v1 - 1;
                }
                else {
                    Number3d number3d0 = new Number3d();
                    Number3d number3d1 = new Number3d();
                    Number3d number3d2 = new Number3d();
                    Number3d number3d3 = new Number3d();
                    ArDrawFlyController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arDrawFlyController$ArPointInfo0, f, number3d0, number3d1);
                    ArDrawFlyController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arDrawFlyController$ArPointInfo1, f, number3d2, number3d3);
                    if(v2 >= 0) {
                        float f4 = 4.0f * f1 * f1;
                        if(ArDrawFlyController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(number3d0, ((Number3d)this.vertices.get(v2 * 2))) >= f4 && ArDrawFlyController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(number3d1, ((Number3d)this.vertices.get(v2 * 2 + 1))) >= f4) {
                            goto label_28;
                        }
                        v3 -= v1 - 1;
                    }
                    else {
                    label_28:
                        number3d0.z = (float)(((double)number3d0.z) + 0.01);
                        number3d1.z = (float)(((double)number3d1.z) + 0.01);
                        number3d2.z = (float)(((double)number3d2.z) + 0.01);
                        number3d3.z = (float)(((double)number3d3.z) + 0.01);
                        list0.add(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("arrow", number3d0, number3d1, number3d2, number3d3));
                        v2 = v3;
                    }
                }
                v3 += v1;
            }
            bitmap0.recycle();
            return list0;
        }
        return null;
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, int v, float f, float f1, int v1, float f2) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, List list0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, List list0, float f) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, List list0, int v, int v1) {
    }

    static GL10 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, GL10 gL100) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, int v, float f) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyController arDrawFlyController0, Object3d object3d0, int v, int v1, int v2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object3d object3d0, int v, int v1, int v2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Collection collection0) throws IOException {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPointInfo arDrawFlyController$ArPointInfo0, float f, Number3d number3d0, Number3d number3d1) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3d number3d0, Number3d number3d1, Number3d number3d2, Number3d number3d3) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolynomialTrajectory dataEyeGetPushTrajectory$PolynomialTrajectory0) {
    }

    private ArPointInfo[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPointInfo arDrawFlyController$ArPointInfo0, float f) {
        float f1 = (float)(((double)f) / Math.sqrt(arDrawFlyController$ArPointInfo0.jVS * arDrawFlyController$ArPointInfo0.jVS + arDrawFlyController$ArPointInfo0.jVT * arDrawFlyController$ArPointInfo0.jVT));
        ArPointInfo arDrawFlyController$ArPointInfo1 = new ArPointInfo();
        arDrawFlyController$ArPointInfo1.jVP = arDrawFlyController$ArPointInfo0.jVS * f1 + arDrawFlyController$ArPointInfo0.jVP;
        arDrawFlyController$ArPointInfo1.jVQ = arDrawFlyController$ArPointInfo0.jVT * f1 + arDrawFlyController$ArPointInfo0.jVQ;
        arDrawFlyController$ArPointInfo1.jVR = arDrawFlyController$ArPointInfo0.jVR;
        arDrawFlyController$ArPointInfo1.jVS = arDrawFlyController$ArPointInfo0.jVS;
        arDrawFlyController$ArPointInfo1.jVT = arDrawFlyController$ArPointInfo0.jVT;
        arDrawFlyController$ArPointInfo1.jVU = arDrawFlyController$ArPointInfo0.jVU;
        ArPointInfo arDrawFlyController$ArPointInfo2 = new ArPointInfo();
        arDrawFlyController$ArPointInfo2.jVP = arDrawFlyController$ArPointInfo0.jVS * -f1 + arDrawFlyController$ArPointInfo0.jVP;
        arDrawFlyController$ArPointInfo2.jVQ = -f1 * arDrawFlyController$ArPointInfo0.jVT + arDrawFlyController$ArPointInfo0.jVQ;
        arDrawFlyController$ArPointInfo2.jVR = arDrawFlyController$ArPointInfo0.jVR;
        arDrawFlyController$ArPointInfo2.jVS = arDrawFlyController$ArPointInfo0.jVS;
        arDrawFlyController$ArPointInfo2.jVT = arDrawFlyController$ArPointInfo0.jVT;
        arDrawFlyController$ArPointInfo2.jVU = arDrawFlyController$ArPointInfo0.jVU;
        return new ArPointInfo[]{arDrawFlyController$ArPointInfo1, arDrawFlyController$ArPointInfo2};
    }

    public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, int v, float[] arr_f1, int v1, int v2) {
    }

    public Object3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Number3d number3d0, Number3d number3d1, Number3d number3d2, Number3d number3d3) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolynomialTrajectory dataEyeGetPushTrajectory$PolynomialTrajectory0, float f, float f1, float f2) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, float f, float f1, float f2) {
        this.jUT = new LinkedList();
        for(Object object0: collection0) {
            this.jUT.addAll(Arrays.asList(((TrajectoryInfo)object0).jTa));
        }
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jUT, f, f1, f2);
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, float f, float f1, float f2) {
        List list1 = new LinkedList();
        for(Object object0: list0) {
            list1.addAll(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((PolynomialTrajectory)object0), f, f1, f2));
        }
        return list1;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArDrawFlyControllerListener arDrawFlyController$ArDrawFlyControllerListener0) {
    }

    public void cp(int v, int v1) {
    }

    public void cy(float f) {
    }

    private Object3d cz(float f) {
        Object3d object3d0 = new Object3dContainer();
        Object3d object3d1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("uav_pos_background_texture", f, f);
        Object3d object3d2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("uav_pos_arrow_texture", f, f);
        Number3d number3d0 = object3d2.dkL();
        number3d0.z = (float)(((double)number3d0.z) + 0.01);
        ((Object3dContainer)object3d0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object3d1);
        ((Object3dContainer)object3d0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object3d2);
        return object3d0;
    }

    public void destroy() {
    }

    private float djA() {
    }

    private void djB() {
    }

    private void djC() {
    }

    public float djD() {
    }

    public boolean djE() {
        return this.jUY.isVisible();
    }

    private void djF() {
    }

    private void djG() {
    }

    private void djH() {
    }

    private void djI() {
    }

    private void djz() {
    }

    private void fO(List list0) {
    }

    private Object3d fP(List list0) {
        int v = list0.size() / 2;
        Boolean boolean0 = Boolean.valueOf(false);
        Object3d object3d0 = new Object3d(v * 2, (v - 1) * 2, boolean0, boolean0, Boolean.valueOf(true));
        for(int v1 = 0; v1 < v; ++v1) {
            object3d0.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Number3d)list0.get(v1 * 2)), null, null, new Color4(10, 0xEE, 0x8B, 204));
            int v2 = v1 * 2 + 1;
            object3d0.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Number3d)list0.get(v2)), null, null, new Color4(10, 0xEE, 0x8B, 204));
            if(v1 > 0) {
                int v3 = (v1 - 1) * 2;
                Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object3d0, v3, v3 + 1, v2, v1 * 2);
            }
        }
        object3d0.qw(true);
        return object3d0;
    }

    public static ArDrawFlyController getInstance() {
    }

    public void onEvent3BackgroundThread(TrajectoryEvent dJITrajectoryHelper$TrajectoryEvent0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEyeGetPushUAVState dataEyeGetPushUAVState0) {
        this.jVb = dataEyeGetPushUAVState0.getPosX();
        this.jVc = dataEyeGetPushUAVState0.getPosY();
        this.jVd = dataEyeGetPushUAVState0.getPosZ();
        this.jVe = dataEyeGetPushUAVState0.getGimbalPitch();
        this.jVf = dataEyeGetPushUAVState0.getGimbalRoll();
        this.jVg = dataEyeGetPushUAVState0.getGimbalYaw();
        this.jVh.set(true);
        this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(dataEyeGetPushUAVState0.getCurrentTrajectoryIndex(), dataEyeGetPushUAVState0.getCurrentStepInTrajectory());
    }

    public void qs(boolean z) {
        this.jUY.eg(Boolean.valueOf(z));
        this.mainHandler.post(new Runnable() {
            final ArDrawFlyController jVO;

            @Override
            public void run() {
            }
        });
    }

    private void xr(String s) {
    }
}

