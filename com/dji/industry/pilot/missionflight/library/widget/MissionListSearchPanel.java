package com.dji.industry.pilot.missionflight.library.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.missionflight.library.adapter.MissionGridAdapter;
import java.util.List;

public class MissionListSearchPanel extends ConstraintLayout implements OnStateChangeListener {
    public interface OnItemClickListener {
        void onClickItem(MissionInfoModel arg1);
    }

    public interface OnKeywordsChangeListener {
        void gf(String arg1);
    }

    private OnItemClickListener fzM;
    private OnKeywordsChangeListener fzN;
    MissionGridAdapter fzf;
    private List fzg;
    RecyclerView mRecyclerView;
    SearchView mSearchBar;

    public MissionListSearchPanel(Context context0) {
    }

    public MissionListSearchPanel(Context context0, AttributeSet attributeSet0) {
    }

    public MissionListSearchPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void T(List list0) {
        this.fzg.clear();
        this.fzg.addAll(list0);
        this.fzf.setNewData(this.fzg);
        this.fzf.notifyDataSetChanged();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.widget.SearchView$OnStateChangeListener
    public void gl(String s) {
    }

    private void gm(String s) {
    }

    public void hide() {
    }

    protected void initialize() {
    }

    public static void lambda$mYNNjYOMcuroFS59JUq2W8mGheg(MissionListSearchPanel missionListSearchPanel0, BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
        missionListSearchPanel0.Wwwwwwwwwwwwwwwwwwwwwwwwww(baseQuickAdapter0, view0, v);
    }

    @Override  // com.dji.industry.pilot.missionflight.library.widget.SearchView$OnStateChangeListener
    public void onCancel() {
        this.hide();
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    public void rT(int v) {
    }

    public void setOnItemClickListener(OnItemClickListener missionListSearchPanel$OnItemClickListener0) {
    }

    public void setOnKeywordsChangeListener(OnKeywordsChangeListener missionListSearchPanel$OnKeywordsChangeListener0) {
        this.fzN = missionListSearchPanel$OnKeywordsChangeListener0;
    }

    public void show() {
        this.setVisibility(0);
        this.mSearchBar.show();
    }
}

