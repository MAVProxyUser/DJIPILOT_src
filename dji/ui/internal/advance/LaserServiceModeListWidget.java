package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.LaserServiceMode;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.ui.R.string;
import dji.ui.adapter.RecyclerAdapter;
import dji.ui.base.ListViewWidget;
import dji.ui.model.ListItem.ItemType;
import dji.ui.model.ListItem;

public class LaserServiceModeListWidget extends ListViewWidget {
    private int[] mBr;
    protected String[] mBs;
    private DJIKey mBt;
    private LaserServiceMode mBu;
    private static final int[] mBv;
    private static final int[] mBw;
    private int mtx;

    static {
    }

    public LaserServiceModeListWidget(Context context0) {
        this(context0, null);
    }

    public LaserServiceModeListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public LaserServiceModeListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {

        class dji.ui.internal.advance.LaserServiceModeListWidget.1 implements SetCallback {
            final LaserServiceMode mBx;
            final LaserServiceModeListWidget mBy;

            dji.ui.internal.advance.LaserServiceModeListWidget.1(LaserServiceMode laserServiceMode0) {
                LaserServiceModeListWidget.this = laserServiceModeListWidget0;
                this.mBx = laserServiceMode0;
                super();
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {

                class dji.ui.internal.advance.LaserServiceModeListWidget.1.1 implements Runnable {
                    final dji.ui.internal.advance.LaserServiceModeListWidget.1 mBz;

                    dji.ui.internal.advance.LaserServiceModeListWidget.1.1() {
                        dji.ui.internal.advance.LaserServiceModeListWidget.1.this = laserServiceModeListWidget$10;
                        super();
                    }

                    @Override
                    public void run() {
                        LaserServiceModeListWidget.this.dZw();
                    }
                }

            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.ui.base.ListViewWidget
    public void Kkkkkkkkk(int[] arr_v) {
        if(arr_v == null) {
            return;
        }
        if(this.mtp == null) {
            return;
        }
        this.mtw = new RecyclerAdapter(this);
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            ListItem listItem0 = new ListItem();
            listItem0.mLe = v1;
            if(listItem0.mLe < this.mtp.length) {
                listItem0.setTitle(this.mtp[listItem0.mLe]);
            }
            String[] arr_s = this.mBs;
            if(listItem0.mLe < arr_s.length) {
                listItem0.BV(arr_s[listItem0.mLe]);
            }
            listItem0.mLo = ItemType.TEXT_CAPTION_TYPE;
            this.mtw.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(listItem0);
        }
        this.mtv.setAdapter(this.mtw);
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
        if(textView0 != null) {
            textView0.setText(string.camera_laser_module);
        }
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(dJIKey0.equals(this.mBt)) {
            this.dZw();
        }
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LaserServiceModeListWidget laserServiceModeListWidget0, int v) {
        laserServiceModeListWidget0.mtx = v;
        return v;
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    static int[] access$100() {
        return LaserServiceModeListWidget.mBv;
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void dZw() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

