package dji.midware.media.colors;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.widget.ImageView;
import java.util.List;
import java.util.concurrent.BlockingQueue;

public class ColorOscilloscopeDisplayView extends ImageView {
    static class BitmapPool {
        private int height;
        private BlockingQueue kST;
        private List kSU;
        private int width;

        public void Illlllllllllllllll(int v, int v1, int v2) {
        }

        public boolean Illllllllllllllllllllll(Bitmap bitmap0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapWrapper colorOscilloscopeDisplayView$BitmapWrapper0) {
            if(colorOscilloscopeDisplayView$BitmapWrapper0 != null && colorOscilloscopeDisplayView$BitmapWrapper0.getBitmap() != null && !colorOscilloscopeDisplayView$BitmapWrapper0.getBitmap().isRecycled()) {
                colorOscilloscopeDisplayView$BitmapWrapper0.getBitmap().recycle();
            }
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapWrapper colorOscilloscopeDisplayView$BitmapWrapper0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapWrapper colorOscilloscopeDisplayView$BitmapWrapper0) {
        }

        public BitmapWrapper ak(long v) {
        }

        public int getHeight() {
        }

        public int getWidth() {
        }

        public void release() {
        }
    }

    static class BitmapWrapper {
        private Bitmap bitmap;
        private Canvas canvas;

        public BitmapWrapper(Bitmap bitmap0) {
        }

        public Bitmap getBitmap() {
            return this.bitmap;
        }

        public Canvas getCanvas() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class OscilloscopeDisplayEvent extends Enum {
        public static final enum OscilloscopeDisplayEvent Close;
        public static final enum OscilloscopeDisplayEvent Open;
        public static final enum OscilloscopeDisplayEvent SwitchToColor;
        public static final enum OscilloscopeDisplayEvent SwitchToExp;
        private static final OscilloscopeDisplayEvent[] kSV;

        static {
        }

        private OscilloscopeDisplayEvent(String s, int v) {
            super(s, v);
        }

        public static OscilloscopeDisplayEvent valueOf(String s) {
            return (OscilloscopeDisplayEvent)Enum.valueOf(OscilloscopeDisplayEvent.class, s);
        }

        public static OscilloscopeDisplayEvent[] values() {
            return (OscilloscopeDisplayEvent[])OscilloscopeDisplayEvent.kSV.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class OscilloscopeDisplayMode extends Enum {
        public static final enum OscilloscopeDisplayMode Mix;
        public static final enum OscilloscopeDisplayMode Separate;
        private static final OscilloscopeDisplayMode[] kSW;

        static {
            OscilloscopeDisplayMode.Mix = new OscilloscopeDisplayMode("Mix", 0);
            OscilloscopeDisplayMode.Separate = new OscilloscopeDisplayMode("Separate", 1);
            OscilloscopeDisplayMode.kSW = new OscilloscopeDisplayMode[]{OscilloscopeDisplayMode.Mix, OscilloscopeDisplayMode.Separate};
        }

        private OscilloscopeDisplayMode(String s, int v) {
            super(s, v);
        }

        public static OscilloscopeDisplayMode valueOf(String s) {
            return (OscilloscopeDisplayMode)Enum.valueOf(OscilloscopeDisplayMode.class, s);
        }

        public static OscilloscopeDisplayMode[] values() {
        }
    }

    public interface OscilloscopeDrawer {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas arg1, float arg2, byte[] arg3, int arg4, int arg5, float arg6, float arg7, float arg8, float arg9);

        void init();

        void unInit();
    }

    private static final boolean DEBUG;
    private static final String TAG;
    private byte[] data;
    private boolean isRunning;
    private static final int kSA;
    private static final int kSB;
    private boolean kSC;
    private BitmapPool kSD;
    private long kSE;
    private BitmapWrapper kSF;
    private List kSG;
    private HandlerThread kSH;
    private Handler kSI;
    private OscilloscopeDisplayMode kSJ;
    private int kSK;
    private int kSL;
    private float kSM;
    private OscilloscopeDrawer kSN;
    private OscilloscopeDrawer[] kSO;
    private static final int kSr;
    private static final int kSs;
    private static final int kSt;
    private static final int kSu;
    private static final int kSv;
    private static final int kSw;
    private static final float kSx;
    private static final float kSy;
    private static final int kSz;
    private int videoHeight;
    private int videoWidth;

    public ColorOscilloscopeDisplayView(Context context0) {
    }

    public ColorOscilloscopeDisplayView(Context context0, AttributeSet attributeSet0) {
    }

    public ColorOscilloscopeDisplayView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private static void D(String s, String s1) {
    }

    public void E(String s, String s1) {
    }

    static void F(String s, String s1) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkk(boolean z, boolean z1) {
        if(this.kSI.hasMessages(2)) {
            this.kSI.removeMessages(2);
        }
        this.kSI.sendMessage(this.kSI.obtainMessage(2, ((int)z), ((int)z1)));
    }

    static BitmapWrapper Wwwwwwwwwwwwwwwwwwwwwwwwwww(ColorOscilloscopeDisplayView colorOscilloscopeDisplayView0) {
        return colorOscilloscopeDisplayView0.kSF;
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorOscilloscopeDisplayView colorOscilloscopeDisplayView0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorOscilloscopeDisplayView colorOscilloscopeDisplayView0) {
        return colorOscilloscopeDisplayView0.kSM;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorOscilloscopeDisplayView colorOscilloscopeDisplayView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorOscilloscopeDisplayView colorOscilloscopeDisplayView0) {
    }

    static BitmapPool Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorOscilloscopeDisplayView colorOscilloscopeDisplayView0) {
    }

