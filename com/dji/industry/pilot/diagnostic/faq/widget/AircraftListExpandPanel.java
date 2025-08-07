package com.dji.industry.pilot.diagnostic.faq.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.ButterKnife;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.industry.pilot.diagnostic.faq.adapter.FaqAircraftLinearAdapter;
import dji.common.product.Model;
import java.util.ArrayList;
import java.util.List;

public class AircraftListExpandPanel extends ConstraintLayout {
    public interface OnItemClickListener {
        void onClickItem(Model arg1);
    }

    public interface OnPlaceHolderClickListener {
        void onClickPlaceHolder();
    }

    private List cZU;
    private FaqAircraftLinearAdapter dbn;
    private OnItemClickListener dbo;
    private OnPlaceHolderClickListener dbp;
    RecyclerView mAircraftRecyclerViewExpand;
    View mPlaceHolder;

    public AircraftListExpandPanel(Context context0) {
    }

    public AircraftListExpandPanel(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.cZU = new ArrayList();
    }

    public AircraftListExpandPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, List list0) {
    }

    static OnPlaceHolderClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftListExpandPanel aircraftListExpandPanel0) {
        return aircraftListExpandPanel0.dbp;
    }

    static OnItemClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftListExpandPanel aircraftListExpandPanel0) {
    }

    public void hide() {
    }

    protected void initialize() {

        class com.dji.industry.pilot.diagnostic.faq.widget.AircraftListExpandPanel.1 implements com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener {
            final AircraftListExpandPanel dbq;

            com.dji.industry.pilot.diagnostic.faq.widget.AircraftListExpandPanel.1(AircraftListExpandPanel aircraftListExpandPanel0) {
            }

            @Override  // com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
                Model model0 = (Model)this.dbq.dbn.getItem(v);
                if(model0 == null) {
                    return;
                }
                if(AircraftListExpandPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dbq) == null) {
                    return;
                }
                AircraftListExpandPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dbq).onClickItem(model0);
            }
        }


        class com.dji.industry.pilot.diagnostic.faq.widget.AircraftListExpandPanel.2 implements View.OnClickListener {
            final AircraftListExpandPanel dbq;

            com.dji.industry.pilot.diagnostic.faq.widget.AircraftListExpandPanel.2(AircraftListExpandPanel aircraftListExpandPanel0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ButterKnife.bind(this);
        this.initialize();
    }

    public void setOnItemClickListener(OnItemClickListener aircraftListExpandPanel$OnItemClickListener0) {
    }

    public void setOnPlaceHolderClickListener(OnPlaceHolderClickListener aircraftListExpandPanel$OnPlaceHolderClickListener0) {
    }
}

