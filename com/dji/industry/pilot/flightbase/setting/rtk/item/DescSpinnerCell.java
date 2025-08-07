package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;
import java.util.List;

public class DescSpinnerCell extends DividerLinearLayout {
    public interface OnItemSelectedListener {
        void onItemSelected(DescSpinnerCell arg1, int arg2, int arg3, String arg4);
    }

    protected ArrayAdapter coE;
    private int coF;
    protected TextView cpJ;
    protected TextView cpv;
    private AdapterView.OnItemSelectedListener cqf;
    private OnItemSelectedListener eui;
    private AdapterView.OnItemSelectedListener euj;
    private Runnable euk;
    protected Spinner tN;

    public DescSpinnerCell(Context context0) {
        this(context0, null);
    }

    public DescSpinnerCell(Context context0, AttributeSet attributeSet0) {
    }

    public DescSpinnerCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    public DescSpinnerCell(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DescSpinnerCell descSpinnerCell0) {
    }

    static OnItemSelectedListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DescSpinnerCell descSpinnerCell0) {
        return descSpinnerCell0.eui;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DescSpinnerCell descSpinnerCell0, int v) {
        descSpinnerCell0.coF = v;
        return v;
    }

    static AdapterView.OnItemSelectedListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DescSpinnerCell descSpinnerCell0) {
        return descSpinnerCell0.euj;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {

        class com.dji.industry.pilot.flightbase.setting.rtk.item.DescSpinnerCell.3 extends ArrayAdapter {
            final DescSpinnerCell eul;

            com.dji.industry.pilot.flightbase.setting.rtk.item.DescSpinnerCell.3(DescSpinnerCell descSpinnerCell0, Context context0, int v) {
            }

            private boolean Wwwwwwwwwwwwwwwwww(TextView textView0) {
            }

            @Override  // android.widget.ArrayAdapter
            public View getDropDownView(int v, View view0, ViewGroup viewGroup0) {
            }
        }

    }

    public void de(String s) {
    }

    public String getCurrentEntry() {
        return (String)this.coE.getItem(this.coF);
    }

    public int getCurrentPosition() {
        return this.coF;
    }

    public int getEntryCount() {
    }

    public void iL(int v) {
    }

    public String iM(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerLinearLayout
    public void setBottomDividerEnable(boolean z) {
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
    }

    public void setEntries(List list0) {
    }

    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener adapterView$OnItemSelectedListener0) {
        this.euj = adapterView$OnItemSelectedListener0;
        this.tN.removeCallbacks(this.euk);
        this.tN.postDelayed(this.euk, 500L);
    }

    public void setOnSpinnerItemSelectedListener(OnItemSelectedListener descSpinnerCell$OnItemSelectedListener0) {
    }

    public void setSDescText(int v) {
    }

    public void setSDescText(String s) {
        this.cpJ.setVisibility(0);
        this.cpJ.setText(s);
    }

    public void setSummaryText(int v) {
    }

    public void setSummaryText(String s) {
    }

    class com.dji.industry.pilot.flightbase.setting.rtk.item.DescSpinnerCell.1 implements Runnable {
        final DescSpinnerCell eul;

        com.dji.industry.pilot.flightbase.setting.rtk.item.DescSpinnerCell.1() {
            DescSpinnerCell.this = descSpinnerCell0;
            super();
        }

        @Override
        public void run() {
        }
    }


    class com.dji.industry.pilot.flightbase.setting.rtk.item.DescSpinnerCell.2 implements AdapterView.OnItemSelectedListener {
        final DescSpinnerCell eul;

        com.dji.industry.pilot.flightbase.setting.rtk.item.DescSpinnerCell.2(DescSpinnerCell descSpinnerCell0) {
        }

        @Override  // android.widget.AdapterView$OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView0, View view0, int v, long v1) {
        }

        @Override  // android.widget.AdapterView$OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView0) {
        }
    }

}