    static BitmapWrapper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorOscilloscopeDisplayView colorOscilloscopeDisplayView0, BitmapWrapper colorOscilloscopeDisplayView$BitmapWrapper0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorOscilloscopeDisplayView colorOscilloscopeDisplayView0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OscilloscopeDrawer colorOscilloscopeDisplayView$OscilloscopeDrawer0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorOscilloscopeDisplayView colorOscilloscopeDisplayView0, long v) {
        colorOscilloscopeDisplayView0.kSE = v;
        return v;
    }

    static BitmapPool Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorOscilloscopeDisplayView colorOscilloscopeDisplayView0, BitmapPool colorOscilloscopeDisplayView$BitmapPool0) {
    }

    private BitmapWrapper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, float f) throws InterruptedException {
    }

    static BitmapWrapper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorOscilloscopeDisplayView colorOscilloscopeDisplayView0, int v, int v1, int v2, int v3, float f) throws InterruptedException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapWrapper colorOscilloscopeDisplayView$BitmapWrapper0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorOscilloscopeDisplayView colorOscilloscopeDisplayView0, BitmapWrapper colorOscilloscopeDisplayView$BitmapWrapper0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorOscilloscopeDisplayView colorOscilloscopeDisplayView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorOscilloscopeDisplayView colorOscilloscopeDisplayView0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OscilloscopeDrawer colorOscilloscopeDisplayView$OscilloscopeDrawer0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OscilloscopeDrawer[] arr_colorOscilloscopeDisplayView$OscilloscopeDrawer) {
    }

    private void dBd() {

        class dji.midware.media.colors.ColorOscilloscopeDisplayView.1 extends Handler {
            final ColorOscilloscopeDisplayView kSP;

            dji.midware.media.colors.ColorOscilloscopeDisplayView.1(ColorOscilloscopeDisplayView colorOscilloscopeDisplayView0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {

                class dji.midware.media.colors.ColorOscilloscopeDisplayView.1.1 implements Runnable {
                    final BitmapWrapper kSQ;
                    final dji.midware.media.colors.ColorOscilloscopeDisplayView.1 kSR;

                    dji.midware.media.colors.ColorOscilloscopeDisplayView.1.1(dji.midware.media.colors.ColorOscilloscopeDisplayView.1 colorOscilloscopeDisplayView$10, BitmapWrapper colorOscilloscopeDisplayView$BitmapWrapper0) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    public void dBe() {
    }

    public void dBf() {
    }

    private void dBg() {
    }

    public void dBh() {
    }

    public void dBi() {
    }

    public void dBj() {
    }

    public boolean dBk() {
    }

    public OscilloscopeDisplayMode getDisplayMode() {
    }

    public List getDrawerList() {
        return this.kSG;
    }

    public int getHorizontalLineColor() {
    }

    public int getHorizontalLineNum() {
    }

    public float getHorizontalLineWidth() {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    public void setData(byte[] arr_b, int v, int v1) {
    }

    public void setDisplayMode(OscilloscopeDisplayMode colorOscilloscopeDisplayView$OscilloscopeDisplayMode0) {
        this.kSJ = colorOscilloscopeDisplayView$OscilloscopeDisplayMode0;
    }

    public void setHorizontalLineColor(int v) {
    }

    public void setHorizontalLineNum(int v) {
    }

    public void setHorizontalLineWidth(float f) {
    }

    public void setIsExpOsci(boolean z) {
    }

    @Override  // android.widget.ImageView
    public void setVisibility(int v) {
    }

    class dji.midware.media.colors.ColorOscilloscopeDisplayView.2 {
        static final int[] kSS;

        static {
        }
    }

}

