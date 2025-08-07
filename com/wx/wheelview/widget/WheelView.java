package com.wx.wheelview.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.wx.wheelview.adapter.BaseWheelAdapter;
import com.wx.wheelview.common.WheelViewException;
import com.wx.wheelview.util.WheelUtils;
import java.util.HashMap;
import java.util.List;

public class WheelView extends ListView implements IWheelView {
    public interface OnWheelItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwww(int arg1, Object arg2);
    }

    public interface OnWheelItemSelectedListener {
        void Wwwwwwwwwwwwwwwwwwwwwww(int arg1, Object arg2);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Skin extends Enum {
        public static final enum Skin Common;
        public static final enum Skin Holo;
        public static final enum Skin None;
        private static final Skin[] iMs;

        static {
            Skin.Common = new Skin("Common", 0);
            Skin.Holo = new Skin("Holo", 1);
            Skin.None = new Skin("None", 2);
            Skin.iMs = new Skin[]{Skin.Common, Skin.Holo, Skin.None};
        }

        private Skin(String s, int v) {
        }

        public static Skin valueOf(String s) {
        }

        public static Skin[] values() {
            return (Skin[])Skin.iMs.clone();
        }
    }

    public static class WheelViewStyle {
        public int backgroundColor;
        public int iMt;
        public int iMu;
        public int iMv;
        public int iMw;
        public float iMx;
        public float iMy;
        public int textColor;
        public int textSize;

        public WheelViewStyle() {
        }

        public WheelViewStyle(WheelViewStyle wheelView$WheelViewStyle0) {
            this.backgroundColor = -1;
            this.iMt = -1;
            this.iMu = -1;
            this.textColor = -1;
            this.iMv = -1;
            this.textSize = -1;
            this.iMw = -1;
            this.iMx = -1.0f;
            this.iMy = -1.0f;
            this.backgroundColor = wheelView$WheelViewStyle0.backgroundColor;
            this.iMt = wheelView$WheelViewStyle0.iMt;
            this.iMu = wheelView$WheelViewStyle0.iMu;
            this.textColor = wheelView$WheelViewStyle0.textColor;
            this.iMv = wheelView$WheelViewStyle0.iMv;
            this.textSize = wheelView$WheelViewStyle0.textSize;
            this.iMw = wheelView$WheelViewStyle0.iMw;
            this.iMx = wheelView$WheelViewStyle0.iMx;
            this.iMy = wheelView$WheelViewStyle0.iMy;
        }
    }

    private View.OnTouchListener Xe;
    private List axe;
    private Paint eBB;
    private boolean eVd;
    private boolean gUW;
    private int iLU;
    private WheelViewStyle iLX;
    private int iLs;
    private int iLt;
    private String iMe;
    private int iMf;
    private int iMg;
    private int iMh;
    private int iMi;
    private Skin iMj;
    private WheelView iMk;
    private HashMap iMl;
    private BaseWheelAdapter iMm;
    private OnWheelItemSelectedListener iMn;
    private OnWheelItemClickListener iMo;
    private AbsListView.OnScrollListener iMp;
    private Handler mHandler;
    private AdapterView.OnItemClickListener rw;

    public WheelView(Context context0) {
    }

    public WheelView(Context context0, AttributeSet attributeSet0) {
    }

    public WheelView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public WheelView(Context context0, WheelViewStyle wheelView$WheelViewStyle0) {
        super(context0);
        this.iLU = 0;
        this.iLs = 3;
        this.eVd = false;
        this.axe = null;
        this.iLt = -1;
        this.iMi = 0;
        this.gUW = false;
        this.iMj = Skin.None;
        this.mHandler = new Handler() {
            final WheelView iMq;

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        };
        this.rw = new AdapterView.OnItemClickListener() {
            final WheelView iMq;

            {
                WheelView.this = wheelView0;
                super();
            }

            @Override  // android.widget.AdapterView$OnItemClickListener
            public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
            }
        };
        this.Xe = new View.OnTouchListener() {
            final WheelView iMq;

            @Override  // android.view.View$OnTouchListener
            public boolean onTouch(View view0, MotionEvent motionEvent0) {
                view0.getParent().requestDisallowInterceptTouchEvent(true);
                return false;
            }
        };
        this.iMp = new AbsListView.OnScrollListener() {
            final WheelView iMq;

            @Override  // android.widget.AbsListView$OnScrollListener
            public void onScroll(AbsListView absListView0, int v, int v1, int v2) {
            }

            @Override  // android.widget.AbsListView$OnScrollListener
            public void onScrollStateChanged(AbsListView absListView0, int v) {
            }
        };
        this.setStyle(wheelView$WheelViewStyle0);
        this.init();
    }

    private int Ez(int v) {
        if(WheelUtils.isEmpty(this.axe)) {
            return 0;
        }
        return this.eVd ? v + 0x3FFFFFFF / this.axe.size() * this.axe.size() - this.iLs / 2 : v;
    }

    private void Illllllllllllllllllllllllll(int v, int v1, int v2) {
    }

    @Override  // com.wx.wheelview.widget.IWheelView
    public void Wwwwwwwwwwwww(HashMap hashMap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(WheelView wheelView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(WheelView wheelView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelView wheelView0) {
    }

    static OnWheelItemClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelView wheelView0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelView wheelView0) {
        return wheelView0.axe;
    }

    static HashMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelView wheelView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelView wheelView0, int v) {
    }

    static WheelView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelView wheelView0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1, int v2) {
    }

    static OnWheelItemSelectedListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelView wheelView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelView wheelView0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelView wheelView0, float f) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelView wheelView0, int v) {
        wheelView0.iLU = v;
        return v;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, View view0, TextView textView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, TextView textView0, int v, float f, float f1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelView wheelView0, int v, int v1, int v2) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelView wheelView0, boolean z) {
    }

    @Override  // com.wx.wheelview.widget.IWheelView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelView wheelView0) {
    }

    private void cLw() {

        class com.wx.wheelview.widget.WheelView.5 implements ViewTreeObserver.OnGlobalLayoutListener {
            final WheelView iMq;

            com.wx.wheelview.widget.WheelView.5(WheelView wheelView0) {
            }

            @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
            public void onGlobalLayout() {
            }
        }

    }

    private void cLx() {
    }

    private int cf(float f) {
    }

    @Override  // android.widget.ListView
    protected void dispatchDraw(Canvas canvas0) {
    }

    public void eD(List list0) {

        class com.wx.wheelview.widget.WheelView.6 implements Runnable {
            final WheelView iMq;
            final List val$list;

            com.wx.wheelview.widget.WheelView.6(WheelView wheelView0, List list0) {
            }

            @Override
            public void run() {
                this.iMq.setWheelData(this.val$list);
                WheelView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iMq, 0);
                WheelView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iMq, true);
            }
        }

    }

    public int getCurrentPosition() {
    }

    public int getSelection() {
        return this.iMi;
    }

    public Object getSelectionItem() {
        int v = this.getCurrentPosition() >= 0 ? this.getCurrentPosition() : 0;
        return this.axe == null || this.axe.size() <= v ? null : this.axe.get(v);
    }

    public Skin getSkin() {
    }

    public WheelViewStyle getStyle() {
    }

    public int getWheelCount() {
    }

    private void init() {
        if(this.iLX == null) {
            this.iLX = new WheelViewStyle();
        }
        this.eBB = new Paint(1);
        this.setTag("com.wx.com.wx.wheelview");
        this.setVerticalScrollBarEnabled(false);
        this.setScrollingCacheEnabled(false);
        this.setCacheColorHint(0);
        this.setFadingEdgeLength(0);
        this.setOverScrollMode(2);
        this.setDividerHeight(0);
        this.setOnItemClickListener(this.rw);
        this.setOnScrollListener(this.iMp);
        this.setOnTouchListener(this.Xe);
        if(Build.VERSION.SDK_INT >= 21) {
            this.setNestedScrollingEnabled(true);
        }
        this.cLw();
    }

    private void pg(boolean z) {
    }

    @Override  // android.widget.ListView
    @Deprecated
    public void setAdapter(Adapter adapter0) {
        this.setAdapter(((ListAdapter)adapter0));
    }

    @Override  // android.widget.ListView
    public void setAdapter(ListAdapter listAdapter0) {
    }

    @Override  // com.wx.wheelview.widget.IWheelView
    public void setLoop(boolean z) {
    }

    public void setOnWheelItemClickListener(OnWheelItemClickListener wheelView$OnWheelItemClickListener0) {
    }

    public void setOnWheelItemSelectedListener(OnWheelItemSelectedListener wheelView$OnWheelItemSelectedListener0) {
    }

    @Override  // android.widget.ListView
    public void setSelection(int v) {

        class com.wx.wheelview.widget.WheelView.7 implements Runnable {
            final WheelView iMq;
            final int iMr;

            com.wx.wheelview.widget.WheelView.7(WheelView wheelView0, int v) {
            }

            @Override
            public void run() {
                int v = this.iMq.Ez(this.iMr);
                WheelView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iMq, v);
                WheelView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iMq, false);
                this.iMq.setVisibility(0);
            }
        }

    }

    public void setSkin(Skin wheelView$Skin0) {
    }

    public void setStyle(WheelViewStyle wheelView$WheelViewStyle0) {
    }

    @Override  // com.wx.wheelview.widget.IWheelView
    public void setWheelAdapter(BaseWheelAdapter baseWheelAdapter0) {
    }

    @Override  // com.wx.wheelview.widget.IWheelView
    public void setWheelClickable(boolean z) {
    }

    @Override  // com.wx.wheelview.widget.IWheelView
    public void setWheelData(List list0) {
        if(!WheelUtils.isEmpty(list0)) {
            this.axe = list0;
            BaseWheelAdapter baseWheelAdapter0 = this.iMm;
            if(baseWheelAdapter0 != null) {
                baseWheelAdapter0.eC(list0);
            }
            return;
        }
        throw new WheelViewException("wheel datas are error.");
    }

    @Override  // com.wx.wheelview.widget.IWheelView
    public void setWheelSize(int v) {
    }
}

