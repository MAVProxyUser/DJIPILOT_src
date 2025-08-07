package com.wx.wheelview.widget;

import android.app.AlertDialog;
import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.TextView;
import java.util.Arrays;
import java.util.List;

public class WheelViewDialog implements View.OnClickListener {
    public interface OnDialogItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwww(int arg1, Object arg2);
    }

    private AlertDialog bKS;
    private WheelViewStyle iLX;
    private View iMA;
    private WheelView iMB;
    private TextView iMC;
    private OnDialogItemClickListener iMD;
    private int iME;
    private Object iMF;
    private View iMz;
    private Context mContext;
    private TextView mTitle;

    public WheelViewDialog(Context context0) {
        this.mContext = context0;
        this.init();
    }

    public WheelViewDialog EA(int v) {
        this.mTitle.setTextColor(v);
        this.iMz.setBackgroundColor(v);
        this.iMA.setBackgroundColor(v);
        this.iMC.setTextColor(v);
        this.iLX.iMv = v;
        this.iLX.iMt = v;
        return this;
    }

    public WheelViewDialog EB(int v) {
    }

    public WheelViewDialog EC(int v) {
    }

    public WheelViewDialog ED(int v) {
    }

    public WheelViewDialog EE(int v) {
    }

    public WheelViewDialog EF(int v) {
        this.iMB.setWheelSize(v);
        return this;
    }

    public WheelViewDialog EG(int v) {
    }

    public WheelViewDialog Www(Object[] arr_object) {
        return this.eE(Arrays.asList(arr_object));
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelViewDialog wheelViewDialog0, int v) {
        wheelViewDialog0.iME = v;
        return v;
    }

    public WheelViewDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDialogItemClickListener wheelViewDialog$OnDialogItemClickListener0) {
        this.iMD = wheelViewDialog$OnDialogItemClickListener0;
        return this;
    }

    public WheelViewDialog cLy() {
    }

    public WheelViewDialog cLz() {
    }

    public WheelViewDialog eE(List list0) {
    }

    private void init() {

        class com.wx.wheelview.widget.WheelViewDialog.1 implements OnWheelItemSelectedListener {
            final WheelViewDialog iMG;

            com.wx.wheelview.widget.WheelViewDialog.1(WheelViewDialog wheelViewDialog0) {
            }

            @Override  // com.wx.wheelview.widget.WheelView$OnWheelItemSelectedListener
            public void Wwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
                WheelViewDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iMG, v);
                this.iMG.iMF = object0;
            }
        }

    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    public WheelViewDialog ph(boolean z) {
    }

    public WheelViewDialog sX(String s) {
        this.mTitle.setText(s);
        return this;
    }

    public WheelViewDialog sY(String s) {
    }
}

