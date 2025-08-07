package com.dji.industry.pandora.uikit.dialog;

import android.content.Context;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.constraintlayout.widget.Guideline;
import java.util.List;
import java.util.Map;

public class FilterPopupWindow extends BasePopupWindow {
    public interface Callback {
        void onFilterItemChecked(FilterGroup arg1, FilterItem arg2);
    }

    public static class FilterGroup {
        private String aTq;
        private List cgA;
        private int cgy;
        private FilterItem cgz;
        private Context mContext;

        public FilterGroup(Context context0) {
        }

        public FilterItem QS() {
            return this.cgz;
        }

        public FilterGroup Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterItem filterPopupWindow$FilterItem0) {
        }

        public FilterGroup Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterItem filterPopupWindow$FilterItem0) {
        }

        public FilterGroup Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterItem filterPopupWindow$FilterItem0) {
        }

        public FilterGroup cX(String s) {
        }

        public FilterGroup fS(int v) {
            this.cgy = v;
            return this;
        }

        public FilterGroup fT(int v) {
        }

        public FilterGroup fU(int v) {
        }

        public FilterItem fV(int v) {
            for(Object object0: this.cgA) {
                FilterItem filterPopupWindow$FilterItem0 = (FilterItem)object0;
                if(filterPopupWindow$FilterItem0.getItemId() != v) {
                    continue;
                }
                return filterPopupWindow$FilterItem0;
            }
            return null;
        }

        public Context getContext() {
        }

        public int getGroupId() {
        }

        public String getGroupName() {
        }

        public List getItems() {
        }
    }

    public static class FilterItem {
        private String cgB;
        private int cgC;
        private Context mContext;

        public FilterItem(Context context0) {
        }

        public String QT() {
        }

        public FilterItem cY(String s) {
            this.cgB = s;
            return this;
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(object0 != null && this.getClass() == object0.getClass()) {
                if(this.cgC != ((FilterItem)object0).cgC) {
                    return false;
                }
                Context context0 = this.mContext;
                if(context0 != null) {
                    if(context0.equals(((FilterItem)object0).mContext)) {
                        goto label_11;
                    }
                    return false;
                }
                if(((FilterItem)object0).mContext != null) {
                    return false;
                }
            label_11:
                String s = this.cgB;
                String s1 = ((FilterItem)object0).cgB;
                return s != null ? s.equals(s1) : s1 == null;
            }
            return false;
        }

        public FilterItem fW(int v) {
            return this.cY(this.mContext.getResources().getString(v));
        }

        public FilterItem fX(int v) {
        }

        public Context getContext() {
            return this.mContext;
        }

        public int getItemId() {
        }

        @Override
        public int hashCode() {
        }
    }

    private ImageView cgr;
    private Guideline cgs;
    private List cgt;
    private SparseArray cgu;
    private SparseArray cgv;
    private Map cgw;
    private Callback cgx;
    private LinearLayout iy;

    public FilterPopupWindow(Context context0, Callback filterPopupWindow$Callback0) {
    }

    public void Kkkkkk(List list0) {
        this.cgt = list0;
        this.QR();
    }

    public void OO00(float f) {
    }

    public List QQ() {
    }

    private void QR() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadioGroup radioGroup0, int v) {
        Callback filterPopupWindow$Callback0 = this.cgx;
        if(filterPopupWindow$Callback0 != null) {
            filterPopupWindow$Callback0.onFilterItemChecked(((FilterGroup)this.cgu.get(radioGroup0.getId())), ((FilterItem)this.cgv.get(v)));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterGroup filterPopupWindow$FilterGroup0, ViewGroup viewGroup0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterGroup filterPopupWindow$FilterGroup0, RadioGroup radioGroup0) {
    }

    public static void lambda$Aa-JWAC6KYxLi0PU1mYWtmbIU6Q(FilterPopupWindow filterPopupWindow0, RadioGroup radioGroup0, int v) {
    }
}

