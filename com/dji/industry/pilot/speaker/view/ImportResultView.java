package com.dji.industry.pilot.speaker.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.industry.pandora.utils.AndUtil;
import java.io.File;
import java.util.List;
import java.util.Map;

public class ImportResultView extends ConstraintLayout {
    class FailedListAdapter extends BaseQuickAdapter {
        private Map god;
        final ImportResultView goe;

        public FailedListAdapter(ImportResultView importResultView0, List list0, Map map0) {
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, File file0) {
        }

        @Override  // com.chad.library.adapter.base.BaseQuickAdapter
        public void convert(BaseViewHolder baseViewHolder0, Object object0) {
        }
    }

    ImageView mIconView;
    RecyclerView mRecyclerView;
    TextView mSuccessCountView;
    TextView mTitleView;

    public ImportResultView(Context context0) {
    }

    public ImportResultView(Context context0, AttributeSet attributeSet0) {
    }

    public ImportResultView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, Map map0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.mRecyclerView.getMeasuredHeight() > AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 150.0f)) {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.mRecyclerView.getLayoutParams();
            viewGroup$LayoutParams0.height = AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 150.0f);
            this.mRecyclerView.setLayoutParams(viewGroup$LayoutParams0);
        }
    }
}

