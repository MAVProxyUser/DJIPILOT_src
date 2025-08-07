package dji.ui.base;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Choreographer.FrameCallback;
import android.view.Choreographer;
import android.widget.TextView.BufferType;
import android.widget.TextView;
import java.lang.ref.WeakReference;

public class MarqueeTextView extends TextView {
    static final class Marquee {
        private final WeakReference YL;
        private final Choreographer afx;
        private static final int mtG;
        private static final byte mtH;
        private static final byte mtI;
        private static final byte mtJ;
        private byte mtK;
        private final float mtL;
        private float mtM;
        private int mtN;
        private float mtO;
        private float mtP;
        private float mtQ;
        private long mtR;
        private static int mtS;
        private Choreographer.FrameCallback mtT;
        private Choreographer.FrameCallback mtU;
        private Choreographer.FrameCallback mtV;

        static {
        }

        private Marquee(TextView textView0) {
        }

        Marquee(TextView textView0, dji.ui.base.MarqueeTextView.1 marqueeTextView$10) {
        }

        public void Ud(int v) {
            Marquee.mtS = v;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marquee marqueeTextView$Marquee0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marquee marqueeTextView$Marquee0) {
        }

        static byte Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marquee marqueeTextView$Marquee0) {
        }

        static byte Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marquee marqueeTextView$Marquee0, byte b) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marquee marqueeTextView$Marquee0, long v) {
        }

        private void dYk() {
            this.mtQ = 0.0f;
            TextView textView0 = (TextView)this.YL.get();
            if(textView0 != null) {
                textView0.postInvalidate();
            }
        }

        float dYl() {
        }

        float dYm() {
        }

        boolean dYn() {
        }

        boolean eE() {
        }

        boolean isRunning() {
        }

        void start(int v) {
            if(v == 0) {
                this.stop();
                return;
            }
            this.mtN = v;
            TextView textView0 = (TextView)this.YL.get();
            if(textView0 != null && textView0.getLayout() != null) {
                this.mtK = 1;
                this.mtQ = 0.0f;
                int v1 = textView0.getWidth() - textView0.getCompoundPaddingLeft() - textView0.getCompoundPaddingRight();
                float f = textView0.getLayout().getLineWidth(0);
                this.mtO = f - ((float)v1) + ((float)v1) / 3.0f;
                this.mtM = this.mtO + ((float)v1);
                this.mtP = f + ((float)v1) / 3.0f;
                textView0.postInvalidate();
                this.afx.postFrameCallback(this.mtU);
            }
        }

        void stop() {
            this.mtK = 0;
            this.afx.removeFrameCallback(this.mtU);
            this.afx.removeFrameCallback(this.mtV);
            this.afx.removeFrameCallback(this.mtT);
            this.dYk();
        }

        void tick() {
        }

        class dji.ui.base.MarqueeTextView.Marquee.1 implements Choreographer.FrameCallback {
            final Marquee mtW;

            dji.ui.base.MarqueeTextView.Marquee.1(Marquee marqueeTextView$Marquee0) {
            }

            @Override  // android.view.Choreographer$FrameCallback
            public void doFrame(long v) {
                this.mtW.tick();
            }
        }


        class dji.ui.base.MarqueeTextView.Marquee.2 implements Choreographer.FrameCallback {
            final Marquee mtW;

            dji.ui.base.MarqueeTextView.Marquee.2(Marquee marqueeTextView$Marquee0) {
            }

            @Override  // android.view.Choreographer$FrameCallback
            public void doFrame(long v) {
            }
        }


        class dji.ui.base.MarqueeTextView.Marquee.3 implements Choreographer.FrameCallback {
            final Marquee mtW;

            dji.ui.base.MarqueeTextView.Marquee.3(Marquee marqueeTextView$Marquee0) {
            }

            @Override  // android.view.Choreographer$FrameCallback
            public void doFrame(long v) {
            }
        }

    }

    private static final String TAG;
    private int aVs;
    private Marquee mtD;
    private boolean mtE;
    private boolean mtF;

    static {
        MarqueeTextView.TAG = "MarqueeTextView";
    }

    public MarqueeTextView(Context context0, AttributeSet attributeSet0) {
    }

    private boolean dYg() {
    }

    private void dYh() {
    }

    private void dYi() {
    }

    private void dYj() {
    }

    @Override  // android.widget.TextView
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.widget.TextView
    protected void onFocusChanged(boolean z, int v, Rect rect0) {
    }

    @Override  // android.widget.TextView
    public void onWindowFocusChanged(boolean z) {
    }

    public void setDelay(int v) {
    }

    @Override  // android.widget.TextView
    public void setGravity(int v) {
    }

    public void setNeedRestart(boolean z) {
    }

    @Override  // android.widget.TextView
    public void setText(CharSequence charSequence0, TextView.BufferType textView$BufferType0) {
    }

    @Override  // android.widget.TextView
    public void setTextColor(int v) {
        this.aVs = v;
        super.setTextColor(v);
    }

    private void wi(boolean z) {
        if(this.mtD != null) {
            if(z) {
                this.dYi();
                return;
            }
            this.dYj();
        }
    }

    class dji.ui.base.MarqueeTextView.1 {
    }

}

