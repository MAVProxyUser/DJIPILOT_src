package dji.thirdparty.spinnerwheel;

import android.view.View;
import android.widget.LinearLayout;
import java.util.List;

public class WheelRecycler {
    private static final String LOG_TAG;
    private List emptyItems;
    private List items;
    private AbstractWheel wheel;

    static {
        WheelRecycler.LOG_TAG = WheelRecycler.class.getName();
    }

    public WheelRecycler(AbstractWheel abstractWheel0) {
    }

    private List addView(View view0, List list0) {
    }

    public void clearAll() {
        List list0 = this.items;
        if(list0 != null) {
            list0.clear();
        }
        List list1 = this.emptyItems;
        if(list1 != null) {
            list1.clear();
        }
    }

    private View getCachedView(List list0) {
    }

    public View getEmptyItem() {
        return this.getCachedView(this.emptyItems);
    }

    public View getItem() {
    }

    public int recycleItems(LinearLayout linearLayout0, int v, ItemsRange itemsRange0) {
    }

    private void recycleView(View view0, int v) {
        int v1 = this.wheel.getViewAdapter().getItemsCount();
        if((v < 0 || v >= v1) && !this.wheel.isCyclic()) {
            this.emptyItems = this.addView(view0, this.emptyItems);
            return;
        }
        while(v < 0) {
            v += v1;
        }
        int v2 = v % v1;
        this.items = this.addView(view0, this.items);
    }
}

