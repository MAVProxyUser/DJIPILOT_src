package com.codekidlabs.storagechooser.adapters;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.BaseAdapter;
import android.widget.ProgressBar;
import com.codekidlabs.storagechooser.Content;
import com.codekidlabs.storagechooser.animators.MemorybarAnimation;
import com.codekidlabs.storagechooser.exceptions.MemoryNotAccessibleException;
import com.codekidlabs.storagechooser.utils.MemoryUtil;
import java.util.List;

public class StorageChooserListAdapter extends BaseAdapter {
    private int[] bDk;
    private List bDo;
    private String bDr;
    private boolean bDs;
    private static int bDt;
    private boolean bDu;
    private boolean bDv;
    private ProgressBar bDw;
    private float bDx;
    private Content bDy;
    private Context mContext;

    public StorageChooserListAdapter(List list0, Context context0, boolean z, boolean z1, int[] arr_v, float f, String s, boolean z2, Content content0) {
    }

    private int E(String s) throws MemoryNotAccessibleException {
        MemoryUtil memoryUtil0 = new MemoryUtil();
        long v = memoryUtil0.aa(s);
        long v1 = memoryUtil0.ab(s);
        if(v1 > 0L) {
            return (int)(100L - v * 100L / v1);
        }
        throw new MemoryNotAccessibleException("Cannot compute memory for " + s);
    }

    private long F(String s) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpannableStringBuilder spannableStringBuilder0) {
    }

    private void eo(int v) {
        MemorybarAnimation memorybarAnimation0 = new MemorybarAnimation(this.bDw, 0, StorageChooserListAdapter.bDt);
        memorybarAnimation0.setDuration(500L);
        memorybarAnimation0.setInterpolator(new AccelerateDecelerateInterpolator());
        if(v > 0) {
            memorybarAnimation0.setStartOffset(300L);
        }
        this.bDw.startAnimation(memorybarAnimation0);
    }

    @Override  // android.widget.Adapter
    public int getCount() {
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
        return this.bDo.get(v);
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
        return (long)v;
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
    }
}

