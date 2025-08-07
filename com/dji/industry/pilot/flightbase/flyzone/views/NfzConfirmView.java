package com.dji.industry.pilot.flightbase.flyzone.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.common.WebviewActivity;
import com.dji.industry.pilot.flightbase.flyzone.FlyForbidController;
import com.dji.industry.pilot.flightbase.flyzone.events.NfzUIEvent.NfzUIEventAction;
import com.dji.industry.pilot.flightbase.flyzone.events.NfzUIEvent;
import com.dji.industry.pilot.nfz.NfzUtils;
import com.dji.industry.pilot.utils.UrlUtils;
import com.hwangjr.rxbus.RxBus;
import dji.common.error.DJIError;
import dji.common.useraccount.UserAccountState;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.sdk.useraccount.UserAccountManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;

public class NfzConfirmView extends FrameLayout {
    private boolean dAH;
    private Type dAI;
    private UserAccountState dAJ;
    CheckBox mAreaChk;
    Button mCancelBtn;
    private CompositeDisposable mCompositeDisposable;
    Button mConfirmBtn;
    TextView mContentTv;
    CheckBox mFlightChk;
    View mHasLicenseWrapper;
    private String mMessage;
    TextView mMessageTv;
    CheckBox mSnChk;
    TextView mTermsTv;

    public NfzConfirmView(Context context0) {
    }

    public NfzConfirmView(Context context0, AttributeSet attributeSet0) {
    }

    public NfzConfirmView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public NfzConfirmView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private static void Illllllllllllllllll(Boolean boolean0) throws Exception {
    }

    private static void Kkkkkkkkkkkkkkkkkkkkkkkk(Throwable throwable0) throws Exception {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzConfirmView nfzConfirmView0) {
        return nfzConfirmView0.mCompositeDisposable;
    }

    static UserAccountState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzConfirmView nfzConfirmView0) {
        return nfzConfirmView0.dAJ;
    }

    static UserAccountState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzConfirmView nfzConfirmView0, UserAccountState userAccountState0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzConfirmView nfzConfirmView0, boolean z) {
    }

    private void Zz(int v, int v1) {

        class com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView.2 implements CompletionCallbackWith {
            final NfzConfirmView dAK;
            final int dAL;
            final int dAM;

            com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView.2(NfzConfirmView nfzConfirmView0, int v, int v1) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountState userAccountState0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Boolean boolean0) throws Exception {
                NfzUtils.log(("unlockAuthorizationFlyZones: " + boolean0));
                if(boolean0.booleanValue()) {
                    RxBus.aWN().post(new NfzUIEvent(NfzUIEventAction.ACTION_NEXT_VIEW));
                    RxBus.aWN().post(new NfzUIEvent(NfzUIEventAction.ACTION_UPDATE_FLY_ZONES_ON_MAP));
                    return;
                }
                NfzUtils.log(("unlockAuthorizationFlyZones failed: retryCount: " + v + " maxRetryCount: " + v1));
                if(v >= v1) {
                    RxBus.aWN().post(new NfzUIEvent(NfzUIEventAction.ACTION_DISMISS));
                    ToastBox.showToast("Failed to unlock");
                    return;
                }
                this.dAK.Zz(v + 1, v1);
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Throwable throwable0) throws Exception {
                NfzUtils.log(("unlockAuthorizationFlyZones failed: retryCount: " + v + " maxRetryCount: " + v1));
                if(v >= v1) {
                    RxBus.aWN().post(new NfzUIEvent(NfzUIEventAction.ACTION_DISMISS));
                    ToastBox.showToast(("Failed to unlock " + throwable0.getMessage()));
                    return;
                }
                this.dAK.Zz(v + 1, v1);
            }

            public static void lambda$MmOdKCbVv7bIz1wGbRsYPjYhyII(com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView.2 nfzConfirmView$20, int v, int v1, Throwable throwable0) {
            }

            public static void lambda$csA8fI_n3dOENM_mqmFn1bmOUSA(com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView.2 nfzConfirmView$20, int v, int v1, Boolean boolean0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    private void aui() {
    }

    private void auj() {
    }

    private void auk() {
        UserAccountManager.getInstance().logIntoDJIUserAccount(this.getContext(), new CompletionCallbackWith() {
            final NfzConfirmView dAK;

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountState userAccountState0) {
                if(userAccountState0 != UserAccountState.AUTHORIZED) {
                    RxBus.aWN().post(new NfzUIEvent(NfzUIEventAction.ACTION_DISMISS));
                }
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        });
    }

    public String getMessage() {
    }

    public Type getType() {
    }

    public void init(Context context0) {
    }

    public static void lambda$8qJguI_REvGvGLiBpdUZGGVeqVw(Boolean boolean0) {
    }

    public static void lambda$_LAq9pX5ouJaK8_T3pdj9EqhJ0w(NfzConfirmView nfzConfirmView0) {
    }

    public static void lambda$yNNu-hPRSCIGGH0p7JqhfC-jC-s(Throwable throwable0) {
        NfzConfirmView.Kkkkkkkkkkkkkkkkkkkkkkkk(throwable0);
    }

    public void onCancel(View view0) {
    }

    public void onChecked() {
    }

    @OnClick({0x7F0A08F8})  // id:nfz_confirm_ok
    public void onConfirm(View view0) {
        if(this.dAI == Type.NoLicense) {
            this.aui();
            return;
        }
        if(this.dAI == Type.NeedActive) {
            this.mConfirmBtn.setEnabled(false);
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(FlyForbidController.getInstance(this.getContext()).aua().observeOn(AndroidSchedulers.eiu()).subscribe(-..Lambda.NfzConfirmView.8qJguI_REvGvGLiBpdUZGGVeqVw.INSTANCE, -..Lambda.NfzConfirmView.yNNu-hPRSCIGGH0p7JqhfC-jC-s.INSTANCE));
            return;
        }
        if(this.dAI == Type.EnhanceWarningZone) {
            FlyForbidController.getInstance(this.getContext()).aft();
            RxBus.aWN().post(new NfzUIEvent(NfzUIEventAction.ACTION_DISMISS));
        }
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    public void setMessage(String s) {
    }

    public void setType(Type nfzAlertView$Type0) {
        this.dAI = nfzAlertView$Type0;
        this.updateView();
    }

    @OnClick({0x7F0A08FA})  // id:nfz_confirm_tip_txt
    public void showTerms() {
        String s = UrlUtils.bOU();
        this.getContext().startActivity(WebviewActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), "", s));
    }

    private void updateView() {
    }

    class com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView.3 {
        static final int[] dAN;

        static {
        }
    }

}

