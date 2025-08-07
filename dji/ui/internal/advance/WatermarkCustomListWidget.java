package dji.ui.internal.advance;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.CameraWatermarkLocation;
import dji.common.camera.LengthUnit;
import dji.common.camera.LonLatFormat;
import dji.common.camera.WatermarkDisplayContentSettings.Builder;
import dji.common.camera.WatermarkDisplayContentSettings;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.GetCallback;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.ui.R.string;
import dji.ui.adapter.RecyclerAdapter.ChangeListener;
import dji.ui.adapter.RecyclerAdapter;
import dji.ui.base.ListViewWidget;
import dji.ui.internal.Events.LengthUnitEvent;
import dji.ui.internal.Events.LonLatUnitEvent;
import dji.ui.internal.Events.MenuButtonEnableEvent;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.internal.SlidingDialog;
import dji.ui.model.ListItem.ItemProperty;
import dji.ui.model.ListItem.ItemType;
import dji.ui.model.ListItem;
import dji.ui.utils.DJIUnitUtil;
import dji.ui.utils.UILibSharedPreferences;

public class WatermarkCustomListWidget extends ListViewWidget implements ChangeListener {
    private static final String TAG;
    private static final int fgC;
    private static final int fgD;
    private static final int fgE;
    private static final int fgF;
    private static final int fgG;
    private static final int fgH;
    private static final int fgI;
    private static final int fgJ;
    private static final int fgK;
    private static final int fgL;
    private static final int fgM;
    private static final int fgN;
    private static final int fgO;
    private static final int fgP;
    private static final int fgQ;
    private static final int fgR;
    private boolean isVisible;
    private static final ItemProperty[] mBJ;
    private ItemProperty[] mBO;
    private static final int mEW;
    private static final int mEX;
    private static final int[] mEY;
    private DJIKey mEZ;
    private DJIKey mFa;
    private WatermarkDisplayContentSettings mFb;
    private String mFc;
    private boolean[] mFd;
    private boolean[] mFe;
    private int mFf;
    private int mFg;
    private int mFh;
    private boolean mFi;
    private boolean mFj;
    private boolean mFk;
    private SlidingDialog mFl;
    protected CompositeSubscription subscription;

    static {
        WatermarkCustomListWidget.TAG = "WatermarkCustomListWidget";
        WatermarkCustomListWidget.mBJ = new ItemProperty[]{new ItemProperty(string.camera_watermark_custom_device_type, ItemType.SWITCH_BUTTON_TYPE), new ItemProperty(string.camera_watermark_custom_device_sign, ItemType.SWITCH_BUTTON_TYPE), new ItemProperty(string.camera_watermark_custom_time, ItemType.SWITCH_BUTTON_TYPE), new ItemProperty(string.camera_watermark_custom_loglat_at, ItemType.SWITCH_BUTTON_TYPE), new ItemProperty(string.camera_watermark_custom_content, ItemType.SWITCH_BUTTON_TYPE), new ItemProperty(string.camera_watermark_description, string.camera_watermark_description, ItemType.DESCRIPTION_WITH_IMAGE_TYPE), new ItemProperty(string.camera_watermark_custom_position, ItemType.EXPANDABLE_ITEM_TYPE)};
        WatermarkCustomListWidget.mEY = new int[]{string.camera_watermark_position_upperleft, string.camera_watermark_position_bottomleft, string.camera_watermark_position_upperright, string.camera_watermark_position_bottomright};
    }

    public WatermarkCustomListWidget(Context context0) {
    }

    public WatermarkCustomListWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public WatermarkCustomListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void IN() {
    }

    private void Illlllllllllll(View view0, int v) {
    }

    private void Illllllllllllll(View view0, int v) {
        int v2;
        ListItem listItem0 = this.mtw.TZ(v);
        if((view0 instanceof TextView)) {
            v2 = 0;
            for(int v1 = 0; v1 < WatermarkCustomListWidget.mEY.length; ++v1) {
                if(this.getResources().getString(WatermarkCustomListWidget.mEY[v1]).equals(((TextView)view0).getText().toString())) {
                    listItem0.UY(v1);
                    this.mFh = v1;
                    v2 = 1;
                }
            }
        }
        else {
            v2 = 0;
        }
        if(v2 == 0) {
            this.mFj ^= 1;
            this.dZO();
            return;
        }
        this.setWatermarkDisplayContentSettings(v);
    }

    @Override  // dji.ui.base.ListViewWidget, dji.ui.adapter.RecyclerAdapter$ChangeListener
    public void Illlllllllllllll(View view0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v) {

        class dji.ui.internal.advance.WatermarkCustomListWidget.4 implements OnEventListener {
            final WatermarkCustomListWidget mFm;

            dji.ui.internal.advance.WatermarkCustomListWidget.4(WatermarkCustomListWidget watermarkCustomListWidget0) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        }

    }

