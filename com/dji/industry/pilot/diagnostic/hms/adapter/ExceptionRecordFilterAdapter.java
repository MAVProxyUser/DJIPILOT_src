package com.dji.industry.pilot.diagnostic.hms.adapter;

import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil.Callback;
import androidx.recyclerview.widget.DiffUtil.DiffResult;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.dji.industry.pilot.diagnostic.hms.model.HmsModule;
import com.dji.industry.pilot.diagnostic.hms.model.HmsModuleFilter;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;

public class ExceptionRecordFilterAdapter extends Adapter implements View.OnClickListener {
    static class ExceptionRecordFilterViewHolder extends ViewHolder {
        private TextView ddo;
        private TextView ddp;

        public ExceptionRecordFilterViewHolder(View view0) {
        }

        static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExceptionRecordFilterViewHolder exceptionRecordFilterAdapter$ExceptionRecordFilterViewHolder0) {
            return exceptionRecordFilterAdapter$ExceptionRecordFilterViewHolder0.ddo;
        }
    }

    public interface OnItemClickListener {
        void onItemClick(int arg1);
    }

    private static final int MAX_VALUE;
    private Disposable csu;
    private final List ddg;
    private HashMap ddh;
    private OnItemClickListener ddi;
    private HmsModule ddj;
    private boolean ddk;

    public void OO000000(List list0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) {
    }

    public ExceptionRecordFilterViewHolder Wwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    static HashMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExceptionRecordFilterAdapter exceptionRecordFilterAdapter0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExceptionRecordFilterAdapter exceptionRecordFilterAdapter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, List list0, DiffResult diffUtil$DiffResult0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, HashMap hashMap0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, HashMap hashMap0, SingleEmitter singleEmitter0) throws Exception {
        singleEmitter0.onSuccess(DiffUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Callback(list0, hashMap0) {
            final List ddl;
            final HashMap ddm;
            final ExceptionRecordFilterAdapter ddn;

            @Override  // androidx.recyclerview.widget.DiffUtil$Callback
            public boolean Il(int v, int v1) {
            }

            @Override  // androidx.recyclerview.widget.DiffUtil$Callback
            public boolean Ill(int v, int v1) {
            }

            @Override  // androidx.recyclerview.widget.DiffUtil$Callback
            public int mm() {
            }

            @Override  // androidx.recyclerview.widget.DiffUtil$Callback
            public int mn() {
            }
        }));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExceptionRecordFilterViewHolder exceptionRecordFilterAdapter$ExceptionRecordFilterViewHolder0, int v) {
        HmsModuleFilter hmsModuleFilter0 = (HmsModuleFilter)this.ddg.get(v);
        exceptionRecordFilterAdapter$ExceptionRecordFilterViewHolder0.itemView.setSelected(this.lq(v));
        ExceptionRecordFilterViewHolder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(exceptionRecordFilterAdapter$ExceptionRecordFilterViewHolder0).setText(hmsModuleFilter0.alA());
        if(this.ddk) {
            int v1 = 0;
            exceptionRecordFilterAdapter$ExceptionRecordFilterViewHolder0.ddp.setVisibility(0);
            HashMap hashMap0 = this.ddh;
            if(hashMap0 != null) {
                Integer integer0 = (Integer)hashMap0.get(hmsModuleFilter0);
                if(integer0 != null) {
                    v1 = (int)integer0;
                }
            }
            exceptionRecordFilterAdapter$ExceptionRecordFilterViewHolder0.ddp.setText(String.valueOf((v1 > 0x7FFFFFFF ? 0x7FFFFFFF : v1)));
            exceptionRecordFilterAdapter$ExceptionRecordFilterViewHolder0.ddp.setBackgroundResource((v1 <= 0 ? 0x7F080105 : 0x7F080104));  // drawable:background_hms_exception_count_zero
            return;
        }
        exceptionRecordFilterAdapter$ExceptionRecordFilterViewHolder0.ddp.setVisibility(8);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnItemClickListener exceptionRecordFilterAdapter$OnItemClickListener0) {
    }

    public void destroy() {
        this.ddi = null;
        if(this.csu != null && !this.csu.isDisposed()) {
            this.csu.dispose();
        }
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemCount() {
    }

    public static void lambda$L1aQiQBh2QVulPhLwE449Tqy0iw(ExceptionRecordFilterAdapter exceptionRecordFilterAdapter0, HashMap hashMap0, List list0, DiffResult diffUtil$DiffResult0) {
    }

    public HmsModuleFilter lp(int v) {
    }

    private boolean lq(int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
    }

    public void setEnableDataCount(boolean z) {
    }

    public void setSelectedFilter(HmsModule hmsModule0) {
    }
}

