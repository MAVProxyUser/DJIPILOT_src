package com.chad.library.adapter.base;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.SparseArray;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View.OnTouchListener;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.Adapter;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView.OnItemLongClickListener;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class BaseViewHolder extends ViewHolder {
    private BaseQuickAdapter adapter;
    Object associatedObject;
    private final LinkedHashSet childClickViewIds;
    public View convertView;
    private final LinkedHashSet itemChildLongClickViewIds;
    private final HashSet nestViews;
    private final SparseArray views;

    public BaseViewHolder(View view0) {
    }

    static BaseQuickAdapter access$000(BaseViewHolder baseViewHolder0) {
    }

    static int access$100(BaseViewHolder baseViewHolder0) {
    }

    public BaseViewHolder addOnClickListener(int[] arr_v) {

        class com.chad.library.adapter.base.BaseViewHolder.1 implements View.OnClickListener {
            com.chad.library.adapter.base.BaseViewHolder.1(BaseViewHolder baseViewHolder0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    public BaseViewHolder addOnLongClickListener(int[] arr_v) {

        class com.chad.library.adapter.base.BaseViewHolder.2 implements View.OnLongClickListener {
            com.chad.library.adapter.base.BaseViewHolder.2(BaseViewHolder baseViewHolder0) {
            }

            @Override  // android.view.View$OnLongClickListener
            public boolean onLongClick(View view0) {
            }
        }

    }

    public Object getAssociatedObject() {
    }

    public HashSet getChildClickViewIds() {
        return this.childClickViewIds;
    }

    private int getClickPosition() {
        return this.getLayoutPosition() < this.adapter.getHeaderLayoutCount() ? 0 : this.getLayoutPosition() - this.adapter.getHeaderLayoutCount();
    }

    public View getConvertView() {
    }

    public HashSet getItemChildLongClickViewIds() {
    }

    public Set getNestViews() {
    }

    public View getView(int v) {
    }

    public BaseViewHolder linkify(int v) {
    }

    public BaseViewHolder setAdapter(int v, Adapter adapter0) {
    }

    protected BaseViewHolder setAdapter(BaseQuickAdapter baseQuickAdapter0) {
    }

    public BaseViewHolder setAlpha(int v, float f) {
        if(Build.VERSION.SDK_INT >= 11) {
            this.getView(v).setAlpha(f);
            return this;
        }
        AlphaAnimation alphaAnimation0 = new AlphaAnimation(f, f);
        alphaAnimation0.setDuration(0L);
        alphaAnimation0.setFillAfter(true);
        this.getView(v).startAnimation(alphaAnimation0);
        return this;
    }

    public void setAssociatedObject(Object object0) {
    }

    public BaseViewHolder setBackgroundColor(int v, int v1) {
        this.getView(v).setBackgroundColor(v1);
        return this;
    }

    public BaseViewHolder setBackgroundRes(int v, int v1) {
        this.getView(v).setBackgroundResource(v1);
        return this;
    }

    public BaseViewHolder setChecked(int v, boolean z) {
    }

    public BaseViewHolder setEnabled(int v, boolean z) {
    }

    public BaseViewHolder setGone(int v, boolean z) {
    }

    public BaseViewHolder setImageBitmap(int v, Bitmap bitmap0) {
    }

    public BaseViewHolder setImageDrawable(int v, Drawable drawable0) {
    }

    public BaseViewHolder setImageResource(int v, int v1) {
        ((ImageView)this.getView(v)).setImageResource(v1);
        return this;
    }

    public BaseViewHolder setMax(int v, int v1) {
    }

    public BaseViewHolder setNestView(int[] arr_v) {
    }

    public BaseViewHolder setOnCheckedChangeListener(int v, CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
    }

    @Deprecated
    public BaseViewHolder setOnClickListener(int v, View.OnClickListener view$OnClickListener0) {
        this.getView(v).setOnClickListener(view$OnClickListener0);
        return this;
    }

    public BaseViewHolder setOnItemClickListener(int v, AdapterView.OnItemClickListener adapterView$OnItemClickListener0) {
    }

    public BaseViewHolder setOnItemLongClickListener(int v, AdapterView.OnItemLongClickListener adapterView$OnItemLongClickListener0) {
    }

    public BaseViewHolder setOnItemSelectedClickListener(int v, AdapterView.OnItemSelectedListener adapterView$OnItemSelectedListener0) {
    }

    public BaseViewHolder setOnLongClickListener(int v, View.OnLongClickListener view$OnLongClickListener0) {
    }

    public BaseViewHolder setOnTouchListener(int v, View.OnTouchListener view$OnTouchListener0) {
    }

    public BaseViewHolder setProgress(int v, int v1) {
    }

    public BaseViewHolder setProgress(int v, int v1, int v2) {
    }

    public BaseViewHolder setRating(int v, float f) {
        ((RatingBar)this.getView(v)).setRating(f);
        return this;
    }

    public BaseViewHolder setRating(int v, float f, int v1) {
    }

    public BaseViewHolder setTag(int v, int v1, Object object0) {
    }

    public BaseViewHolder setTag(int v, Object object0) {
    }

    public BaseViewHolder setText(int v, int v1) {
    }

    public BaseViewHolder setText(int v, CharSequence charSequence0) {
    }

    public BaseViewHolder setTextColor(int v, int v1) {
    }

    public BaseViewHolder setTypeface(int v, Typeface typeface0) {
        TextView textView0 = (TextView)this.getView(v);
        textView0.setTypeface(typeface0);
        textView0.setPaintFlags(textView0.getPaintFlags() | 0x80);
        return this;
    }

    public BaseViewHolder setTypeface(Typeface typeface0, int[] arr_v) {
    }

    public BaseViewHolder setVisible(int v, boolean z) {
        this.getView(v).setVisibility((z ? 0 : 4));
        return this;
    }
}

