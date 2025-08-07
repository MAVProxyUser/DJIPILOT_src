package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import butterknife.ButterKnife;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import dji.thirdparty.rx.Subscription;
import dji.ui.internal.Events.XT2PIPModeValueChangedEvent;
import dji.ui.utils.UILibSharedPreferences;
import io.reactivex.disposables.CompositeDisposable;

public class XT2SettingButton extends FrameLayout implements View.OnClickListener, KeyView {
    private DisplayMode cKM;
    private PopupWindow cns;
    private KeyPresenter drg;
    private DJIKey dvq;
    private int dwT;
    private Presenter eWD;
    private Subscription eWO;
    private DJIKey fcz;
    private CameraType fdf;
    private CameraType fdg;
    private PIPPosition fkz;
    private int fun;
    private int fuo;
    private TypedArray fup;
    private static int[] fuq;
    private static int[] fur;
    private static int[] fus;
    private static int[] fut;
    private PopupWindow fuu;
    private CompositeDisposable mCompositeDisposable;
    ImageView mImageView;
    ImageView mStateView;

    static {
    }

    public XT2SettingButton(Context context0) {
    }

    public XT2SettingButton(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public XT2SettingButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    public XT2SettingButton(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.fun = PIPPosition.IR_BOTTOM_RIGHT.value();
        this.fuo = 0;
        this.amQ();
    }

    private void OO0(Integer integer0) throws Exception {
        this.cKM = DisplayMode.find(integer0.intValue());
        this.setVisibility((this.bjY() ? 0 : 8));
    }

    private void OO00(Integer integer0) throws Exception {
    }

    private void OO00000(Integer integer0) throws Exception {
    }

    private void SP() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XT2PIPModeValueChangedEvent events$XT2PIPModeValueChangedEvent0) {
    }

    private void amQ() {
        XT2SettingButton.inflate(this.getContext(), 0x7F0D040A, this);  // layout:xt2_setting_btn
        ButterKnife.bind(this);
        this.mImageView.setClickable(true);
        this.mImageView.setOnClickListener(this);
        this.fun = UILibSharedPreferences.Illlllllll(this.getContext(), PIPPosition.IR_BOTTOM_RIGHT.value());
        this.fup = this.getResources().obtainTypedArray(0x7F0300D2);  // array:xt2_pip_mode_res_arrays
        this.SP();
        this.bjW();
        this.asD();
    }

    private void asD() {
    }

    private void bgS() {
    }

    private void bjG() {
    }

    private void bjV() {
    }

    private void bjW() {
    }

    private void bjX() {
    }

    private boolean bjY() {
        if(this.cKM == DisplayMode.MSX) {
            return true;
        }
        return this.cKM == DisplayMode.PIP ? !CommonUtil.isGD610Camera(this.dwT) && !CommonUtil.isWM247Camera(this.dwT) : false;
    }

    private void bjZ() {
    }

    private static void bka() {
    }

    public static void lambda$B94v_o7HF0qw6P0MaCHi_2rCsL4(XT2SettingButton xT2SettingButton0, XT2PIPModeValueChangedEvent events$XT2PIPModeValueChangedEvent0) {
    }

    public static void lambda$QTIkwQeCkSiNAdtZR_61bvONnX4(XT2SettingButton xT2SettingButton0, Integer integer0) {
        xT2SettingButton0.OO00000(integer0);
    }

    public static void lambda$SBKn1kxsGmLhXcgMLFsHfzdH2aI(XT2SettingButton xT2SettingButton0, Integer integer0) {
    }

    public static void lambda$Z2CN-kWkV_TL6gIcwf6YJqMMTMU(XT2SettingButton xT2SettingButton0, Integer integer0) {
    }

    public static void lambda$bbbNv7lJuwZVuvITomFskumEk24(XT2SettingButton xT2SettingButton0) {
    }

    public static void lambda$bbquy6JM-obXwosptt8ZhpED6ug() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        Boolean boolean0 = Boolean.valueOf(false);
        Boolean boolean1 = Boolean.valueOf(true);
        if(!CommonUtil.isDualLight245Camera(0) && !CommonUtil.isWM247Camera(0)) {
            this.bjG();
            if(this.eWD == null) {
                return;
            }
            switch(view0.getId()) {
                case 0x7F0A0A7A: {  // id:popup_msx_level_setting
                    if(CommonUtil.isGD610Camera(this.dwT)) {
                        new SimpleEvent("tag_toggle_xt2_msx_setting", boolean0, this.eWD.getCameraIndex().value()).send();
                        new SimpleEvent("tag_toggle_xt2_offset_setting", boolean0, this.eWD.getCameraIndex().value()).send();
                        this.bjV();
                        return;
                    }
                    new SimpleEvent("tag_toggle_xt2_msx_setting", boolean1, this.eWD.getCameraIndex().value()).send();
                    new SimpleEvent("tag_toggle_xt2_offset_setting", boolean0, this.eWD.getCameraIndex().value()).send();
                    return;
                }
                case 0x7F0A0A81: {  // id:popup_offset_setting
                    new SimpleEvent("tag_toggle_xt2_msx_setting", boolean0, this.eWD.getCameraIndex().value()).send();
                    new SimpleEvent("tag_toggle_xt2_offset_setting", boolean1, this.eWD.getCameraIndex().value()).send();
                    new SimpleEvent("tag_set_action_bar_visible", boolean0, this.eWD.getCameraIndex().value()).send();
                    return;
                }
                case 0x7F0A0A93: {  // id:popup_xt2_pip_link_up
                    this.eWD.qN(PIPPosition.ALIGN.value()).subscribe();
                    return;
                }
                case 0x7F0A0A95: {  // id:popup_xt2_pip_normal
                    this.eWD.qN(this.fun).subscribe();
                    return;
                }
                case 0x7F0A0A97: {  // id:popup_xt2_pip_side_by_side
                    break;
                }
                default: {
                    return;
                }
            }
            this.eWD.qN(PIPPosition.SIDE_BY_SIDE.value()).subscribe();
            return;
        }
        new SimpleEvent("tag_toggle_xt2_msx_setting", boolean0, this.eWD.getCameraIndex().value()).send();
        new SimpleEvent("tag_toggle_xt2_offset_setting", boolean1, this.eWD.getCameraIndex().value()).send();
        new SimpleEvent("tag_set_action_bar_visible", boolean0, this.eWD.getCameraIndex().value()).send();
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventShowWM246Switch(SimpleEvent simpleEvent0) {
    }

    public void setKeyIndex(int v) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

