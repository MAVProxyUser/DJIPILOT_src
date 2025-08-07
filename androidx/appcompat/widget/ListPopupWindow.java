package androidx.appcompat.widget;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AbsListView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow.OnDismissListener;
import android.widget.PopupWindow;
import androidx.appcompat.R.attr;
import androidx.appcompat.view.menu.ShowableListMenu;
import java.lang.reflect.Method;

public class ListPopupWindow implements ShowableListMenu {
    class ListSelectorHider implements Runnable {
        final ListPopupWindow pL;

        ListSelectorHider(ListPopupWindow listPopupWindow0) {
        }

        @Override
        public void run() {
            this.pL.clearListSelection();
        }
    }

    class PopupDataSetObserver extends DataSetObserver {
        final ListPopupWindow pL;

        @Override  // android.database.DataSetObserver
        public void onChanged() {
        }

        @Override  // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.dismiss();
        }
    }

    class PopupScrollListener implements AbsListView.OnScrollListener {
        final ListPopupWindow pL;

        PopupScrollListener(ListPopupWindow listPopupWindow0) {
        }

        @Override  // android.widget.AbsListView$OnScrollListener
        public void onScroll(AbsListView absListView0, int v, int v1, int v2) {
        }

        @Override  // android.widget.AbsListView$OnScrollListener
        public void onScrollStateChanged(AbsListView absListView0, int v) {
        }
    }

    class PopupTouchInterceptor implements View.OnTouchListener {
        final ListPopupWindow pL;

        PopupTouchInterceptor(ListPopupWindow listPopupWindow0) {
        }

        @Override  // android.view.View$OnTouchListener
        public boolean onTouch(View view0, MotionEvent motionEvent0) {
        }
    }

    class ResizePopupRunnable implements Runnable {
        final ListPopupWindow pL;

        ResizePopupRunnable(ListPopupWindow listPopupWindow0) {
        }

        @Override
        public void run() {
        }
    }

    private static final boolean DEBUG;
    public static final int INPUT_METHOD_FROM_FOCUSABLE;
    public static final int INPUT_METHOD_NEEDED;
    public static final int INPUT_METHOD_NOT_NEEDED;
    public static final int MATCH_PARENT;
    private ListAdapter O00000;
    public static final int POSITION_PROMPT_ABOVE;
    public static final int POSITION_PROMPT_BELOW;
    private static final String TAG;
    public static final int WRAP_CONTENT;
    private int hT;
    private Rect jj;
    private Context mContext;
    final Handler mHandler;
    private final Rect mTempRect;
    private boolean mZ;
    private int nr;
    private View pA;
    private Drawable pB;
    private AdapterView.OnItemClickListener pC;
    private AdapterView.OnItemSelectedListener pD;
    final ResizePopupRunnable pE;
    private final PopupTouchInterceptor pF;
    private final PopupScrollListener pG;
    private final ListSelectorHider pH;
    private Runnable pI;
    private boolean pJ;
    PopupWindow pK;
    static final int pf;
    private static Method pg;
    private static Method ph;
    private static Method pi;
    DropDownListView pj;
    private int pl;
    private int pm;
    private int pn;
    private int po;
    private boolean pp;
    private boolean pq;
    private boolean pr;
    private boolean ps;
    private boolean pu;
    int pv;
    private View px;
    private int py;
    private DataSetObserver pz;

    static {
        try {
            ListPopupWindow.pg = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
        }
        catch(NoSuchMethodException unused_ex) {
            Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
        }
        try {
            ListPopupWindow.ph = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
        }
        catch(NoSuchMethodException unused_ex) {
            Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
        }
        try {
            ListPopupWindow.pi = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
        }
        catch(NoSuchMethodException unused_ex) {
            Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
        }
    }

    public ListPopupWindow(Context context0) {
        this(context0, null, attr.listPopupWindowStyle);
    }

    public ListPopupWindow(Context context0, AttributeSet attributeSet0) {
    }

    public ListPopupWindow(Context context0, AttributeSet attributeSet0, int v) {
    }

    public ListPopupWindow(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private static boolean Illllllllllllllllll(int v) {
    }

    void Illlllllllllllllllll(int v) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(boolean z) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(boolean z) {
    }

    public boolean N() {
    }

    private void O() {
    }

    private int P() {

        class androidx.appcompat.widget.ListPopupWindow.2 implements Runnable {
            final ListPopupWindow pL;

            androidx.appcompat.widget.ListPopupWindow.2(ListPopupWindow listPopupWindow0) {
            }

            @Override
            public void run() {
            }
        }


        class androidx.appcompat.widget.ListPopupWindow.3 implements AdapterView.OnItemSelectedListener {
            final ListPopupWindow pL;

            androidx.appcompat.widget.ListPopupWindow.3(ListPopupWindow listPopupWindow0) {
            }

            @Override  // android.widget.AdapterView$OnItemSelectedListener
            public void onItemSelected(AdapterView adapterView0, View view0, int v, long v1) {
            }

            @Override  // android.widget.AdapterView$OnItemSelectedListener
            public void onNothingSelected(AdapterView adapterView0) {
            }
        }

    }

    public void Www(boolean z) {
    }

    DropDownListView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
    }

    public void clearListSelection() {
    }

    public View.OnTouchListener createDragToOpenListener(View view0) {

        class androidx.appcompat.widget.ListPopupWindow.1 extends ForwardingListener {
            final ListPopupWindow pL;

            androidx.appcompat.widget.ListPopupWindow.1(ListPopupWindow listPopupWindow0, View view0) {
            }

            public ListPopupWindow Q() {
                return this.pL;
            }

            @Override  // androidx.appcompat.widget.ForwardingListener
            public ShowableListMenu Sssssssssss() {
            }
        }

    }

    @Override  // androidx.appcompat.view.menu.ShowableListMenu
    public void dismiss() {
    }

    public View getAnchorView() {
    }

    public int getAnimationStyle() {
    }

    public Drawable getBackground() {
    }

    public int getHeight() {
    }

    public int getHorizontalOffset() {
    }

    public int getInputMethodMode() {
        return this.pK.getInputMethodMode();
    }

    @Override  // androidx.appcompat.view.menu.ShowableListMenu
    public ListView getListView() {
    }

    private int getMaxAvailableHeight(View view0, int v, boolean z) {
    }

    public int getPromptPosition() {
    }

    public Object getSelectedItem() {
    }

    public long getSelectedItemId() {
        return this.isShowing() ? this.pj.getSelectedItemId() : 0x8000000000000000L;
    }

    public int getSelectedItemPosition() {
    }

    public View getSelectedView() {
    }

    public int getSoftInputMode() {
    }

    public int getVerticalOffset() {
        return this.pp ? this.pn : 0;
    }

    public int getWidth() {
    }

    public boolean isInputMethodNotNeeded() {
    }

    public boolean isModal() {
    }

    @Override  // androidx.appcompat.view.menu.ShowableListMenu
    public boolean isShowing() {
    }

    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
    }

    public boolean onKeyPreIme(int v, KeyEvent keyEvent0) {
    }

    public boolean onKeyUp(int v, KeyEvent keyEvent0) {
    }

    public boolean performItemClick(int v) {
    }

    public void postShow() {
    }

    public void setAdapter(ListAdapter listAdapter0) {
    }

    public void setAnchorView(View view0) {
        this.pA = view0;
    }

    public void setAnimationStyle(int v) {
        this.pK.setAnimationStyle(v);
    }

    public void setBackgroundDrawable(Drawable drawable0) {
    }

    public void setContentWidth(int v) {
    }

    public void setDropDownGravity(int v) {
    }

    public void setEpicenterBounds(Rect rect0) {
    }

    public void setHeight(int v) {
    }

    public void setHorizontalOffset(int v) {
    }

    public void setInputMethodMode(int v) {
        this.pK.setInputMethodMode(v);
    }

    public void setListSelector(Drawable drawable0) {
        this.pB = drawable0;
    }

    public void setModal(boolean z) {
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener popupWindow$OnDismissListener0) {
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener adapterView$OnItemClickListener0) {
    }

    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener adapterView$OnItemSelectedListener0) {
    }

    public void setOverlapAnchor(boolean z) {
        this.pr = true;
        this.mZ = z;
    }

    public void setPromptPosition(int v) {
    }

    public void setPromptView(View view0) {
    }

    public void setSelection(int v) {
    }

    public void setSoftInputMode(int v) {
    }

    public void setVerticalOffset(int v) {
    }

    public void setWidth(int v) {
    }

    public void setWindowLayoutType(int v) {
    }

    @Override  // androidx.appcompat.view.menu.ShowableListMenu
    public void show() {
    }
}