    static RecyclerAdapter Wwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0) {
    }

    static ItemProperty[] Wwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0) {
    }

    static RecyclerAdapter Wwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0) {
        return watermarkCustomListWidget0.mtw;
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(this.mtw == null) {
            return;
        }
        if(dJIKey0.equals(this.mEZ)) {
            this.dZR();
            this.dZO();
            return;
        }
        if(dJIKey0.equals(this.mFa)) {
            this.dZP();
        }
    }

    static RecyclerAdapter Wwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0) {
    }

    static RecyclerAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0) {
    }

    static SlidingDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0, int v) {
        watermarkCustomListWidget0.mFf = v;
        return v;
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0) {
        return watermarkCustomListWidget0.isVisible;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0, int v) {
    }

    static WatermarkDisplayContentSettings Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0, WatermarkDisplayContentSettings watermarkDisplayContentSettings0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomListWidget watermarkCustomListWidget0, boolean z) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void atD() {
    }

    protected void bBJ() {
    }

    static String bbg() {
        return "WatermarkCustomListWidget";
    }

    private void bhC() {
    }

    private void bhD() {
    }

    private void dZO() {
    }

    private void dZP() {
    }

    private void dZQ() {
        this.Wwwwwwwwwwwwwwwwwwwwww((this.mFc.equals(this.getResources().getString(string.camera_watermark_description)) ? "" : this.mFc), this.getResources().getString(string.camera_watermark_custom_content_title), 75);
    }

    private void dZR() {
        boolean[] arr_z;
        for(int v = 0; true; ++v) {
            arr_z = this.mFd;
            if(v >= arr_z.length) {
                break;
            }
            ListItem listItem0 = this.mtw.TZ(v);
            int v1 = this.mFd[v];
            if(listItem0.mLe + v1 > 0 && listItem0.mLe * v1 == 0) {
                listItem0.mLe = v1;
                this.mtw.notifyItemChanged(v);
            }
        }
        this.mFi = arr_z[4];
        ListItem listItem1 = this.mtw.TZ(5);
        boolean z = this.mFi;
        if(listItem1.ebt() != z) {
            listItem1.wH(z);
            DJILog.d("WatermarkCustomListWidget", "isDescWithImageVisible: " + this.mFi, new Object[0]);
            if(this.mFi) {
                listItem1.BX((TextUtils.isEmpty(this.mFc) ? this.getResources().getString(string.camera_watermark_description) : this.mFc));
            }
            this.mtw.notifyItemChanged(5);
        }
    }

    private void dZS() {
    }

    private int dZT() {
    }

    static int[] dZU() {
    }

    private void getWatermarkDisplayContentSettings() {

        class dji.ui.internal.advance.WatermarkCustomListWidget.6 implements GetCallback {
            final WatermarkCustomListWidget mFm;

            dji.ui.internal.advance.WatermarkCustomListWidget.6(WatermarkCustomListWidget watermarkCustomListWidget0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private void getWatermarkUserCustomInfo() {

        class dji.ui.internal.advance.WatermarkCustomListWidget.8 implements GetCallback {
            final WatermarkCustomListWidget mFm;

            dji.ui.internal.advance.WatermarkCustomListWidget.8(WatermarkCustomListWidget watermarkCustomListWidget0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void onAttachedToWindow() {

        class dji.ui.internal.advance.WatermarkCustomListWidget.1 implements Action1 {
            final WatermarkCustomListWidget mFm;

            dji.ui.internal.advance.WatermarkCustomListWidget.1(WatermarkCustomListWidget watermarkCustomListWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuButtonEnableEvent events$MenuButtonEnableEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((MenuButtonEnableEvent)object0));
            }
        }


        class dji.ui.internal.advance.WatermarkCustomListWidget.2 implements Action1 {
            final WatermarkCustomListWidget mFm;

            dji.ui.internal.advance.WatermarkCustomListWidget.2(WatermarkCustomListWidget watermarkCustomListWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LonLatUnitEvent events$LonLatUnitEvent0) {
                int v = DJIUnitUtil.Vq(UILibSharedPreferences.do(this.mFm.getContext()));
                WatermarkCustomListWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mFm, v);
                WatermarkCustomListWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mFm);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        class dji.ui.internal.advance.WatermarkCustomListWidget.3 implements Action1 {
            final WatermarkCustomListWidget mFm;

            dji.ui.internal.advance.WatermarkCustomListWidget.3(WatermarkCustomListWidget watermarkCustomListWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LengthUnitEvent events$LengthUnitEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.base.ListViewWidget
    public void onDetachedFromWindow() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void onVisibilityChanged(View view0, int v) {
    }

    private void setWatermarkDisplayContentSettings(int v) {
        if(KeyManager.getInstance() != null) {
            WatermarkDisplayContentSettings watermarkDisplayContentSettings0 = new Builder().isDroneTypeEnabled(this.mFe[0]).isDroneSnEnabled(this.mFe[1]).isDateTimeEnabled(this.mFe[2]).isGPSLonLatEnabled(this.mFe[3]).isUserCustomStringEnabled(this.mFe[4]).isManufacturerEnabled(this.mFe[5]).isCameraTypeEnabled(this.mFe[6]).isTimeZoneEnabled(this.mFe[7]).isGPSAltitudeEnabled(this.mFe[8]).isCameraSnEnabled(this.mFe[9]).lengthUnit(LengthUnit.find(this.mFf)).lonLatFormat(LonLatFormat.find(this.mFg)).cameraWatermarkLocation(CameraWatermarkLocation.find(this.mFh)).build();
            KeyManager.getInstance().setValue(this.mEZ, watermarkDisplayContentSettings0, new SetCallback(v) {
                final WatermarkCustomListWidget mFm;
                final int val$position;

                @Override  // dji.keysdk.callback.SetCallback
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.keysdk.callback.SetCallback
                public void onSuccess() {
                }
            });
        }
    }

    private void setWatermarkUserCustomInfo(String s) {

        class dji.ui.internal.advance.WatermarkCustomListWidget.7 implements SetCallback {
            final WatermarkCustomListWidget mFm;

            dji.ui.internal.advance.WatermarkCustomListWidget.7(WatermarkCustomListWidget watermarkCustomListWidget0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
                DJILog.d(WatermarkCustomListWidget.bbg(), "set watermark custom string failed" + (dJIError0 == null ? null : dJIError0.getDescription()), new Object[0]);
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }
}

