package com.dji.industry.pandora.uikit.materialdialogs.simplelist;

import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.materialdialogs.internal.MDAdapter;
import java.util.List;

public class MaterialSimpleListAdapter extends Adapter implements MDAdapter {
    public interface Callback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog arg1, int arg2, MaterialSimpleListItem arg3);
    }

    static class SimpleListVH extends ViewHolder implements View.OnClickListener {
        final TextView bMm;
        final MaterialSimpleListAdapter cmt;
        final ImageView icon;

        SimpleListVH(View view0, MaterialSimpleListAdapter materialSimpleListAdapter0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }
    }

    private MaterialDialog ciy;
    private Callback cmr;
    private List items;

    public MaterialSimpleListAdapter(Callback materialSimpleListAdapter$Callback0) {
    }

    public SimpleListVH Wwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.materialdialogs.internal.MDAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0) {
    }

    static MaterialDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialSimpleListAdapter materialSimpleListAdapter0) {
    }

    static Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialSimpleListAdapter materialSimpleListAdapter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimpleListVH materialSimpleListAdapter$SimpleListVH0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialSimpleListItem materialSimpleListItem0) {
    }

    public void clear() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemCount() {
    }

    public MaterialSimpleListItem ix(int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
    }
}

