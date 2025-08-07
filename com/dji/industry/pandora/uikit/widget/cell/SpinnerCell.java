package com.dji.industry.pandora.uikit.widget.cell;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import com.dji.industry.pandora.R.color;
import com.dji.industry.pandora.R.id;
import com.dji.industry.pandora.R.layout;
import com.dji.industry.pandora.R.styleable;
import com.dji.industry.pandora.uikit.layout.DividerConstraintLayout;
import com.dji.industry.pandora.uikit.util.ViewUtils;
import com.dji.industry.pandora.utils.AndUtil;
import java.util.ArrayList;
import java.util.List;

public class SpinnerCell extends DividerConstraintLayout {
    public interface ItemEnableCheck {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell arg1, int arg2, String arg3);
    }

    public interface OnItemSelectedListener {
        void onItemSelected(SpinnerCell arg1, int arg2, int arg3, String arg4);
    }

    protected ArrayAdapter coE;
    private int coF;
    private OnItemSelectedListener cpT;
    private int cpU;
    private int cpV;
    private int cpW;
    private int cpX;
    private int cpY;
    private int cpZ;
    protected TextView cpv;
    private int cqa;
    private Drawable cqb;
    private Drawable cqc;
    private boolean cqd;
    private ItemEnableCheck cqe;
    private AdapterView.OnItemSelectedListener cqf;
    protected TextView mTitle;
    protected Spinner tN;

    public SpinnerCell(Context context0) {
        this(context0, null);
    }

    public SpinnerCell(Context context0, AttributeSet attributeSet0) {
    }

    public SpinnerCell(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.cpV = -1;
        this.cpW = -1;
        this.cpX = -1;
        this.cpY = -1;
        this.cpZ = -1;
        this.cqa = -1;
        this.cqd = false;
        this.cqf = new AdapterView.OnItemSelectedListener() {
            final SpinnerCell cqg;

            @Override  // android.widget.AdapterView$OnItemSelectedListener
            public void onItemSelected(AdapterView adapterView0, View view0, int v, long v1) {
            }

            @Override  // android.widget.AdapterView$OnItemSelectedListener
            public void onNothingSelected(AdapterView adapterView0) {
            }
        };
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0, v);
    }

    public SpinnerCell(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0) {
    }

    static Drawable Wwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0) {
    }

    static ItemEnableCheck Wwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0) {
        return spinnerCell0.cqe;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0) {
        return spinnerCell0.cpZ;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0) {
    }

    static Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0) {
    }

    static OnItemSelectedListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
        SpinnerCell.inflate(context0, this.getLayoutId(), this);
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet0, styleable.SpinnerCell, v, 0);
        this.tN = (Spinner)this.findViewById(id.spinner);
        this.cpv = (TextView)this.findViewById(id.summary);
        this.mTitle = (TextView)this.findViewById(id.title);
        if(typedArray0.hasValue(styleable.SpinnerCell_title)) {
            this.mTitle.setText(typedArray0.getString(styleable.SpinnerCell_title));
            this.mTitle.setVisibility(0);
        }
        else {
            this.mTitle.setVisibility(8);
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_summary)) {
            this.cpv.setText(typedArray0.getString(styleable.SpinnerCell_summary));
        }
        else {
            this.cpv.setVisibility(8);
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_titleTextSize)) {
            this.mTitle.setTextSize(0, ((float)typedArray0.getDimensionPixelSize(styleable.SpinnerCell_titleTextSize, 16)));
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_summaryTextSize)) {
            this.cpv.setTextSize(0, ((float)typedArray0.getDimensionPixelSize(styleable.SpinnerCell_summaryTextSize, 14)));
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_spinnerTextSize)) {
            this.cpU = typedArray0.getDimensionPixelSize(styleable.SpinnerCell_spinnerTextSize, 18);
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_titleTextColor)) {
            TextView textView0 = this.mTitle;
            int v2 = AndUtil.jb(color.colorAccent);
            textView0.setTextColor(typedArray0.getColor(styleable.SpinnerCell_titleTextColor, v2));
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_summaryTextColor)) {
            TextView textView1 = this.cpv;
            int v3 = AndUtil.jb(color.colorAccent);
            textView1.setTextColor(typedArray0.getColor(styleable.SpinnerCell_summaryTextColor, v3));
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_spinnerTextColor)) {
            int v4 = AndUtil.jb(color.colorAccent);
            this.cpV = typedArray0.getColor(styleable.SpinnerCell_spinnerTextColor, v4);
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_spinnerBackground)) {
            this.tN.setBackground(typedArray0.getDrawable(styleable.SpinnerCell_spinnerBackground));
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_spinnerDropDownBg)) {
            this.tN.setPopupBackgroundDrawable(typedArray0.getDrawable(styleable.SpinnerCell_spinnerDropDownBg));
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_spinnerDropTextColor)) {
            int v5 = AndUtil.jb(color.colorAccent);
            this.cpW = typedArray0.getColor(styleable.SpinnerCell_spinnerDropTextColor, v5);
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_spinnerDropSelectTextColor)) {
            int v6 = AndUtil.jb(color.colorAccent);
            this.cpX = typedArray0.getColor(styleable.SpinnerCell_spinnerDropSelectTextColor, v6);
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_spinnerDropBgColor)) {
            int v7 = AndUtil.jb(color.white);
            this.cpY = typedArray0.getColor(styleable.SpinnerCell_spinnerDropBgColor, v7);
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_spinnerDropSelectBgColor)) {
            int v8 = AndUtil.jb(color.list_item_grey_100);
            this.cpZ = typedArray0.getColor(styleable.SpinnerCell_spinnerDropSelectBgColor, v8);
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_spinnerExpandIcon)) {
            this.cqb = typedArray0.getDrawable(styleable.SpinnerCell_spinnerExpandIcon);
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_spinnerCollapseIcon)) {
            this.cqc = typedArray0.getDrawable(styleable.SpinnerCell_spinnerCollapseIcon);
        }
        if(typedArray0.hasValue(styleable.SpinnerCell_layout)) {
            int v9 = typedArray0.getResourceId(styleable.SpinnerCell_layout, 0);
            if(v9 > 0) {
                this.addView(LayoutInflater.from(context0).inflate(v9, null));
            }
        }
        this.coE = new ArrayAdapter(this.getContext(), layout.cell_spinner_item_bord) {
            final SpinnerCell cqg;

            private boolean Wwwwwwwwwwwwwwwwww(TextView textView0) {
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0) {
                if(viewGroup0.getMeasuredWidth() == 0) {
                    return;
                }
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
                viewGroup$LayoutParams0.width = viewGroup0.getMeasuredWidth();
                view0.requestLayout();
            }

            @Override  // android.widget.ArrayAdapter
            public View getDropDownView(int v, View view0, ViewGroup viewGroup0) {
            }

            @Override  // android.widget.ArrayAdapter
            public View getView(int v, View view0, ViewGroup viewGroup0) {
            }

            public static void lambda$bXeypu7oi4ViaRsN8NYIa388jqU(ViewGroup viewGroup0, View view0) {
            }
        };
        if(typedArray0.hasValue(styleable.SpinnerCell_entries)) {
            CharSequence[] arr_charSequence = typedArray0.getTextArray(styleable.SpinnerCell_entries);
            if(arr_charSequence != null && arr_charSequence.length > 0) {
                ArrayList arrayList0 = new ArrayList(arr_charSequence.length);
                for(int v1 = 0; v1 < arr_charSequence.length; ++v1) {
                    arrayList0.add(arr_charSequence[v1].toString());
                }
                this.coE.addAll(arrayList0);
            }
        }
        typedArray0.recycle();
        this.coE.setDropDownViewResource(layout.cell_spinner_item_drop);
        this.tN.setOnItemSelectedListener(this.cqf);
        this.tN.setAdapter(this.coE);
        ViewUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.tN);
        this.setMinHeight(((int)AndUtil.TD()));
    }

    public void ay(boolean z) {
    }

    public void de(String s) {
    }

    public String getCurrentEntry() {
    }

    public int getCurrentPosition() {
    }

    public int getEntryCount() {
    }

    protected int getLayoutId() {
    }

    public void iL(int v) {
    }

    public String iM(int v) {
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
    }

    public void setEntries(List list0) {
    }

    public void setItemEnableCheck(ItemEnableCheck spinnerCell$ItemEnableCheck0) {
    }

    public void setOnItemSelectedListener(OnItemSelectedListener spinnerCell$OnItemSelectedListener0) {
        this.cpT = spinnerCell$OnItemSelectedListener0;
        if(spinnerCell$OnItemSelectedListener0 == null) {
            this.tN.setOnItemSelectedListener(null);
            return;
        }
        this.tN.setOnItemSelectedListener(this.cqf);
    }

    public void setSummaryText(int v) {
    }

    public void setSummaryText(String s) {
    }
}

