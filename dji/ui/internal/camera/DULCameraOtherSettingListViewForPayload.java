package dji.ui.internal.camera;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import dji.common.error.DJIError;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.ActionCallback;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.internal.SlidingDialog;
import dji.ui.model.ListItem.ItemProperty;

public class DULCameraOtherSettingListViewForPayload extends DULCameraSettingListView {
    private static final String TAG;
    private static final ItemProperty[] mBJ;
    private DJIKey mFE;
    private boolean mFQ;
    private static final int mGL;
    private SlidingDialog mGM;
    private CameraKey mGr;
    private boolean mGz;
    private DJIKey mzW;

    static {
    }

    public DULCameraOtherSettingListViewForPayload(Context context0) {
    }

    public DULCameraOtherSettingListViewForPayload(Context context0, AttributeSet attributeSet0) {
    }

    public DULCameraOtherSettingListViewForPayload(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void Illlllllllllllll(View view0, int v) {
        if(v == 0) {
            this.eaw();
        }
    }

    private void Kkkkkkkkk(int v, String s) {

        class dji.ui.internal.camera.DULCameraOtherSettingListViewForPayload.3 implements OnEventListener {
            final DULCameraOtherSettingListViewForPayload mGN;
            final int val$index;

            dji.ui.internal.camera.DULCameraOtherSettingListViewForPayload.3(int v) {
                DULCameraOtherSettingListViewForPayload.this = dULCameraOtherSettingListViewForPayload0;
                this.val$index = v;
                super();
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
                dialogInterface0.dismiss();
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        }

    }

    private void UL(int v) {
        if(v == 0) {
            this.eat();
        }
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(dJIKey0.equals(this.mzW)) {
            this.Kkk(0, this.mGz);
        }
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListViewForPayload dULCameraOtherSettingListViewForPayload0) {
        return dULCameraOtherSettingListViewForPayload0.context;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListViewForPayload dULCameraOtherSettingListViewForPayload0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListViewForPayload dULCameraOtherSettingListViewForPayload0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListViewForPayload dULCameraOtherSettingListViewForPayload0) {
        return dULCameraOtherSettingListViewForPayload0.mtX;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListViewForPayload dULCameraOtherSettingListViewForPayload0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListViewForPayload dULCameraOtherSettingListViewForPayload0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListViewForPayload dULCameraOtherSettingListViewForPayload0) {
        return dULCameraOtherSettingListViewForPayload0.mtX;
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mFE = CameraKey.create("IsRecording", this.keyIndex);
        this.mGr = CameraKey.create("CameraType", this.keyIndex);
        this.mzW = CameraKey.create("SDCardIsInserted", this.keyIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.mFE);
        this.Wwwwwwwwwwwwwwwwwww(this.mGr);
        this.Wwwwwwwwwwwwwwwwwww(this.mzW);
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZZ() {
        this.mBO = DULCameraOtherSettingListViewForPayload.mBJ;
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZx() {
    }

    private void eas() {
        if(KeyManager.getInstance() == null) {
            return;
        }
        CameraKey cameraKey0 = CameraKey.create("restoreFactorySettings", this.keyIndex);
        KeyManager.getInstance().performAction(cameraKey0, new ActionCallback() {
            final DULCameraOtherSettingListViewForPayload mGN;

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }, new Object[0]);
    }

    private void eat() {

        class dji.ui.internal.camera.DULCameraOtherSettingListViewForPayload.2 implements ActionCallback {
            final DULCameraOtherSettingListViewForPayload mGN;

            dji.ui.internal.camera.DULCameraOtherSettingListViewForPayload.2(DULCameraOtherSettingListViewForPayload dULCameraOtherSettingListViewForPayload0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    private void eaw() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

