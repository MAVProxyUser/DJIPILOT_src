package com.dji.industry.pandora.uikit.topaction;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView;
import com.dji.industry.pandora.R.layout;

public class ListTopSheetView extends TopSheetView {
    private RecyclerView mRecyclerView;

    public ListTopSheetView(Context context0) {
    }

    public ListTopSheetView(Context context0, AttributeSet attributeSet0) {
    }

    public ListTopSheetView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.topaction.TopSheetView
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ViewGroup viewGroup0) {
        LayoutInflater.from(context0).inflate(layout.view_list_sheet_content, viewGroup0, true);
    }

    public void setAdapter(Adapter recyclerView$Adapter0) {
    }
}

