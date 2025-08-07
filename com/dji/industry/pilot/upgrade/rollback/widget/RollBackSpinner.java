package com.dji.industry.pilot.upgrade.rollback.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatTextView;

public class RollBackSpinner extends AppCompatTextView implements View.OnClickListener, AdapterView.OnItemClickListener {
    class DropDownAdapter extends BaseAdapter {
        final RollBackSpinner gwQ;

        private DropDownAdapter(RollBackSpinner rollBackSpinner0) {
        }

        DropDownAdapter(com.dji.industry.pilot.upgrade.rollback.widget.RollBackSpinner.1 rollBackSpinner$10) {
        }

        @Override  // android.widget.Adapter
        public int getCount() {
        }

        @Override  // android.widget.Adapter
        public Object getItem(int v) {
        }

        @Override  // android.widget.Adapter
        public long getItemId(int v) {
        }

        @Override  // android.widget.Adapter
        public View getView(int v, View view0, ViewGroup viewGroup0) {
        }

        public String wt(int v) {
        }
    }

    private static final String TAG;
    public static final int gwD;
    public static final int gwE;
    public static final int gwF;
    private PopupWindow gwG;
    private int gwH;
    private AdapterView.OnItemClickListener gwI;
    private String[] gwJ;
    private DropDownAdapter gwK;
    private ListView gwL;
    private int gwM;
    private int gwN;
    private ColorStateList gwO;
    private int gwP;
    private int height;
    private View view;
    private int width;

    public RollBackSpinner(Context context0) {
    }

    public RollBackSpinner(Context context0, AttributeSet attributeSet0) {
    }

    public RollBackSpinner(Context context0, AttributeSet attributeSet0, int v) {
    }

    static ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackSpinner rollBackSpinner0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackSpinner rollBackSpinner0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackSpinner rollBackSpinner0) {
        return rollBackSpinner0.gwH;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackSpinner rollBackSpinner0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackSpinner rollBackSpinner0) {
        return rollBackSpinner0.width;
    }

    static String[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackSpinner rollBackSpinner0) {
    }

    private void bIU() {

        class com.dji.industry.pilot.upgrade.rollback.widget.RollBackSpinner.1 extends PopupWindow {
            final RollBackSpinner gwQ;

            com.dji.industry.pilot.upgrade.rollback.widget.RollBackSpinner.1(RollBackSpinner rollBackSpinner0, View view0) {
            }

            @Override  // android.widget.PopupWindow
            public void dismiss() {
            }
        }

    }

    private int getMaxHeightSize() {
        return this.gwJ.length > 6 ? 6 : this.gwJ.length;
    }

    public int getSelectedItemPosition() {
    }

    private void initView() {
        if(this.isInEditMode()) {
            return;
        }
        this.view = RollBackSpinner.inflate(this.getContext(), 0x7F0D00B6, null);  // layout:custom_spinner
        this.gwL = (ListView)this.view.findViewById(0x7F0A0305);  // id:custom_spinner_list
        this.setClickable(true);
        this.setOnClickListener(this);
        this.gwL.setOnItemClickListener(this);
        this.gwN = this.getResources().getColor(0x7F0602EF);  // color:rollback_spinner_txt_blue
        try {
            XmlResourceParser xmlResourceParser0 = this.getResources().getXml(0x7F140004);  // xml:rollback_spinner_text_color
            this.gwO = ColorStateList.createFromXml(this.getResources(), xmlResourceParser0);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            Log.d("RollBackSpinner", "RollBackSpinner xml error:" + exception0.getMessage());
        }
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
    }

    public void setData(String[] arr_s) {
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener adapterView$OnItemClickListener0) {
    }

    public void setSelection(int v) {
    }

    public void setShowType(int v) {
    }

    private boolean ws(int v) {
    }
}

