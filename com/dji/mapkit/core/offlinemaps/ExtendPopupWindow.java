package com.dji.mapkit.core.offlinemaps;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View.OnKeyListener;
import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.PopupWindow.OnDismissListener;
import android.widget.PopupWindow;
import com.dji.mapkit.core.utils.ScreenUtils;
import java.util.List;

public class ExtendPopupWindow {
    public interface MenuItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PopupItem arg1);
    }

    private Context context;
    private View dtP;
    private PopupMenuExtendAdapter gVc;
    private boolean gVd;
    private MenuItemClickListener gVe;
    public PopupWindow gVf;
    private List items;

    public ExtendPopupWindow(Context context0, List list0, MenuItemClickListener extendPopupWindow$MenuItemClickListener0) {
    }

    public static int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1) {
        int[] arr_v = new int[2];
        int[] arr_v1 = new int[2];
        view0.getLocationOnScreen(arr_v1);
        int v = view0.getHeight();
        int v1 = ScreenUtils.Illlllllllllllllll(view0.getContext());
        int v2 = ScreenUtils.OO00000000(view0.getContext());
        view1.measure(0, 0);
        int v3 = view1.getMeasuredHeight();
        int v4 = view1.getMeasuredWidth();
        if(v1 - arr_v1[1] - v < v3) {
            arr_v[0] = v2 - v4;
            arr_v[1] = arr_v1[1] - v3;
            return arr_v;
        }
        arr_v[0] = v2 - v4;
        arr_v[1] = arr_v1[1] + v;
        return arr_v;
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExtendPopupWindow extendPopupWindow0) {
    }

    static MenuItemClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExtendPopupWindow extendPopupWindow0) {
    }

    public void aBi() {
    }

    public void dismiss() {
        if(this.isShowing()) {
            this.gVf.dismiss();
        }
    }

    private void init() {

        class com.dji.mapkit.core.offlinemaps.ExtendPopupWindow.1 implements AdapterView.OnItemClickListener {
            final ExtendPopupWindow gVg;

            com.dji.mapkit.core.offlinemaps.ExtendPopupWindow.1(ExtendPopupWindow extendPopupWindow0) {
            }

            @Override  // android.widget.AdapterView$OnItemClickListener
            public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
                if(ExtendPopupWindow.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gVg) != null) {
                    this.gVg.gVf.dismiss();
                    ExtendPopupWindow.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gVg).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((PopupItem)ExtendPopupWindow.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gVg).get(v)));
                }
            }
        }


        class com.dji.mapkit.core.offlinemaps.ExtendPopupWindow.2 implements View.OnKeyListener {
            final ExtendPopupWindow gVg;

            com.dji.mapkit.core.offlinemaps.ExtendPopupWindow.2(ExtendPopupWindow extendPopupWindow0) {
            }

            @Override  // android.view.View$OnKeyListener
            public boolean onKey(View view0, int v, KeyEvent keyEvent0) {
                if(v == 82 && (this.gVg.gVf.isShowing()) && keyEvent0.getAction() == 0) {
                    this.gVg.gVf.dismiss();
                    return true;
                }
                return false;
            }
        }


        class com.dji.mapkit.core.offlinemaps.ExtendPopupWindow.3 implements PopupWindow.OnDismissListener {
            final ExtendPopupWindow gVg;

            com.dji.mapkit.core.offlinemaps.ExtendPopupWindow.3() {
                ExtendPopupWindow.this = extendPopupWindow0;
                super();
            }

            @Override  // android.widget.PopupWindow$OnDismissListener
            public void onDismiss() {
            }
        }

    }

    public boolean isShowing() {
    }

    public void w(View view0) {
    }
}

