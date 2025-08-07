package com.dji.industry.pilot.diagnostic.hms.adapter;

import android.text.TextUtils;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.paging.PagedListAdapter;
import androidx.recyclerview.widget.DiffUtil.ItemCallback;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.dji.industry.pilot.diagnostic.hms.model.ExceptionRecord;
import java.util.Objects;

public class ExceptionRecordAdapter extends PagedListAdapter implements View.OnClickListener {
    static class ExceptionRecordViewHolder extends ViewHolder {
        private ImageView dda;
        private ImageView ddb;
        private TextView ddc;
        private TextView ddd;
        private TextView dde;
        private TextView ddf;

        ExceptionRecordViewHolder(View view0) {
        }

        void Kkkkkkkkkkkkkkkkkkkk(int v, int v1, int v2) {
        }

        private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExceptionRecord exceptionRecord0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExceptionRecord exceptionRecord0) {
            if(exceptionRecord0 == null) {
                return;
            }
            int v = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(exceptionRecord0);
            this.dda.setImageResource(v);
            this.ddd.setText(exceptionRecord0.getSolution());
            this.ddc.setText(exceptionRecord0.getReason());
            if(TextUtils.isEmpty(exceptionRecord0.getDateTime())) {
                this.ddf.setVisibility(8);
            }
            else {
                this.ddf.setVisibility(0);
                this.ddf.setText(exceptionRecord0.getDateTime());
            }
            this.lo(exceptionRecord0.getLevel());
            if(!TextUtils.isEmpty(exceptionRecord0.NA()) && !TextUtils.equals(exceptionRecord0.NA(), "0")) {
                this.ddb.setVisibility(0);
                return;
            }
            this.ddb.setVisibility(4);
        }

        void lo(int v) {
        }
    }

    public interface OnItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExceptionRecord arg1);
    }

    private OnItemClickListener dcY;
    private static ItemCallback dcZ;

    static {
    }

    public ExceptionRecordViewHolder Wwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExceptionRecordViewHolder exceptionRecordAdapter$ExceptionRecordViewHolder0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnItemClickListener exceptionRecordAdapter$OnItemClickListener0) {
    }

    @Override  // androidx.paging.PagedListAdapter
    public int getItemCount() {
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

    final class com.dji.industry.pilot.diagnostic.hms.adapter.ExceptionRecordAdapter.1 extends ItemCallback {
        @Override  // androidx.recyclerview.widget.DiffUtil$ItemCallback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
        }

        @Override  // androidx.recyclerview.widget.DiffUtil$ItemCallback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExceptionRecord exceptionRecord0, ExceptionRecord exceptionRecord1) {
            return Objects.equals(exceptionRecord0, exceptionRecord1);
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExceptionRecord exceptionRecord0, ExceptionRecord exceptionRecord1) {
        }
    }

}

