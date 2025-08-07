package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import com.dji.industry.pandora.uikit.dialog.BasePopupWindow;

public class CommonListPopupWindow extends BasePopupWindow {
    public interface ItemSelectListener {
        void onItemSelect(int arg1);
    }

    class PopupListAdapter extends BaseAdapter {
        private int[] fsf;
        final CommonListPopupWindow fsg;

        public PopupListAdapter(CommonListPopupWindow commonListPopupWindow0, int[] arr_v) {
        }

        @Override  // android.widget.Adapter
        public int getCount() {
        }

        @Override  // android.widget.Adapter
        public Object getItem(int v) {
        }

        @Override  // android.widget.Adapter
        public long getItemId(int v) {
        }

        @Override  // android.widget.Adapter
        public View getView(int v, View view0, ViewGroup viewGroup0) {
        }
    }

    class PopupListViewHolder {
        final CommonListPopupWindow fsg;
        public ImageView mImageView;

        PopupListViewHolder(CommonListPopupWindow commonListPopupWindow0) {
        }
    }

    private ListView Illlllllll;
    private ItemSelectListener fsc;
    private PopupListAdapter fsd;
    private int fse;

    public CommonListPopupWindow(Context context0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdapterView adapterView0, View view0, int v, long v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ItemSelectListener commonListPopupWindow$ItemSelectListener0) {
        this.fsc = commonListPopupWindow$ItemSelectListener0;
    }

    public static void lambda$H05DmFvvI8rH4lZEsrzUsh39tjQ(CommonListPopupWindow commonListPopupWindow0, AdapterView adapterView0, View view0, int v, long v1) {
        commonListPopupWindow0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(adapterView0, view0, v, v1);
    }
}

