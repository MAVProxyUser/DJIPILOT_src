package dji.ui.panel;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import dji.common.camera.CameraUtils;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.thirdparty.rx.functions.Action1;
import dji.ui.R.id;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.internal.DULParentChildrenViewAnimator.RootViewCallback;
import dji.ui.internal.DULParentChildrenViewAnimator;
import dji.ui.internal.DULTabBarView.OnStageChangeCallback;
import dji.ui.internal.DULTabBarView;
import dji.ui.internal.Events.CameraSettingAdvancedPanelControlEvent;
import dji.ui.internal.camera.DULCameraSettingListView;
import dji.ui.model.base.BaseWidgetAppearances;

public class CameraSettingAdvancedPanel extends DULFrameLayoutWidget implements RootViewCallback {
    private FlatCameraMode flatCameraMode;
    private CameraMode jFg;
    private DJIKey mAU;
    private AttributeSet mQA;
    private CameraType mQB;
    private CameraType mQC;
    protected DULCameraSettingListView mQD;
    protected DULCameraSettingListView mQE;
    protected DULCameraSettingListView mQF;
    private boolean mQG;
    private static final int mQp;
    private int mQq;
    private int mQr;
    private DJIKey mQs;
    private DULParentChildrenViewAnimator mQt;
    private DULTabBarView mQu;
    private BaseWidgetAppearances mQv;
    private ImageView mQw;
    private TextView mQx;
    private FrameLayout mQy;
    private int mQz;
    private DJIKey mxX;

    public CameraSettingAdvancedPanel(Context context0) {
        this(context0, null, 0);
    }

    public CameraSettingAdvancedPanel(Context context0, AttributeSet attributeSet0) {
    }

    public CameraSettingAdvancedPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void EC() {
    }

    private void Vk(int v) {
        this.mQt.setDisplayedChild(v);
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(dJIKey0.equals(this.mAU)) {
            if(this.mQu.getCurrentTabIndex() != (this.jFg == CameraMode.SHOOT_PHOTO || this.jFg != CameraMode.RECORD_VIDEO ? 0 : 1)) {
                this.eaH();
            }
            this.ebY();
            return;
        }
        if(dJIKey0.equals(this.mxX)) {
            if(this.mQB != this.mQC) {
                this.mQv = null;
                this.initView(this.getContext(), this.mQA, this.mQz);
            }
            this.mQB = this.mQC;
            return;
        }
        if(dJIKey0.equals(this.mQs)) {
            this.ebX();
        }
    }

    static CameraMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanel cameraSettingAdvancedPanel0) {
    }

    static DULTabBarView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanel cameraSettingAdvancedPanel0) {
    }

    static FlatCameraMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanel cameraSettingAdvancedPanel0) {
        return cameraSettingAdvancedPanel0.flatCameraMode;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanel cameraSettingAdvancedPanel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0, int v) {
    }

    static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanel cameraSettingAdvancedPanel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanel cameraSettingAdvancedPanel0, int v) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mAU = CameraKey.create("Mode", this.keyIndex);
        this.mQs = CameraKey.create("FlatCameraMode", this.keyIndex);
        this.mxX = CameraKey.create("CameraType", (this.keyIndex == 2 ? 0 : this.keyIndex));
        this.ebV();
        this.Wwwwwwwwwwwwwwwwwww(this.mAU);
        this.Wwwwwwwwwwwwwwwwwww(this.mQs);
        this.Wwwwwwwwwwwwwwwwwww(this.mxX);
    }

    private boolean bdF() {
        return KeyManager.getInstance() == null ? false : CameraUtils.isPayloadCamera(((CameraType)KeyManager.getInstance().getValue(this.getCameraIndexKey())));
    }

    private boolean bdb() {
    }

    protected void eaH() {
    }

    private void ebT() {
        this.mQu = (DULTabBarView)this.findViewById(id.camera_advsetting_tab);
        ImageView imageView0 = (ImageView)this.findViewById(id.camera_tab_photo);
        ImageView imageView1 = (ImageView)this.findViewById(id.camera_tab_video);
        ImageView imageView2 = (ImageView)this.findViewById(id.camera_tab_other);
        ImageView imageView3 = (ImageView)this.findViewById(id.camera_tab_indicator);
        this.mQu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ImageView[]{imageView0, imageView1, imageView2}, imageView3, true);
        this.mQu.setStageChangedCallback(new OnStageChangeCallback() {
            final CameraSettingAdvancedPanel mQH;

            @Override  // dji.ui.internal.DULTabBarView$OnStageChangeCallback
            public void Uj(int v) {
            }
        });
    }

    private void ebU() {
        this.mQy = (FrameLayout)this.findViewById(id.camera_setting_title_bar);
        this.mQw = (ImageView)this.findViewById(id.imageview_back);
        this.mQx = (TextView)this.findViewById(id.textview_title);
        this.mQw.setOnTouchListener(new View.OnTouchListener() {
            final CameraSettingAdvancedPanel mQH;

            {
                CameraSettingAdvancedPanel.this = cameraSettingAdvancedPanel0;
                super();
            }

            @Override  // android.view.View$OnTouchListener
            public boolean onTouch(View view0, MotionEvent motionEvent0) {
            }
        });
    }

    private void ebV() {
    }

    private void ebW() {
    }

    private void ebX() {

        class dji.ui.panel.CameraSettingAdvancedPanel.4 implements Runnable {
            final CameraSettingAdvancedPanel mQH;

            dji.ui.panel.CameraSettingAdvancedPanel.4(CameraSettingAdvancedPanel cameraSettingAdvancedPanel0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void ebY() {
        if(!CommonUtil.isDualLight245Camera(this.keyIndex) && !CommonUtil.isWM247Camera(this.keyIndex)) {
            return;
        }
        this.postDelayed(new Runnable() {
            final CameraSettingAdvancedPanel mQH;

            @Override
            public void run() {
            }
        }, 2000L);
    }

    private DJIKey getCameraIndexKey() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean isThermalCamera() {
        if(KeyManager.getInstance() != null) {
            Object object0 = KeyManager.getInstance().getValue(this.getCameraIndexKey());
            return object0 != null && (object0 == CameraType.DJICameraTypeTau640 || object0 == CameraType.DJICameraTypeTau336 || object0 == CameraType.DJICameraTypeTP1810);
        }
        return false;
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void onAttachedToWindow() {

        class dji.ui.panel.CameraSettingAdvancedPanel.3 implements Action1 {
            final CameraSettingAdvancedPanel mQH;

            dji.ui.panel.CameraSettingAdvancedPanel.3(CameraSettingAdvancedPanel cameraSettingAdvancedPanel0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.internal.DULParentChildrenViewAnimator$RootViewCallback
    public void wj(boolean z) {
        if(z) {
            this.mQu.setVisibility(0);
            this.mQy.setVisibility(8);
            return;
        }
        this.mQu.setVisibility(4);
        this.mQy.setVisibility(0);
    }
}

