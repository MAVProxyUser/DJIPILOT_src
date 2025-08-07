package com.dji.industry.pilot.diagnostic.hms.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;
import androidx.recyclerview.widget.RecyclerView;
import com.dji.industry.pilot.diagnostic.hms.adapter.ExceptionRecordFilterAdapter.OnItemClickListener;
import com.dji.industry.pilot.diagnostic.hms.adapter.ExceptionRecordFilterAdapter;
import com.dji.industry.pilot.diagnostic.hms.model.ExceptionRecord;
import com.dji.industry.pilot.diagnostic.hms.model.HmsModule;
import com.dji.industry.pilot.diagnostic.hms.model.HmsModuleFilter;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.Disposable;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class HmsRealTimeExceptionFilterView extends ConstraintLayout implements View.OnClickListener, OnItemClickListener {
    public interface OnFilterChangedListener {
        void OO00000000(List arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Calendar arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsModuleFilter arg1);
    }

    private Disposable csu;
    private boolean ddk;
    private List deh;
    private HmsModule dej;
    protected final List den;
    private static final int dfB;
    public static final int dfC;
    private ExceptionRecordFilterAdapter dfD;
    private GridLayoutManager dfE;
    protected OnFilterChangedListener dfF;
    View mLevelFilterSerious;
    View mLevelFilterTips;
    View mLevelFilterWarning;
    RecyclerView mRecyclerView;

    public HmsRealTimeExceptionFilterView(Context context0) {
    }

    public HmsRealTimeExceptionFilterView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public HmsRealTimeExceptionFilterView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwww(int[] arr_v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, SingleEmitter singleEmitter0) throws Exception {
        HashMap hashMap0 = new HashMap();
        if((this.deh == null || (this.deh.isEmpty()) || (list0.isEmpty())) && !singleEmitter0.isDisposed()) {
            singleEmitter0.onSuccess(hashMap0);
        }
        int v = list0.size();
        for(Object object0: this.deh) {
            HmsModuleFilter hmsModuleFilter0 = (HmsModuleFilter)object0;
            if(hmsModuleFilter0.alq() == -1) {
                hashMap0.put(hmsModuleFilter0, Integer.valueOf(v));
                continue;
            }
            int v1 = 0;
            Iterator iterator1 = list0.iterator();
            while(iterator1.hasNext()) {
                Object object1 = iterator1.next();
                ExceptionRecord exceptionRecord0 = (ExceptionRecord)object1;
                if(exceptionRecord0.alq() != hmsModuleFilter0.alq() || hmsModuleFilter0.getComponentIndex() != -1 && exceptionRecord0.getComponentIndex() != hmsModuleFilter0.getComponentIndex()) {
                    continue;
                }
                ++v1;
                iterator1.remove();
            }
            hashMap0.put(hmsModuleFilter0, Integer.valueOf(v1));
        }
        if(!singleEmitter0.isDisposed()) {
            singleEmitter0.onSuccess(hashMap0);
        }
    }

    static GridLayoutManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsRealTimeExceptionFilterView hmsRealTimeExceptionFilterView0) {
        return hmsRealTimeExceptionFilterView0.dfE;
    }

    protected int getLayoutId() {
    }

    public static void lambda$vpPYj-Zd3C9CwPpoReibINqBsz8(HmsRealTimeExceptionFilterView hmsRealTimeExceptionFilterView0, List list0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$x0nw7EUSJsSlvOsGpAS3VSxLcC4(HmsRealTimeExceptionFilterView hmsRealTimeExceptionFilterView0, HashMap hashMap0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {

        class com.dji.industry.pilot.diagnostic.hms.widget.HmsRealTimeExceptionFilterView.1 extends ItemDecoration {
            final HmsRealTimeExceptionFilterView dfG;
            int yQ;

            com.dji.industry.pilot.diagnostic.hms.widget.HmsRealTimeExceptionFilterView.1(HmsRealTimeExceptionFilterView hmsRealTimeExceptionFilterView0) {
            }

            @Override  // androidx.recyclerview.widget.RecyclerView$ItemDecoration
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, View view0, RecyclerView recyclerView0, State recyclerView$State0) {
            }
        }

    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.adapter.ExceptionRecordFilterAdapter$OnItemClickListener
    public void onItemClick(int v) {
        ExceptionRecordFilterAdapter exceptionRecordFilterAdapter0 = this.dfD;
        if(exceptionRecordFilterAdapter0 != null && this.dfF != null) {
            HmsModuleFilter hmsModuleFilter0 = exceptionRecordFilterAdapter0.lp(v);
            OnFilterChangedListener hmsRealTimeExceptionFilterView$OnFilterChangedListener0 = this.dfF;
            if(hmsModuleFilter0 == null || hmsModuleFilter0.alq() == -1) {
                hmsModuleFilter0 = null;
            }
            hmsRealTimeExceptionFilterView$OnFilterChangedListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hmsModuleFilter0);
        }
    }

    public void setEnableDataCount(boolean z) {
        this.ddk = z;
        ExceptionRecordFilterAdapter exceptionRecordFilterAdapter0 = this.dfD;
        if(exceptionRecordFilterAdapter0 != null) {
            exceptionRecordFilterAdapter0.setEnableDataCount(z);
        }
    }

    public void setFilters(List list0) {
    }

    public void setLevelsFilter(List list0) {
    }

    public void setOnFilterChangedListener(OnFilterChangedListener hmsRealTimeExceptionFilterView$OnFilterChangedListener0) {
        this.dfF = hmsRealTimeExceptionFilterView$OnFilterChangedListener0;
    }

    public void setSelectedFilter(HmsModule hmsModule0) {
    }

    public void setSourceData(List list0) {
    }
}

