package com.dji.active.ui;

import android.app.AlertDialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup.OnCheckedChangeListener;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import com.dji.active.ActivateStatusListener;
import com.dji.active.ActiveInjectManager;
import com.dji.active.IActiveInject;
import com.dji.active.R.id;
import com.dji.active.R.layout;
import com.dji.active.model.DJIActivateIndustryType;
import java.util.ArrayList;
import java.util.List;

public class ActivateIndustryInfoView extends ActivateBaseView implements ActivateStatusListener, OnSelectListener {
    private ActivateIndustryItemWidget bKL;
    private ActivateIndustryItemWidget bKM;
    private ActivateIndustryItemWidget bKN;
    private ActivateIndustryItemWidget bKO;
    private ActivateIndustryItemRadioGroup bKP;
    private Button bKQ;
    private TextView bKR;
    private AlertDialog bKS;
    IActiveInject bKT;
    private List bKU;
    private static final int bKV;
    private DJIActivateIndustryType bKW;
    private String bKX;
    private Context mContext;
    private EditText mInputEt;
    private ScrollView mScrollView;

    public ActivateIndustryInfoView(Context context0) {
    }

    public ActivateIndustryInfoView(Context context0, AttributeSet attributeSet0) {
    }

    public ActivateIndustryInfoView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mContext = context0;
        LayoutInflater.from(context0).inflate(layout.activate_industry_info, this, true);
        this.setOrientation(1);
        this.bKT = ActiveInjectManager.getInstance.getActiveInject();
    }

    @Override  // com.dji.active.ui.ActivateBaseView, com.dji.active.ActivateStatusListener
    public boolean FF() {
    }

    private void Hz() {

        class com.dji.active.ui.ActivateIndustryInfoView.4 implements TextWatcher {
            final ActivateIndustryInfoView bKY;

            com.dji.active.ui.ActivateIndustryInfoView.4(ActivateIndustryInfoView activateIndustryInfoView0) {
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


        class com.dji.active.ui.ActivateIndustryInfoView.5 implements View.OnClickListener {
            final ActivateIndustryInfoView bKY;

            com.dji.active.ui.ActivateIndustryInfoView.5(ActivateIndustryInfoView activateIndustryInfoView0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.dji.active.ui.ActivateIndustryInfoView.6 implements View.OnClickListener {
            final ActivateIndustryInfoView bKY;

            com.dji.active.ui.ActivateIndustryInfoView.6(ActivateIndustryInfoView activateIndustryInfoView0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
                ActivateIndustryInfoView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bKY, ActivateIndustryInfoView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bKY).getText().toString().trim());
                if(!ActivateIndustryInfoView.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bKY).isEmpty()) {
                    ActivateIndustryInfoView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bKY).dismiss();
                    ActivateIndustryInfoView.Wwwwwwwwwwwwwwwwwwwwwwwww(this.bKY);
                    ActivateIndustryInfoView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bKY).setEnabled(true);
                    return;
                }
                ActivateIndustryInfoView.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.bKY);
            }
        }

    }

    private void IN() {
    }

    private void IO() {
    }

    private void IP() {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryInfoView activateIndustryInfoView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryInfoView activateIndustryInfoView0) {
    }

    static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryInfoView activateIndustryInfoView0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryInfoView activateIndustryInfoView0) {
        return activateIndustryInfoView0.bKX;
    }

    static Button Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryInfoView activateIndustryInfoView0) {
    }

    static AlertDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryInfoView activateIndustryInfoView0) {
    }

    static EditText Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryInfoView activateIndustryInfoView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryInfoView activateIndustryInfoView0) {
    }

    static DJIActivateIndustryType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryInfoView activateIndustryInfoView0) {
    }

    static DJIActivateIndustryType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryInfoView activateIndustryInfoView0, DJIActivateIndustryType dJIActivateIndustryType0) {
        activateIndustryInfoView0.bKW = dJIActivateIndustryType0;
        return dJIActivateIndustryType0;
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryInfoView activateIndustryInfoView0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryInfoView activateIndustryInfoView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryItemWidget activateIndustryItemWidget0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActivateIndustryType[] arr_dJIActivateIndustryType, String[] arr_s) {
    }

    @Override  // com.dji.active.ui.ActivateIndustryItemWidget$OnSelectListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryItemWidget activateIndustryItemWidget0, boolean z) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.bKL = (ActivateIndustryItemWidget)this.findViewById(id.activate_statement_industry_safety);
        this.bKM = (ActivateIndustryItemWidget)this.findViewById(id.activate_statement_industry_energy);
        this.bKN = (ActivateIndustryItemWidget)this.findViewById(id.activate_statement_industry_surveying);
        this.bKO = (ActivateIndustryItemWidget)this.findViewById(id.activate_statement_industry_other);
        this.bKP = (ActivateIndustryItemRadioGroup)this.findViewById(id.activate_statement_industry_details_group);
        this.mScrollView = (ScrollView)this.findViewById(id.activate_statement_industry_details_scroll);
        this.bKQ = (Button)this.findViewById(id.activate_statement_industry_next);
        this.bKU = new ArrayList();
        this.bKU.add(this.bKL);
        this.bKU.add(this.bKM);
        this.bKU.add(this.bKN);
        this.bKU.add(this.bKO);
        ActivateIndustryInfoView.bJI = DJIActivateIndustryType.UNKNOWN;
        ActivateIndustryInfoView.bJJ = null;
        this.post(new Runnable() {
            final ActivateIndustryInfoView bKY;

            @Override
            public void run() {
            }
        });
        this.bKL.setOnSelectListener(this);
        this.bKM.setOnSelectListener(this);
        this.bKN.setOnSelectListener(this);
        this.bKO.setOnSelectListener(this);
        this.bKP.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            final ActivateIndustryInfoView bKY;

            @Override  // android.widget.RadioGroup$OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup0, int v) {
            }
        });
        this.bKQ.setOnClickListener(new View.OnClickListener() {
            final ActivateIndustryInfoView bKY;

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        });
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        this.bKL.setOnSelectListener(null);
        this.bKM.setOnSelectListener(null);
        this.bKN.setOnSelectListener(null);
        this.bKO.setOnSelectListener(null);
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }
}

