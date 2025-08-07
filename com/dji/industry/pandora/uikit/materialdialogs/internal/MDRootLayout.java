package com.dji.industry.pandora.uikit.materialdialogs.internal;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver.OnPreDrawListener;
import android.view.ViewTreeObserver.OnScrollChangedListener;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.ScrollView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import androidx.recyclerview.widget.RecyclerView;
import com.dji.industry.pandora.R.attr;
import com.dji.industry.pandora.R.dimen;
import com.dji.industry.pandora.R.styleable;
import com.dji.industry.pandora.uikit.materialdialogs.GravityEnum;
import com.dji.industry.pandora.uikit.materialdialogs.StackingBehavior;
import com.dji.industry.pandora.uikit.materialdialogs.util.DialogUtils;

public class MDRootLayout extends ViewGroup {
    private static final int clD;
    private static final int clE;
    private static final int clF;
    private final MDButton[] clG;
    private View clH;
    private View clI;
    private View clJ;
    private View clK;
    private View clL;
    private View clM;
    private CheckBox clN;
    private boolean clO;
    private StackingBehavior clP;
    private boolean clQ;
    private boolean clR;
    private boolean clS;
    private int clT;
    private int clU;
    private int clV;
    private int clW;
    private int clX;
    private int clY;
    private GravityEnum clZ;
    private Paint cma;
    private ViewTreeObserver.OnScrollChangedListener cmb;
    private ViewTreeObserver.OnScrollChangedListener cmc;
    private int dividerWidth;
    private int maxHeight;

    public MDRootLayout(Context context0) {
    }

    public MDRootLayout(Context context0, AttributeSet attributeSet0) {
    }

