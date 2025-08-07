package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;
import com.google.android.material.tabs.TabLayout.OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout.Tab;
import com.google.android.material.tabs.TabLayout;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class AdjustableEditorCell extends DividerLinearLayout {
    public interface OnSelectHeightListener {
        void jT(boolean arg1);
    }

    public interface OnValueChangedListener {
        void onValueChanged(AdjustableEditorCell arg1, double arg2);
    }

    private String etO;
    private BigDecimal etP;
    private BigDecimal etQ;
    private BigDecimal etR;
    private BigDecimal etS;
    private boolean etT;
    private String etU;
    private int etV;
    private OnValueChangedListener fVj;
    private OnSelectHeightListener fVk;
    private boolean fVl;
    OnTabSelectedListener fVm;
    private DecimalFormat mDecimalFormat;
    LongClickButton mDecreaseBtn;
    EditText mEditText;
    LongClickButton mIncreaseBtn;
    TextView mSummaryTv;
    TabLayout mTabLayout;
    LinearLayout mTitleLayout;
    TextView mTitleTv;

    public AdjustableEditorCell(Context context0) {
    }

    public AdjustableEditorCell(Context context0, AttributeSet attributeSet0) {
    }

    public AdjustableEditorCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    public AdjustableEditorCell(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Tr() {

        class com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableEditorCell.1 implements TextWatcher {
            final AdjustableEditorCell fVn;

            com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableEditorCell.1(AdjustableEditorCell adjustableEditorCell0) {
            }

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }
        }

    }

    private void Wwwwwwwwwwwwww(View view0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2) {
    }

    static OnSelectHeightListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0) {
    }

    static BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0) {
    }

    static BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0, String s) {
        adjustableEditorCell0.etO = s;
        return s;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongClickButton longClickButton0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    private boolean aMQ() {
        String s = this.mEditText.getText().toString();
        if(TextUtils.isEmpty(s)) {
            return false;
        }
        if(!this.etU.isEmpty()) {
            s = s.replace(this.etU, "").trim();
        }
        try {
            this.etP = new BigDecimal(s);
            return true;
        }
        catch(NumberFormatException numberFormatException0) {
            numberFormatException0.printStackTrace();
            return false;
        }
    }

    private void aMR() {
    }

    public void ay(boolean z) {
    }

    private void bvI() {
        DecimalFormatSymbols decimalFormatSymbols0 = new DecimalFormatSymbols(Locale.US);
        this.mDecimalFormat = new DecimalFormat(this.getDecimalFormatPattern(), decimalFormatSymbols0);
        this.mDecimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormatSymbols0.setDecimalSeparator('.');
        this.mDecimalFormat.setDecimalFormatSymbols(decimalFormatSymbols0);
    }

    private void bvJ() {
    }

    public void bvK() {
    }

    public void bvL() {
    }

    private void bvM() {
    }

    private void bvN() {
    }

    private String getDecimalFormatPattern() {
    }

    public int getLayoutId() {
    }

    public void jR(boolean z) {
    }

    public void jS(boolean z) {
    }

    public static void lambda$389St4azXpC12Yjcl4e6WRD4Sn0(AdjustableEditorCell adjustableEditorCell0) {
    }

    public static void lambda$KAXgYnXcpuuMPEaFS3uY8vqf9Q8(AdjustableEditorCell adjustableEditorCell0, View view0, boolean z) {
    }

    public static boolean lambda$WdkNgOHTuit6VwCWT61p20cA_vQ(AdjustableEditorCell adjustableEditorCell0, TextView textView0, int v, KeyEvent keyEvent0) {
        return adjustableEditorCell0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(textView0, v, keyEvent0);
    }

    void onDecreaseBtnClick() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    void onIncreaseBtnClick() {
    }

    public void setCannotExceedRange(boolean z) {
        this.etT = z;
    }

    private void setEditText(boolean z) {
        String s = this.mDecimalFormat.format(this.etP) + " " + this.etU;
        this.mEditText.setText(s);
        this.mEditText.setSelection(s.length());
        this.etO = null;
        this.mEditText.clearFocus();
        OnValueChangedListener adjustableEditorCell$OnValueChangedListener0 = this.fVj;
        if(adjustableEditorCell$OnValueChangedListener0 != null && (z)) {
            adjustableEditorCell$OnValueChangedListener0.onValueChanged(this, this.etP.doubleValue());
        }
    }

    public void setInputType(int v) {
    }

    public void setOnSelectHeightListener(OnSelectHeightListener adjustableEditorCell$OnSelectHeightListener0) {
    }

    public void setOnValueChangedListener(OnValueChangedListener adjustableEditorCell$OnValueChangedListener0) {
        this.fVj = adjustableEditorCell$OnValueChangedListener0;
    }

    public void setSummary(String s) {
    }

    public void setTitle(String s) {
    }

    public void setUnit(String s) {
        DecimalFormat decimalFormat0 = new DecimalFormat(this.getDecimalFormatPattern(), new DecimalFormatSymbols(Locale.US));
        this.mEditText.setText(decimalFormat0.format(this.etP));
        this.etU = s;
        String s1 = this.mEditText.getText().toString();
        if(this.etU != null && !s1.contains(this.etU)) {
            String s2 = s1.replace(" ", "") + " " + this.etU;
            this.mEditText.setText(s2);
            this.mEditText.setSelection(s2.length());
        }
    }

    public void setValue(double f) {
    }

    class com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableEditorCell.2 implements OnTabSelectedListener {
        final AdjustableEditorCell fVn;

        com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableEditorCell.2(AdjustableEditorCell adjustableEditorCell0) {
        }

        @Override  // com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener
        public void onTabReselected(Tab tabLayout$Tab0) {
        }

        @Override  // com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener
        public void onTabSelected(Tab tabLayout$Tab0) {
        }

        @Override  // com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener
        public void onTabUnselected(Tab tabLayout$Tab0) {
        }
    }

}

