package dji.ui.internal.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.TextView;
import dji.common.flightcontroller.LEDsSettings.Builder;
import dji.common.flightcontroller.LEDsSettings;
import dji.ui.adapter.RecyclerAdapter.ChangeListener;
import dji.ui.adapter.RecyclerAdapter;
import dji.ui.base.ListViewWidget;
import dji.ui.base.OldFrameLayoutWidget;
import dji.ui.internal.DULParentChildrenViewAnimator.RootViewCallback;
import dji.ui.internal.RecyclerListView;
import dji.ui.model.CameraSettingModel.ItemInfo;
import dji.ui.model.CameraSettingModel.Product;
import dji.ui.model.FunctionType;
import dji.ui.model.ListItem.ItemProperty;
import dji.ui.model.ListItem.ItemType;
import dji.ui.model.ListItem;
import dji.ui.utils.CameraUtil;
import dji.ui.utils.ResUtil;
import java.util.List;

public abstract class DULCameraSettingListView extends OldFrameLayoutWidget implements ChangeListener {
    protected TextView giX;
    protected ItemProperty[] mBO;
    protected RecyclerListView mHn;
    protected View mHo;
    private Animation mtA;
    private Animation mtB;
    private Animation mtC;
    protected RecyclerAdapter mtw;
    private Animation mtz;
    protected RootViewCallback muR;

    public DULCameraSettingListView(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected void Illl(int v, int v1, int v2) {

        class dji.ui.internal.camera.DULCameraSettingListView.4 implements Runnable {
            final DULCameraSettingListView mHp;
            final int val$index;

            dji.ui.internal.camera.DULCameraSettingListView.4(DULCameraSettingListView dULCameraSettingListView0, int v) {
            }

            @Override
            public void run() {
            }
        }

    }

    protected void Illllllllll(String s, int v) {

        class dji.ui.internal.camera.DULCameraSettingListView.7 implements Runnable {
            final DULCameraSettingListView mHp;
            final int val$index;

            dji.ui.internal.camera.DULCameraSettingListView.7(int v) {
                DULCameraSettingListView.this = dULCameraSettingListView0;
                this.val$index = v;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.ui.adapter.RecyclerAdapter$ChangeListener
    public abstract void Illlllllllllllll(View arg1, int arg2);

    protected void Kkk(int v, boolean z) {

        class dji.ui.internal.camera.DULCameraSettingListView.2 implements Runnable {
            final DULCameraSettingListView mHp;
            final int val$index;

            dji.ui.internal.camera.DULCameraSettingListView.2(DULCameraSettingListView dULCameraSettingListView0, int v) {
            }

            @Override
            public void run() {
                this.mHp.mtw.notifyItemChanged(this.val$index);
            }
        }

    }

    protected Product UN(int v) {
        return CameraUtil.Il(v, this.keyIndex, this.lensIndex);
    }

    protected void UO(int v) {
    }

    protected void UP(int v) {
    }

    protected void Wwwwwwwwwwwww(boolean z, int v) {

        class dji.ui.internal.camera.DULCameraSettingListView.6 implements Runnable {
            final DULCameraSettingListView mHp;
            final int val$index;

            dji.ui.internal.camera.DULCameraSettingListView.6(int v) {
                DULCameraSettingListView.this = dULCameraSettingListView0;
                this.val$index = v;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, boolean z1) {
        if(v < 0) {
            return;
        }
        ListItem listItem0 = this.mtw.TZ(v);
        listItem0.setEnabled(((boolean)(((int)z))));
        listItem0.wF(((boolean)(((int)z) ^ 1)));
        listItem0.OO0(z1);
        this.post(new Runnable(v) {
            final DULCameraSettingListView mHp;
            final int val$index;

            @Override
            public void run() {
            }
        });
    }

    public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LEDsSettings lEDsSettings0) {
    }

    protected ItemProperty[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Product cameraSettingModel$Product0) {
        if(cameraSettingModel$Product0 != null && cameraSettingModel$Product0.getItemInfoList() != null) {
            ItemProperty[] arr_listItem$ItemProperty = new ItemProperty[cameraSettingModel$Product0.getItemInfoList().size()];
            List list0 = cameraSettingModel$Product0.getItemInfoList();
            for(int v = 0; v < list0.size(); ++v) {
                arr_listItem$ItemProperty[v] = new ItemProperty(ResUtil.Ca(((ItemInfo)list0.get(v)).getTitle()), ItemType.getType(((ItemInfo)list0.get(v)).getItemType()));
            }
            return arr_listItem$ItemProperty;
        }
        return null;
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType functionType0, Product cameraSettingModel$Product0) {
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType functionType0, Product cameraSettingModel$Product0, boolean z) {
    }

    protected Product Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Product cameraSettingModel$Product0) {
    }

    protected Product Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Product cameraSettingModel$Product0, boolean z) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Product cameraSettingModel$Product0, int v) {
    }

    protected void bBJ() {
    }

    private void dYc() {
    }

    protected abstract void dZZ();

    protected abstract void dZx();

    protected void dx(int v, int v1) {

        class dji.ui.internal.camera.DULCameraSettingListView.5 implements Runnable {
            final DULCameraSettingListView mHp;
            final int val$index;

            dji.ui.internal.camera.DULCameraSettingListView.5(int v) {
                DULCameraSettingListView.this = dULCameraSettingListView0;
                this.val$index = v;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    private void eaE() {

        class dji.ui.internal.camera.DULCameraSettingListView.1 implements RootViewCallback {
            final DULCameraSettingListView mHp;

            dji.ui.internal.camera.DULCameraSettingListView.1() {
                DULCameraSettingListView.this = dULCameraSettingListView0;
                super();
            }

            @Override  // dji.ui.internal.DULParentChildrenViewAnimator$RootViewCallback
            public void wj(boolean z) {
            }
        }

    }

    protected void eaF() {
    }

    protected void eaG() {
    }

    public void eaH() {
        View view0 = this.mHo;
        if(view0 != null) {
            if(((view0 instanceof ListViewWidget)) && (((ListViewWidget)view0).dYe())) {
                return;
            }
            this.mHo.startAnimation(this.mtC);
            this.giX.startAnimation(this.mtC);
            this.mHn.startAnimation(this.mtz);
            this.setRootViewIsShown(true);
            this.removeView(this.mHo);
            this.mHo = null;
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void onAttachedToWindow() {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void onDetachedFromWindow() {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void setKeyIndex(int v) {
    }

    public void setRootViewCallback(RootViewCallback dULParentChildrenViewAnimator$RootViewCallback0) {
        this.muR = dULParentChildrenViewAnimator$RootViewCallback0;
    }

    public void setRootViewIsShown(boolean z) {
    }

    public void setTitleTextView(TextView textView0) {
    }
}