    public MDRootLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MDRootLayout(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.clG = new MDButton[3];
        this.clO = false;
        this.clP = StackingBehavior.ADAPTIVE;
        this.clQ = true;
        this.clZ = GravityEnum.START;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0, v);
    }

    private static boolean OO00(View view0) {
    }

    public void SA() {
    }

    private void SB() {
    }

    private static View Wwwwwwwwww(ViewGroup viewGroup0) {
        if(viewGroup0 != null && viewGroup0.getChildCount() != 0) {
            for(int v = viewGroup0.getChildCount() - 1; v >= 0; --v) {
                View view0 = viewGroup0.getChildAt(v);
                if(view0.getVisibility() == 0 && view0.getTop() == 0) {
                    return view0;
                }
            }
        }
        return null;
    }

    private static View Wwwwwwwwwww(ViewGroup viewGroup0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
        Resources resources0 = context0.getResources();
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.MDRootLayout, v, 0);
        this.clR = typedArray0.getBoolean(styleable.MDRootLayout_md_reduce_padding_no_title_no_buttons, true);
        typedArray0.recycle();
        this.clT = resources0.getDimensionPixelSize(dimen.md_notitle_vertical_padding);
        this.clU = resources0.getDimensionPixelSize(dimen.md_button_frame_vertical_padding);
        this.clV = resources0.getDimensionPixelSize(dimen.md_button_height);
        this.clW = resources0.getDimensionPixelSize(dimen.dialog_divide_view_height);
        this.clX = resources0.getDimensionPixelSize(dimen.dialog_btn_margin_top);
        this.clY = resources0.getDimensionPixelSize(dimen.dialog_divide_line_width);
        this.cma = new Paint();
        this.dividerWidth = resources0.getDimensionPixelSize(dimen.md_divider_height);
        this.cma.setColor(DialogUtils.Wwww(context0, attr.md_divider_color));
        this.setWillNotDraw(false);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z, boolean z1) {

        class com.dji.industry.pandora.uikit.materialdialogs.internal.MDRootLayout.1 implements ViewTreeObserver.OnPreDrawListener {
            final View YQ;
            final boolean cme;
            final boolean cmf;
            final MDRootLayout cmg;

            com.dji.industry.pandora.uikit.materialdialogs.internal.MDRootLayout.1(MDRootLayout mDRootLayout0, View view0, boolean z, boolean z1) {
            }

            @Override  // android.view.ViewTreeObserver$OnPreDrawListener
            public boolean onPreDraw() {
                if(this.YQ.getMeasuredHeight() != 0) {
                    if(MDRootLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WebView)this.YQ))) {
                        MDRootLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cmg, ((ViewGroup)this.YQ), this.cme, this.cmf);
                    }
                    else if(this.cme) {
                        MDRootLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cmg, false);
                    }
                    this.YQ.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            }
        }

    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebView webView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, boolean z, boolean z1) {

        class com.dji.industry.pandora.uikit.materialdialogs.internal.MDRootLayout.2 extends OnScrollListener {
            final boolean cme;
            final boolean cmf;
            final MDRootLayout cmg;
            final ViewGroup cmh;

            com.dji.industry.pandora.uikit.materialdialogs.internal.MDRootLayout.2(ViewGroup viewGroup0, boolean z, boolean z1) {
                MDRootLayout.this = mDRootLayout0;
                this.cmh = viewGroup0;
                this.cme = z;
                this.cmf = z1;
            }

            @Override  // androidx.recyclerview.widget.RecyclerView$OnScrollListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1) {
            }
        }


        class com.dji.industry.pandora.uikit.materialdialogs.internal.MDRootLayout.3 implements ViewTreeObserver.OnScrollChangedListener {
            final boolean cme;
            final boolean cmf;
            final MDRootLayout cmg;
            final ViewGroup cmh;

            com.dji.industry.pandora.uikit.materialdialogs.internal.MDRootLayout.3(ViewGroup viewGroup0, boolean z, boolean z1) {
                MDRootLayout.this = mDRootLayout0;
                this.cmh = viewGroup0;
                this.cme = z;
                this.cmf = z1;
                super();
            }

            @Override  // android.view.ViewTreeObserver$OnScrollChangedListener
            public void onScrollChanged() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, boolean z, boolean z1, boolean z2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebView webView0, boolean z, boolean z1, boolean z2) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MDRootLayout mDRootLayout0, ViewGroup viewGroup0, boolean z, boolean z1) {
        mDRootLayout0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup0, z, z1);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MDRootLayout mDRootLayout0, ViewGroup viewGroup0, boolean z, boolean z1, boolean z2) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MDRootLayout mDRootLayout0, WebView webView0, boolean z, boolean z1, boolean z2) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebView webView0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdapterView adapterView0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScrollView scrollView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MDRootLayout mDRootLayout0, boolean z) {
    }

    static MDButton[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MDRootLayout mDRootLayout0) {
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        View view0 = this.clI;
        if(view0 != null && (this.clO)) {
            int v = view0.getTop();
            canvas0.drawRect(0.0f, ((float)(v - this.dividerWidth)), ((float)this.getMeasuredWidth()), ((float)v), this.cma);
        }
    }

    @Override  // android.view.View
    public void onFinishInflate() {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        if(MDRootLayout.OO00(this.clH)) {
            int v4 = this.clH.getMeasuredHeight() + v1;
            this.clH.layout(v, v1, v2, v4);
            v1 = v4;
        }
        else if(!this.clS && (this.clQ)) {
            v1 += this.clT;
        }
        if(MDRootLayout.OO00(this.clI)) {
            this.clI.layout(v, v1, v2, this.clI.getMeasuredHeight() + v1);
        }
        int v5 = v3 - this.clV;
        int v6 = v5 - this.clW;
        this.clK.layout(0, v6 - this.clX, this.getWidth(), v6);
        this.clJ.layout(0, v6, this.getWidth(), v5);
        boolean z1 = MDRootLayout.OO00(this.clG[1]);
        boolean z2 = MDRootLayout.OO00(this.clG[0]);
        boolean z3 = MDRootLayout.OO00(this.clG[2]);
        int v7 = this.getWidth();
        if((z1) && (z2) && (z3)) {
            this.clG[1].layout(0, v5, v7 / 3 - this.clY, v3);
            int v8 = v7 * 2 / 3;
            this.clG[0].layout(v7 / 3 + this.clY, v5, v8 - this.clY, v3);
            this.clG[2].layout(this.clY + v8, v5, v7, v3);
            this.clL.layout(v7 / 3 - this.clY, v5, v7 / 3 + this.clY, v3);
            this.clM.layout(v8 - this.clY, v5, v8 + this.clY, v3);
        }
        else if((z1) && !z2 && (z3)) {
            this.clG[1].layout(0, v5, v7 / 2 - this.clY, v3);
            this.clG[2].layout(this.clY + v7 / 2, v5, v7, v3);
            this.clL.layout(v7 / 2 - this.clY, v5, v7 / 2 + this.clY, v3);
        }
        else if(!z1 && (z2) && (z3)) {
            this.clG[0].layout(0, v5, v7 / 2 - this.clY, v3);
            this.clG[2].layout(this.clY + v7 / 2, v5, v7, v3);
            this.clL.layout(v7 / 2 - this.clY, v5, v7 / 2 + this.clY, v3);
        }
        else if((z1) && (z2) && !z3) {
            this.clG[1].layout(0, v5, v7 / 2 - this.clY, v3);
            this.clG[0].layout(this.clY + v7 / 2, v5, v7, v3);
            this.clL.layout(v7 / 2 - this.clY, v5, v7 / 2 + this.clY, v3);
        }
        else if(!z1 && !z2 && (z3)) {
            this.clG[2].layout(0, v5, v7, v3);
        }
        else if((z1) && !z2 && !z3) {
            this.clG[1].layout(0, v5, v7, v3);
        }
        else if(!z1 && (z2) && !z3) {
            this.clG[0].layout(0, v5, v7, v3);
        }
        else {
            this.clK.layout(0, 0, 0, 0);
            this.clJ.layout(0, 0, 0, 0);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clI, true, true);
    }

    @Override  // android.view.View
    public void onMeasure(int v, int v1) {
    }

    public void setButtonGravity(GravityEnum gravityEnum0) {
    }

    public void setButtonStackedGravity(GravityEnum gravityEnum0) {
    }

    public void setDividerColor(int v) {
    }

    public void setMaxHeight(int v) {
        this.maxHeight = v;
    }

    public void setStackingBehavior(StackingBehavior stackingBehavior0) {
        this.clP = stackingBehavior0;
        this.invalidate();
    }

    class com.dji.industry.pandora.uikit.materialdialogs.internal.MDRootLayout.4 {
        static final int[] ciJ;

        static {
        }
    }

}

