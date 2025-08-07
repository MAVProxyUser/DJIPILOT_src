package com.dji.industry.pandora.uikit.layout.taplayout;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dji.industry.pandora.R.dimen;
import com.dji.industry.pandora.utils.AndUtil;

public class QTabView extends TabView {
    public static class TabIcon {
        public static class Builder {
            private int chM;
            private int chN;
            private int chO;
            private int chP;
            private int chQ;
            private int chR;

            public TabIcon RE() {
            }

            public Builder Uu(int v, int v1) {
                this.chP = v;
                this.chQ = v1;
                return this;
            }

            public Builder Uuu(int v, int v1) {
            }

            public Builder ia(int v) {
            }

            public Builder ib(int v) {
            }
        }

        public int chM;
        public int chN;
        public int chO;
        public int chP;
        public int chQ;
        public int chR;

        private TabIcon(int v, int v1, int v2, int v3, int v4, int v5) {
        }

        TabIcon(int v, int v1, int v2, int v3, int v4, int v5, com.dji.industry.pandora.uikit.layout.taplayout.QTabView.1 qTabView$10) {
        }
    }

    public static class TabTitle {
        public static class com.dji.industry.pandora.uikit.layout.taplayout.QTabView.TabTitle.Builder {
            private String bJT;
            private int chS;
            private int chT;
            private int chU;

            public com.dji.industry.pandora.uikit.layout.taplayout.QTabView.TabTitle.Builder(Context context0) {
            }

            public TabTitle RF() {
            }

            public com.dji.industry.pandora.uikit.layout.taplayout.QTabView.TabTitle.Builder Xxxxxxxxxxx(int v, int v1) {
            }

            public com.dji.industry.pandora.uikit.layout.taplayout.QTabView.TabTitle.Builder db(String s) {
                this.bJT = s;
                return this;
            }

            public com.dji.industry.pandora.uikit.layout.taplayout.QTabView.TabTitle.Builder ic(int v) {
            }
        }

        public String bJT;
        public int chS;
        public int chT;
        public int chU;

        private TabTitle(int v, int v1, int v2, String s) {
        }

        TabTitle(int v, int v1, int v2, String s, com.dji.industry.pandora.uikit.layout.taplayout.QTabView.1 qTabView$10) {
        }
    }

    private int Ar;
    private TextView chG;
    private TabIcon chH;
    private TabTitle chI;
    private boolean chJ;
    private LinearLayout chK;
    private GradientDrawable chL;
    private Context mContext;
    private ImageView mIcon;
    private TextView mTitle;

    public QTabView(Context context0) {
        super(context0);
        this.mContext = context0;
        this.chL = new GradientDrawable();
        this.chL.setColor(0xFFE84E40);
        this.Ar = this.QQOOOOOOOO(30.0f);
        this.chH = new Builder().RE();
        this.chI = new com.dji.industry.pandora.uikit.layout.taplayout.QTabView.TabTitle.Builder(context0).RF();
        this.initView();
    }

    protected int QQOOOOOOOO(float f) {
    }

    private void RA() {
        this.chK = new LinearLayout(this.mContext);
        this.chK.setOrientation(0);
        this.chK.setMinimumHeight(this.Ar);
        this.chK.setPadding(this.QQOOOOOOOO(5.0f), this.QQOOOOOOOO(5.0f), this.QQOOOOOOOO(5.0f), this.QQOOOOOOOO(5.0f));
        this.chK.setGravity(17);
    }

    private void RB() {
    }

    private void RC() {
    }

    private void RD() {
        ImageView imageView0 = this.mIcon;
        if(imageView0 != null) {
            this.chK.removeView(imageView0);
        }
        this.mIcon = new ImageView(this.mContext);
        int v = AndUtil.TF() ? 10 : 7;
        this.mIcon.setPadding(this.QQOOOOOOOO(((float)v)), this.QQOOOOOOOO(((float)v)), this.QQOOOOOOOO(((float)v)), this.QQOOOOOOOO(((float)v)));
        this.mIcon.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = new FrameLayout.LayoutParams(this.getResources().getDimensionPixelSize(dimen.setting_panel_icon_side), this.getResources().getDimensionPixelSize(dimen.setting_panel_icon_side));
        this.mIcon.setLayoutParams(frameLayout$LayoutParams0);
        if(this.chH.chN == 0) {
            this.mIcon.setVisibility(8);
        }
        else {
            this.mIcon.setImageResource(this.chH.chN);
        }
        if(this.chH.chR != 0) {
            this.mIcon.setBackgroundResource(this.chH.chR);
        }
        this.hY(this.chH.chO);
    }

    public QTabView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabIcon qTabView$TabIcon0) {
    }

    public QTabView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabTitle qTabView$TabTitle0) {
    }

    public QTabView hW(int v) {
    }

    public QTabView hX(int v) {
    }

    private void hY(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.taplayout.TabView
    public TabView hZ(int v) {
    }

    private void initView() {
    }

    @Override  // android.widget.Checkable
    public boolean isChecked() {
    }

    @Override  // android.view.ViewGroup
    protected int[] onCreateDrawableState(int v) {
    }

    private void setBadgeImp(int v) {
    }

    @Override  // android.widget.Checkable
    public void setChecked(boolean z) {
    }

    @Override  // android.widget.Checkable
    public void toggle() {
    }

    class com.dji.industry.pandora.uikit.layout.taplayout.QTabView.1 {
    }

}

