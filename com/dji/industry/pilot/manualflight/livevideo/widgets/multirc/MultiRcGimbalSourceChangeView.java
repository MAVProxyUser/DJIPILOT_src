package com.dji.industry.pilot.manualflight.livevideo.widgets.multirc;

import android.content.Context;
import android.content.DialogInterface.OnDismissListener;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.PilotApplication;
import com.dji.industry.pilot.data.repository.CameraStreamRepository;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.repository.AirLinkRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.injection.components.DaggerViewComponent;
import com.dji.industry.pilot.tracking.smarttrack.SmartTrackService;
import com.dji.industry.pilot.utils.GimbalSourceItemState;
import com.dji.industry.pilot.utils.GimbalSourceManager.StreamCountsValidState;
import com.dji.industry.pilot.utils.GimbalSourceManager;
import com.dji.industry.pilot.utils.GimbalSourceState;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import dji.common.camera.SettingsDefinitions.SuperResolutionStatus;
import dji.common.camera.SuperResolutionState;
import dji.common.error.DJIError;
import dji.keysdk.CameraKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.ActionCallback;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class MultiRcGimbalSourceChangeView extends FrameLayout {
    public interface VideoStreamSourceSelector {
        StreamCountsValidState Kkkkkkkkkkk(byte[] arg1);

        void Kkkkkkkkkkkk(byte[] arg1);

        List biV();

        int biW();
    }

    private DialogInterface.OnDismissListener Ssssssss;
    CameraRepository cNe;
    CameraStreamRepository dFm;
    private byte[] flo;
    private List flp;
    AirLinkRepository flq;
    private VideoStreamSourceSelector flr;
    private boolean fls;
    private CompositeDisposable mCompositeDisposable;
    TextView mErrorNoticeTv;
    TextView mErrorText;
    MultiRcGimbalSourceItem mSource1;
    MultiRcGimbalSourceItem mSource2;
    MultiRcGimbalSourceItem mSource3;
    MultiRcGimbalSourceItem mSource4;

    public MultiRcGimbalSourceChangeView(Context context0) {
    }

    public MultiRcGimbalSourceChangeView(Context context0, AttributeSet attributeSet0) {
    }

    public MultiRcGimbalSourceChangeView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private MultiRcGimbalSourceItem I(CameraIndex cameraIndex0) {
    }

    private boolean J(CameraIndex cameraIndex0) {
        if(!MultiRcManager.getInstance().Mm(cameraIndex0)) {
            return false;
        }
        CameraKey cameraKey0 = CameraKey.create("SuperResolutionState", cameraIndex0.value());
        CameraKey cameraKey1 = CameraKey.create("IsShootingPhoto", cameraIndex0.value());
        KeyManager keyManager0 = KeyManager.getInstance();
        if(keyManager0 != null) {
            SuperResolutionState superResolutionState0 = (SuperResolutionState)keyManager0.getValue(cameraKey0);
            Boolean boolean0 = (Boolean)keyManager0.getValue(cameraKey1);
            return superResolutionState0 != null && superResolutionState0.getStatus() == SuperResolutionStatus.IN_PROGRESS || boolean0 != null && (boolean0.booleanValue());
        }
        return false;
    }

    private boolean K(CameraIndex cameraIndex0) {
    }

    private void L(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView.1 implements ActionCallback {
            final CameraIndex cNx;
            final MultiRcGimbalSourceChangeView flt;

            com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView.1(MultiRcGimbalSourceChangeView multiRcGimbalSourceChangeView0, CameraIndex cameraIndex0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    private void M(CameraIndex cameraIndex0) {
    }

    private String N(CameraIndex cameraIndex0) {
    }

    private boolean Ooo(CameraIndex cameraIndex0) {
        return (MultiRcManager.getInstance().Mm(cameraIndex0)) && (SmartTrackService.getInstance().ac(cameraIndex0));
    }

    private void Oooooooooo(Context context0) {
        DaggerViewComponent.aVD().Kkk(((PilotApplication)context0.getApplicationContext()).getAppComponent()).aVE().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcGimbalSourceItem multiRcGimbalSourceItem0, CompoundButton compoundButton0, boolean z) {
        int v = this.flp.indexOf(multiRcGimbalSourceItem0);
        this.flo[v] = (byte)z;
        this.rc(v);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalSourceItemState gimbalSourceItemState0) {
    }

    private static void Xxxxxxxxxx(Throwable throwable0) throws Exception {
    }

    private void bX(Boolean boolean0) throws Exception {
    }

    private void biM() {
    }

    public void biN() {
        if(this.flo.length != this.flp.size()) {
            this.flo = new byte[4];
            return;
        }
        for(int v = 0; v < this.flp.size(); ++v) {
            byte[] arr_b = this.flo;
            arr_b[v] = (byte)(((MultiRcGimbalSourceItem)this.flp.get(v)).getVisibility() != 0 || !((MultiRcGimbalSourceItem)this.flp.get(v)).isChecked() ? 0 : 1);
        }
        this.rc(-1);
    }

    public void biO() {
    }

    public void biP() {
    }

    private void biQ() {
    }

    private void biR() {
    }

    private VideoStreamSourceSelector biS() {
        return new VideoStreamSourceSelector() {
            final MultiRcGimbalSourceChangeView flt;

            @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView$VideoStreamSourceSelector
            public StreamCountsValidState Kkkkkkkkkkk(byte[] arr_b) {
            }

            @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView$VideoStreamSourceSelector
            public void Kkkkkkkkkkkk(byte[] arr_b) {
                GimbalSourceManager.getInstance().Kkkk(arr_b);
            }

            @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView$VideoStreamSourceSelector
            public List biV() {
            }

            @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView$VideoStreamSourceSelector
            public int biW() {
                return GimbalSourceState.gDH;
            }
        };
    }

    private VideoStreamSourceSelector biT() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView.3 implements VideoStreamSourceSelector {
            final MultiRcGimbalSourceChangeView flt;
            private List flu;

            com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView.3(MultiRcGimbalSourceChangeView multiRcGimbalSourceChangeView0) {
            }

            @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView$VideoStreamSourceSelector
            public StreamCountsValidState Kkkkkkkkkkk(byte[] arr_b) {
            }

            @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView$VideoStreamSourceSelector
            public void Kkkkkkkkkkkk(byte[] arr_b) {
            }

            @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView$VideoStreamSourceSelector
            public List biV() {
            }

            @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView$VideoStreamSourceSelector
            public int biW() {
            }
        }

    }

    private static void biU() throws Exception {
    }

    public void clearState() {
    }

    public void hide() {
    }

    private void initialize() {
    }

    public void jt(String s) {
    }

    private void ju(String s) {
    }

    public static void lambda$IddYz7_o2K-nE5nLyDTXh3H5c0c(MultiRcGimbalSourceChangeView multiRcGimbalSourceChangeView0, MultiRcGimbalSourceItem multiRcGimbalSourceItem0, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$In2IiKdSPP-_DJBqL2G3r5s2RRc(Throwable throwable0) {
    }

    public static void lambda$TbKT09VEoRYnD6JxdrSC7bam9_A(MultiRcGimbalSourceChangeView multiRcGimbalSourceChangeView0, Boolean boolean0) {
    }

    public static void lambda$hSZepKG3zxf5c5F6ejpoZKYw9Ms() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @OnClick({0x7F0A08CA, 0x7F0A08D5})  // id:multi_rc_gimbal_source_cancel
    public void onClick(View view0) {
        switch(view0.getId()) {
            case 0x7F0A08CA: {  // id:multi_rc_gimbal_source_cancel
                this.hide();
                return;
            }
            case 0x7F0A08D5: {  // id:multi_rc_gimbal_source_sure
                break;
            }
            default: {
                return;
            }
        }
        VideoStreamSourceSelector multiRcGimbalSourceChangeView$VideoStreamSourceSelector0 = this.flr;
        if(multiRcGimbalSourceChangeView$VideoStreamSourceSelector0 == null) {
            this.biP();
            this.hide();
            return;
        }
        switch(com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView.4.flv[multiRcGimbalSourceChangeView$VideoStreamSourceSelector0.Kkkkkkkkkkk(this.flo).ordinal()]) {
            case 1: {
                this.flr.Kkkkkkkkkkkk(this.flo);
                this.biR();
                this.biP();
                this.hide();
                return;
            }
            case 2: {
                this.jt(AndUtil.iY(0x7F1113F2));  // string:multi_rc_much_routes_content "No more than 3 channels can be used for image 
                                                  // transmission (even if two remote controllers are used)"
                return;
            }
            case 3: {
                this.jt(AndUtil.iY(0x7F1113F3));  // string:multi_rc_much_routes_content_less "Select at least one image transmission 
                                                  // channels"
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onVideoSourceChangedEvent(Boolean boolean0) {
    }

    private void rc(int v) {
        byte[] arr_b = this.flo;
        int v2 = 0;
        for(int v1 = 0; v1 < arr_b.length; ++v1) {
            if(arr_b[v1] == 1) {
                ++v2;
            }
        }
        int v3 = this.flr == null ? GimbalSourceState.gDH : this.flr.biW();
        if(v3 == 1) {
            int v4 = v < 0 || this.flo[v] != 1 ? 0 : 1;
            for(int v5 = 0; v5 < this.flo.length; ++v5) {
                MultiRcGimbalSourceItem multiRcGimbalSourceItem0 = (MultiRcGimbalSourceItem)this.flp.get(v5);
                multiRcGimbalSourceItem0.setCanChecked(true);
                if(v4 != 0 && v5 != v) {
                    byte[] arr_b1 = this.flo;
                    if(arr_b1[v5] == 1) {
                        arr_b1[v5] = 0;
                        multiRcGimbalSourceItem0.setChecked(false);
                    }
                }
            }
        }
        else {
            for(int v6 = 0; v6 < this.flp.size(); ++v6) {
                MultiRcGimbalSourceItem multiRcGimbalSourceItem1 = (MultiRcGimbalSourceItem)this.flp.get(v6);
                if(multiRcGimbalSourceItem1.getVisibility() == 0) {
                    multiRcGimbalSourceItem1.setCanChecked(this.flo[v6] != 0 || v2 < v3);
                }
            }
        }
        this.biQ();
        for(int v7 = 0; true; ++v7) {
            byte[] arr_b2 = this.flo;
            if(v7 >= arr_b2.length) {
                return;
            }
            if(arr_b2[v7] == 0) {
                CameraIndex cameraIndex0 = GimbalSourceManager.getInstance().xj(v7);
                if((this.Ooo(cameraIndex0)) || (this.J(cameraIndex0)) || (this.K(cameraIndex0))) {
                    this.ju(this.getResources().getString(0x7F1113D4, new Object[]{this.N(cameraIndex0)}));  // string:multi_gimbal_switch_warning "Gimbal %s in use. Switching image transmission 
                                                                                                             // will interrupt current operation"
                    return;
                }
            }
        }
    }

    public void setOnDismissListener(DialogInterface.OnDismissListener dialogInterface$OnDismissListener0) {
    }

    public void show() {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView.4 {
        static final int[] dfs;
        static final int[] flv;

        static {
        }
    }

}

