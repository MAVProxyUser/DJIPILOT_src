package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.OnItemTouchListener;
import androidx.recyclerview.widget.RecyclerView;
import dji.common.error.DJIError;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.ui.R.string;
import dji.ui.adapter.RecyclerAdapter.OnSeekBarChangeListener;
import dji.ui.base.ListViewWidget;
import dji.ui.internal.DULSeekBar;
import dji.ui.internal.RecyclerListView;
import dji.ui.model.ListItem.ItemProperty;
import dji.ui.model.ListItem;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ThermalMsxOffsetListWidget extends ListViewWidget implements OnSeekBarChangeListener {
    private DJIKey ftH;
    private DJIKey ftI;
    private int ftO;
    private int ftP;
    private List ftZ;
    private List fua;
    private boolean fub;
    private boolean fuc;
    private static int mDU;
    private static int mDV;
    private static int mDW;
    private static int[] mDX;
    private ListItem mDY;
    private ListItem mDZ;
    private boolean mEa;
    private boolean mEb;
    static ItemProperty[] mzn;

    static {
    }

    public ThermalMsxOffsetListWidget(Context context0) {
    }

    public ThermalMsxOffsetListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ThermalMsxOffsetListWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.ftO = 0;
        this.ftP = 0;
        this.ftZ = new CopyOnWriteArrayList();
        this.fua = new CopyOnWriteArrayList();
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
    }

    private void Ssssssssss(Integer integer0) {
    }

    private void Sssssssssss(Integer integer0) {
    }

    private void UJ(int v) {
    }

    private void UK(int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
        super.Wwwwwwwwww(textView0);
        if(textView0 != null) {
            textView0.setText(this.getResources().getString(string.thermal_camera_msx_offset));
        }
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMsxOffsetListWidget thermalMsxOffsetListWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMsxOffsetListWidget thermalMsxOffsetListWidget0) {
        thermalMsxOffsetListWidget0.dZK();
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMsxOffsetListWidget thermalMsxOffsetListWidget0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar dULSeekBar0, int v, int v1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMsxOffsetListWidget thermalMsxOffsetListWidget0) {
    }

    static RecyclerListView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMsxOffsetListWidget thermalMsxOffsetListWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMsxOffsetListWidget thermalMsxOffsetListWidget0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMsxOffsetListWidget thermalMsxOffsetListWidget0, boolean z) {
        thermalMsxOffsetListWidget0.fuc = z;
        return z;
    }

    @Override  // dji.ui.adapter.RecyclerAdapter$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar dULSeekBar0, int v, int v1) {
    }

    static RecyclerListView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMsxOffsetListWidget thermalMsxOffsetListWidget0) {
        return thermalMsxOffsetListWidget0.mtv;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMsxOffsetListWidget thermalMsxOffsetListWidget0, int v) {
    }

    @Override  // dji.ui.adapter.RecyclerAdapter$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar dULSeekBar0, int v, int v1) {
    }

    @Override  // dji.ui.adapter.RecyclerAdapter$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar dULSeekBar0, int v, boolean z, int v1) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.ftH = CameraKey.create("DualFeedHorizontalAlignmentOffset", this.keyIndex);
        this.ftI = CameraKey.create("DualFeedVerticalAlignmentOffset", this.keyIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.ftH);
        this.Wwwwwwwwwwwwwwwwwww(this.ftI);
    }

    private void bBJ() {

        class dji.ui.internal.advance.ThermalMsxOffsetListWidget.1 implements OnItemTouchListener {
            final ThermalMsxOffsetListWidget mEc;

            dji.ui.internal.advance.ThermalMsxOffsetListWidget.1(ThermalMsxOffsetListWidget thermalMsxOffsetListWidget0) {
            }

            @Override  // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
            public boolean onInterceptTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
            }

            @Override  // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
            public void onRequestDisallowInterceptTouchEvent(boolean z) {
            }

            @Override  // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
            public void onTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
            }
        }

    }

    private void dZI() {
    }

    private void dZJ() {

        class dji.ui.internal.advance.ThermalMsxOffsetListWidget.2 implements SetCallback {
            final ThermalMsxOffsetListWidget mEc;

            dji.ui.internal.advance.ThermalMsxOffsetListWidget.2() {
                ThermalMsxOffsetListWidget.this = thermalMsxOffsetListWidget0;
                super();
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
                DJILog.e("DULFrameLayout", dJIError0.getDescription(), new Object[0]);
                ThermalMsxOffsetListWidget.this.fub = false;
                int v = -ThermalMsxOffsetListWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMsxOffsetListWidget.this);
                ThermalMsxOffsetListWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMsxOffsetListWidget.this, v);
                ThermalMsxOffsetListWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMsxOffsetListWidget.this);
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                ThermalMsxOffsetListWidget.this.fub = false;
                ThermalMsxOffsetListWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMsxOffsetListWidget.this);
            }
        }

    }

    private void dZK() {

        class dji.ui.internal.advance.ThermalMsxOffsetListWidget.3 implements SetCallback {
            final ThermalMsxOffsetListWidget mEc;

            dji.ui.internal.advance.ThermalMsxOffsetListWidget.3(ThermalMsxOffsetListWidget thermalMsxOffsetListWidget0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

