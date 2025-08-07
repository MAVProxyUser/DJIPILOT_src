package dji.midware.media.colors;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public class OscilloscopeLinesDrawer implements OscilloscopeDrawer {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ColorChannel extends Enum {
        public static final enum ColorChannel A;
        public static final enum ColorChannel B;
        public static final enum ColorChannel Exp;
        public static final enum ColorChannel G;
        public static final enum ColorChannel R;
        private static final ColorChannel[] kTf;
        private int value;

        static {
            ColorChannel.Exp = new ColorChannel("Exp", 0, -1);
            ColorChannel.R = new ColorChannel("R", 1, 0);
            ColorChannel.G = new ColorChannel("G", 2, 1);
            ColorChannel.B = new ColorChannel("B", 3, 2);
            ColorChannel.A = new ColorChannel("A", 4, 3);
            ColorChannel.kTf = new ColorChannel[]{ColorChannel.Exp, ColorChannel.R, ColorChannel.G, ColorChannel.B, ColorChannel.A};
        }

        private ColorChannel(String s, int v, int v1) {
        }

        public int value() {
            return this.value;
        }

        public static ColorChannel valueOf(String s) {
        }

        public static ColorChannel[] values() {
        }
    }

    class DrawRowTask implements Runnable {
        private int ixr;
        private int kTg;
        final OscilloscopeLinesDrawer kTh;

        public DrawRowTask(OscilloscopeLinesDrawer oscilloscopeLinesDrawer0, int v) {
        }

        @Override
        public void run() {
        }
    }

    private static final String TAG;
    private float bottom;
    private Canvas canvas;
    private byte[] data;
    private int iIy;
    private float kSZ;
    private float kTa;
    private CountDownLatch kTb;
    private ColorChannel kTc;
    private int kTd;
    private int kTe;
    private float left;
    private Paint paint;
    private float right;
    private ExecutorService threadPool;
    private float top;
    private int videoHeight;
    private int videoWidth;

    public OscilloscopeLinesDrawer(ColorChannel oscilloscopeLinesDrawer$ColorChannel0, int v) {
    }

    public OscilloscopeLinesDrawer(ColorChannel oscilloscopeLinesDrawer$ColorChannel0, int v, int v1, int v2) {
        this.iIy = 0;
        this.kTd = 1;
        this.kTe = 1;
        this.kTc = oscilloscopeLinesDrawer$ColorChannel0;
        this.paint = new Paint();
        this.kTd = v1;
        this.kTe = v2;
        this.paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
        this.paint.setStrokeWidth(1.0f);
        this.paint.setColor(v);
        this.paint.setAntiAlias(false);
    }

    static CountDownLatch Wwwwwwwwwwwwwwwwwwwwwww(OscilloscopeLinesDrawer oscilloscopeLinesDrawer0) {
    }

    static Canvas Wwwwwwwwwwwwwwwwwwwwwwww(OscilloscopeLinesDrawer oscilloscopeLinesDrawer0) {
    }

    static Paint Wwwwwwwwwwwwwwwwwwwwwwwww(OscilloscopeLinesDrawer oscilloscopeLinesDrawer0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwww(OscilloscopeLinesDrawer oscilloscopeLinesDrawer0) {
        return oscilloscopeLinesDrawer0.kTa;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwww(OscilloscopeLinesDrawer oscilloscopeLinesDrawer0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwww(OscilloscopeLinesDrawer oscilloscopeLinesDrawer0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(OscilloscopeLinesDrawer oscilloscopeLinesDrawer0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OscilloscopeLinesDrawer oscilloscopeLinesDrawer0) {
    }

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OscilloscopeLinesDrawer oscilloscopeLinesDrawer0) {
    }

    static ColorChannel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OscilloscopeLinesDrawer oscilloscopeLinesDrawer0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OscilloscopeLinesDrawer oscilloscopeLinesDrawer0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OscilloscopeLinesDrawer oscilloscopeLinesDrawer0) {
    }

    @Override  // dji.midware.media.colors.ColorOscilloscopeDisplayView$OscilloscopeDrawer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, float f, byte[] arr_b, int v, int v1, float f1, float f2, float f3, float f4) {
        ExecutorService executorService0 = this.threadPool;
        if(executorService0 == null) {
            return;
        }
        this.iIy = 0;
        this.canvas = canvas0;
        this.data = arr_b;
        this.paint.setStrokeWidth(f);
        this.videoWidth = v;
        this.videoHeight = v1;
        this.left = f1;
        this.top = f2;
        this.right = f3;
        this.bottom = f4;
        this.kSZ = ((float)this.kTe) * (f3 - f1) / ((float)v);
        this.kTa = (f4 - f2) / 256.0f;
        this.kTb = new CountDownLatch(v1 / this.kTd);
        for(int v2 = 0; v2 < v1; v2 += this.kTd) {
            executorService0.execute(new DrawRowTask(this, v2));
        }
        try {
            this.kTb.await(2L, TimeUnit.SECONDS);
        }
        catch(InterruptedException interruptedException0) {
            interruptedException0.printStackTrace();
        }
    }

    private void dBn() {
    }

    @Override  // dji.midware.media.colors.ColorOscilloscopeDisplayView$OscilloscopeDrawer
    public void init() {
    }

    @Override  // dji.midware.media.colors.ColorOscilloscopeDisplayView$OscilloscopeDrawer
    public void unInit() {
        this.dBn();
    }
}

