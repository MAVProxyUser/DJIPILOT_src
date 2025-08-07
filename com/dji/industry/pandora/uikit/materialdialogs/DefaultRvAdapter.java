package com.dji.industry.pandora.uikit.materialdialogs;

import android.content.Context;
import android.os.Build.VERSION;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.dji.industry.pandora.uikit.materialdialogs.internal.MDTintHelper;
import com.dji.industry.pandora.uikit.materialdialogs.util.DialogUtils;

class DefaultRvAdapter extends Adapter {
    static class DefaultVH extends ViewHolder implements View.OnClickListener, View.OnLongClickListener {
        final TextView bMm;
        final CompoundButton ciC;
        final DefaultRvAdapter ciD;

        DefaultVH(View view0, DefaultRvAdapter defaultRvAdapter0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }

        @Override  // android.view.View$OnLongClickListener
        public boolean onLongClick(View view0) {
        }
    }

    interface InternalListCallback {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog arg1, View arg2, int arg3, CharSequence arg4, boolean arg5);
    }

    private InternalListCallback ciA;
    private final MaterialDialog ciy;
    private final GravityEnum ciz;
    private final int layout;

    DefaultRvAdapter(MaterialDialog materialDialog0, int v) {
    }

    private boolean O000(Context context0) {
    }

    private void Wwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    public DefaultVH Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    static InternalListCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultRvAdapter defaultRvAdapter0) {
    }

    static MaterialDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultRvAdapter defaultRvAdapter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultVH defaultRvAdapter$DefaultVH0, int v) {
        View view0 = defaultRvAdapter$DefaultVH0.itemView;
        int v1 = DialogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v), this.ciy.ciK.cjL);
        int v2 = v1 ? DialogUtils.Wwwwwwwwwww(this.ciy.ciK.cjZ, 0.4f) : this.ciy.ciK.cjZ;
        defaultRvAdapter$DefaultVH0.itemView.setEnabled(((boolean)(v1 ^ 1)));
        switch(com.dji.industry.pandora.uikit.materialdialogs.DefaultRvAdapter.1.ciB[this.ciy.ciW.ordinal()]) {
            case 1: {
                RadioButton radioButton0 = (RadioButton)defaultRvAdapter$DefaultVH0.ciC;
                boolean z = this.ciy.ciK.cjJ == v;
                if(this.ciy.ciK.cjt == null) {
                    MDTintHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(radioButton0, this.ciy.ciK.cjs);
                }
                else {
                    MDTintHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(radioButton0, this.ciy.ciK.cjt);
                }
                radioButton0.setChecked(z);
                radioButton0.setEnabled(((boolean)(v1 ^ 1)));
                break;
            }
            case 2: {
                CheckBox checkBox0 = (CheckBox)defaultRvAdapter$DefaultVH0.ciC;
                boolean z1 = this.ciy.ciX.contains(Integer.valueOf(v));
                if(this.ciy.ciK.cjt == null) {
                    MDTintHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(checkBox0, this.ciy.ciK.cjs);
                }
                else {
                    MDTintHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(checkBox0, this.ciy.ciK.cjt);
                }
                checkBox0.setChecked(z1);
                checkBox0.setEnabled(((boolean)(v1 ^ 1)));
            }
        }
        CharSequence charSequence0 = (CharSequence)this.ciy.ciK.items.get(v);
        defaultRvAdapter$DefaultVH0.bMm.setText(charSequence0);
        defaultRvAdapter$DefaultVH0.bMm.setTextColor(v2);
        this.ciy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(defaultRvAdapter$DefaultVH0.bMm, this.ciy.ciK.cjN);
        this.Wwwwwwwwwwww(((ViewGroup)view0));
        if(this.ciy.ciK.ckn != null) {
            if(v < this.ciy.ciK.ckn.length) {
                view0.setId(this.ciy.ciK.ckn[v]);
            }
            else {
                view0.setId(-1);
            }
        }
        if(Build.VERSION.SDK_INT >= 21 && ((ViewGroup)view0).getChildCount() == 2) {
            if((((ViewGroup)view0).getChildAt(0) instanceof CompoundButton)) {
                ((ViewGroup)view0).getChildAt(0).setBackground(null);
                return;
            }
            if((((ViewGroup)view0).getChildAt(1) instanceof CompoundButton)) {
                ((ViewGroup)view0).getChildAt(1).setBackground(null);
            }
        }
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InternalListCallback defaultRvAdapter$InternalListCallback0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemCount() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
    }

    class com.dji.industry.pandora.uikit.materialdialogs.DefaultRvAdapter.1 {
        static final int[] ciB;

        static {
        }
    }

}

