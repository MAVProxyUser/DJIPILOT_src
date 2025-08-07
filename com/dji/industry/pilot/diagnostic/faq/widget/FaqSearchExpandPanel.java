package com.dji.industry.pilot.diagnostic.faq.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.industry.pilot.diagnostic.faq.adapter.FaqSearchAdapter;
import java.util.List;

public class FaqSearchExpandPanel extends ConstraintLayout implements OnStateChangeListener {
    public interface OnKeywordsChangeListener {
        void gf(String arg1);
    }

    public interface OnResultItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FAQModel arg1);
    }

    private View apP;
    private String dal;
    private OnKeywordsChangeListener dbA;
    private OnResultItemClickListener dbB;
    private FaqSearchAdapter dbz;
    View mPlaceHolder;
    RecyclerView mRecyclerView;
    EnhancedSearchView mSearchBar;
    private List results;

    public FaqSearchExpandPanel(Context context0) {
    }

    public FaqSearchExpandPanel(Context context0, AttributeSet attributeSet0) {
    }

    public FaqSearchExpandPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void O00000(List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.widget.EnhancedSearchView$OnStateChangeListener
    public void gl(String s) {
        this.dal = s;
        if(TextUtils.isEmpty(s)) {
            this.O00000(null);
            return;
        }
        this.gm(s);
    }

    private void gm(String s) {
    }

    public void hide() {
        this.setVisibility(8);
        this.O00000(null);
        this.mSearchBar.hide();
        this.mRecyclerView.setVisibility(8);
        ((FrameLayout)this.dbz.getEmptyView()).removeAllViews();
    }

    private void initialize() {
    }

    public static void lambda$06dv5GfHJyzqp9-WStjFVy-8Ed8(FaqSearchExpandPanel faqSearchExpandPanel0, BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.widget.EnhancedSearchView$OnStateChangeListener
    public void onCancel() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.widget.EnhancedSearchView$OnStateChangeListener
    public void onClear() {
    }

    void onClick() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    public void setOnKeywordsChangeListener(OnKeywordsChangeListener faqSearchExpandPanel$OnKeywordsChangeListener0) {
        this.dbA = faqSearchExpandPanel$OnKeywordsChangeListener0;
    }

    public void setOnResultItemClickListener(OnResultItemClickListener faqSearchExpandPanel$OnResultItemClickListener0) {
    }

    public void show() {
    }
}

