package com.dji.industry.pilot.homepage.menu;

import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pandora.uikit.widget.PasswordView.PasswordListener;
import com.dji.industry.pandora.uikit.widget.PasswordView;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.AppFragment;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonAlertDialog;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class LDMSettingFragment extends AppFragment implements CompoundButton.OnCheckedChangeListener {
    class SwitchModel {
        boolean eIF;
        boolean eIG;
        boolean eIH;
        boolean eII;
        final LDMSettingFragment eIv;
        String password;

        SwitchModel(LDMSettingFragment lDMSettingFragment0) {
        }
    }

    private SwitchModel eIu;
    Button mLdmSettingActionBtn;
    ImageButton mLdmSettingBackBtn;
    TextView mLdmSettingCancelBtn;
    Switch mLdmSettingLdmSwitch;
    ImageView mLdmSettingLockIb;
    TextView mLdmSettingLockTipTv;
    Switch mLdmSettingMapSwitch;
    TextView mLdmSettingMapTitleTv;

    public LDMSettingFragment() {
        this.eIu = new SwitchModel(this);
    }

    private void E(Boolean boolean0) throws Exception {
    }

    private ObservableSource F(Boolean boolean0) throws Exception {
    }

    private void Www(boolean z, Boolean boolean0) throws Exception {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LDMSettingFragment lDMSettingFragment0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LDMSettingFragment lDMSettingFragment0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LDMSettingFragment lDMSettingFragment0, CommonAlertDialog commonAlertDialog0, View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonAlertDialog commonAlertDialog0, View view0) {

        class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.11 implements PasswordListener {
            final CommonAlertDialog dic;
            final LDMSettingFragment eIv;
            final AtomicBoolean eIx;
            final PasswordView eIy;
            final PasswordView eIz;

            com.dji.industry.pilot.homepage.menu.LDMSettingFragment.11(LDMSettingFragment lDMSettingFragment0, AtomicBoolean atomicBoolean0, CommonAlertDialog commonAlertDialog0, PasswordView passwordView0, PasswordView passwordView1) {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.PasswordView$PasswordListener
            public void Td() {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.PasswordView$PasswordListener
            public void Wwwwwwwwwwwwwwwwwwww(String s, boolean z) {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.PasswordView$PasswordListener
            public void dd(String s) {
                this.eIx.set(false);
                int v = AndUtil.jb(0x7F0600B6);  // color:dialog_btn_disable
                this.dic.Wwwwwwwwwwwwwwwwwwww(false, v);
            }
        }


        class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.12 implements PasswordListener {
            final CommonAlertDialog dic;
            final LDMSettingFragment eIv;
            final AtomicBoolean eIx;
            final PasswordView eIy;
            final PasswordView eIz;

            com.dji.industry.pilot.homepage.menu.LDMSettingFragment.12(LDMSettingFragment lDMSettingFragment0, AtomicBoolean atomicBoolean0, CommonAlertDialog commonAlertDialog0, PasswordView passwordView0, PasswordView passwordView1) {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.PasswordView$PasswordListener
            public void Td() {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.PasswordView$PasswordListener
            public void Wwwwwwwwwwwwwwwwwwww(String s, boolean z) {
                this.eIx.set(z);
                if(z) {
                    if(this.eIz.getPassword().equals(this.eIy.getPassword())) {
                        int v = AndUtil.jb(0x7F0600EF);  // color:dic_color_c9_blue
                        this.dic.Wwwwwwwwwwwwwwwwwwww(true, v);
                        LDMSettingFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eIv).password = this.eIy.getPassword();
                    }
                    else {
                        ToastBox.iT(0x7F11106F);  // string:invalid_second_password "Passwords must match."
                    }
                }
                AndUtil.L(this.eIz);
            }

            @Override  // com.dji.industry.pandora.uikit.widget.PasswordView$PasswordListener
            public void dd(String s) {
            }
        }

    }

    static SwitchModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LDMSettingFragment lDMSettingFragment0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseDialog baseDialog0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitchModel lDMSettingFragment$SwitchModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LDMSettingFragment lDMSettingFragment0, SwitchModel lDMSettingFragment$SwitchModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LDMSettingFragment lDMSettingFragment0, CommonAlertDialog commonAlertDialog0, View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonAlertDialog commonAlertDialog0, View view0) {

        class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.9 implements PasswordListener {
            final CommonAlertDialog dic;
            final PasswordView eID;
            final View eIE;
            final LDMSettingFragment eIv;

            com.dji.industry.pilot.homepage.menu.LDMSettingFragment.9(LDMSettingFragment lDMSettingFragment0, CommonAlertDialog commonAlertDialog0, PasswordView passwordView0, View view0) {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.PasswordView$PasswordListener
            public void Td() {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.PasswordView$PasswordListener
            public void Wwwwwwwwwwwwwwwwwwww(String s, boolean z) {
                if((z) && (this.eID.getPassword().equals(LDMSettingFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eIv).password))) {
                    int v = AndUtil.jb(0x7F0600EF);  // color:dic_color_c9_blue
                    this.dic.Wwwwwwwwwwwwwwwwwwww(true, v);
                    AndUtil.L(this.eID);
                }
            }

            @Override  // com.dji.industry.pandora.uikit.widget.PasswordView$PasswordListener
            public void dd(String s) {
            }
        }

    }

    private void aTc() {

        class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.1 implements Consumer {
            final LDMSettingFragment eIv;

            com.dji.industry.pilot.homepage.menu.LDMSettingFragment.1() {
                LDMSettingFragment.this = lDMSettingFragment0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitchModel lDMSettingFragment$SwitchModel0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((SwitchModel)object0));
            }
        }


        class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.2 implements ObservableOnSubscribe {
            final LDMSettingFragment eIv;

            com.dji.industry.pilot.homepage.menu.LDMSettingFragment.2(LDMSettingFragment lDMSettingFragment0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    private void aTd() {
    }

    private void aTe() {

        class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.4 implements Consumer {
            final LDMSettingFragment eIv;

            com.dji.industry.pilot.homepage.menu.LDMSettingFragment.4(LDMSettingFragment lDMSettingFragment0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean)object0));
            }
        }


        class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.5 implements Consumer {
            final LDMSettingFragment eIv;

            com.dji.industry.pilot.homepage.menu.LDMSettingFragment.5(LDMSettingFragment lDMSettingFragment0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.6 implements Consumer {
            final LDMSettingFragment eIv;

            com.dji.industry.pilot.homepage.menu.LDMSettingFragment.6(LDMSettingFragment lDMSettingFragment0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.7 implements Consumer {
            final LDMSettingFragment eIv;

            com.dji.industry.pilot.homepage.menu.LDMSettingFragment.7(LDMSettingFragment lDMSettingFragment0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                if(boolean0.booleanValue()) {
                    this.eIv.mLdmSettingLockIb.setImageResource(0x7F08045D);  // drawable:ic_ldm_locked
                    this.eIv.mLdmSettingLockTipTv.setText(0x7F11108E);  // string:ldm_setting_item_lock_tips "This Page is under protection, you can Unlock 
                                                                        // Protection to change."
                    LDMSettingFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eIv);
                }
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private Observable aTf() {
        return Observable.create(new ObservableOnSubscribe() {
            final LDMSettingFragment eIv;

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.8.1 implements OnClickListener {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.homepage.menu.LDMSettingFragment.8 eIC;

                    com.dji.industry.pilot.homepage.menu.LDMSettingFragment.8.1(com.dji.industry.pilot.homepage.menu.LDMSettingFragment.8 lDMSettingFragment$80, ObservableEmitter observableEmitter0) {
                    }

                    @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                    public void aB(boolean z) {
                    }

                    @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                    public void aC(boolean z) {
                    }
                }


                class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.8.2 implements DialogInterface.OnDismissListener {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.homepage.menu.LDMSettingFragment.8 eIC;

                    com.dji.industry.pilot.homepage.menu.LDMSettingFragment.8.2(com.dji.industry.pilot.homepage.menu.LDMSettingFragment.8 lDMSettingFragment$80, ObservableEmitter observableEmitter0) {
                    }

                    @Override  // android.content.DialogInterface$OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface0) {
                    }
                }

            }
        }).subscribeOn(AndroidSchedulers.eiu());
    }

    private Observable aTg() {
        return Observable.create(new ObservableOnSubscribe() {
            final LDMSettingFragment eIv;

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DialogInterface dialogInterface0) {
            }

            public static void lambda$qgv75NwGKIYRYWV8p1i5ZekzrqI(com.dji.industry.pilot.homepage.menu.LDMSettingFragment.10 lDMSettingFragment$100, ObservableEmitter observableEmitter0, DialogInterface dialogInterface0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.10.1 implements OnClickListener {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.homepage.menu.LDMSettingFragment.10 eIw;

                    com.dji.industry.pilot.homepage.menu.LDMSettingFragment.10.1(com.dji.industry.pilot.homepage.menu.LDMSettingFragment.10 lDMSettingFragment$100, ObservableEmitter observableEmitter0) {
                    }

                    @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                    public void aB(boolean z) {
                    }

                    @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                    public void aC(boolean z) {
                    }
                }

            }
        }).subscribeOn(AndroidSchedulers.eiu());
    }

    private void aTh() {
        BaseDialog baseDialog0 = new BaseDialog(this.getContext(), 0x7F120100);  // style:NoTitleDialog
        baseDialog0.setContentView(0x7F0D023C);  // layout:password_set_up_success
        baseDialog0.show();
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(Observable.just(baseDialog0).delay(3L, TimeUnit.SECONDS).subscribe(-..Lambda.LDMSettingFragment.wvk7OvRgmHxnZP6RZngqaU8ZMq8.INSTANCE));
    }

    private Observable aTi() {

        class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.13 implements ObservableOnSubscribe {
            final LDMSettingFragment eIv;

            com.dji.industry.pilot.homepage.menu.LDMSettingFragment.13(LDMSettingFragment lDMSettingFragment0) {
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DialogInterface dialogInterface0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, CommonAlertDialog commonAlertDialog0, Long long0) throws Exception {
            }

            public static void lambda$9KVKmh2UWR0xNeDhlaWUM3c-Zr4(com.dji.industry.pilot.homepage.menu.LDMSettingFragment.13 lDMSettingFragment$130, ObservableEmitter observableEmitter0, CommonAlertDialog commonAlertDialog0, Long long0) {
            }

            public static void lambda$fjkc67nVbEEuR1PpZXUG48rEfwU(ObservableEmitter observableEmitter0, DialogInterface dialogInterface0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.13.1 implements OnClickListener {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.homepage.menu.LDMSettingFragment.13 eIA;

                    com.dji.industry.pilot.homepage.menu.LDMSettingFragment.13.1(com.dji.industry.pilot.homepage.menu.LDMSettingFragment.13 lDMSettingFragment$130, ObservableEmitter observableEmitter0) {
                    }

                    @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                    public void aB(boolean z) {
                    }

                    @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                    public void aC(boolean z) {
                    }
                }

            }
        }

    }

    private Observable aTj() {
        return Observable.create(new ObservableOnSubscribe() {
            final LDMSettingFragment eIv;

            {
                LDMSettingFragment.this = lDMSettingFragment0;
                super();
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DialogInterface dialogInterface0) {
            }

            public static void lambda$unjJwXLOBr2Phrq3LtvZ393q5p0(ObservableEmitter observableEmitter0, DialogInterface dialogInterface0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.14.1 implements CompoundButton.OnCheckedChangeListener {
                    final CommonAlertDialog dic;
                    final com.dji.industry.pilot.homepage.menu.LDMSettingFragment.14 eIB;

                    com.dji.industry.pilot.homepage.menu.LDMSettingFragment.14.1(com.dji.industry.pilot.homepage.menu.LDMSettingFragment.14 lDMSettingFragment$140, CommonAlertDialog commonAlertDialog0) {
                    }

                    @Override  // android.widget.CompoundButton$OnCheckedChangeListener
                    public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
                        this.dic.Wwwwwwwwwwwwwwwwwwww(z, AndUtil.jb((z ? 0x7F0600EF : 0x7F0600B6)));  // color:dic_color_c9_blue
                    }
                }


                class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.14.2 implements OnClickListener {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.homepage.menu.LDMSettingFragment.14 eIB;

                    com.dji.industry.pilot.homepage.menu.LDMSettingFragment.14.2(com.dji.industry.pilot.homepage.menu.LDMSettingFragment.14 lDMSettingFragment$140, ObservableEmitter observableEmitter0) {
                    }

                    @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                    public void aB(boolean z) {
                    }

                    @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                    public void aC(boolean z) {
                    }
                }

            }
        });
    }

    private void gX(boolean z) {
    }

    private void gY(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
        return 0x7F0D0134;  // layout:fragment_ldm_setting
    }

    public static void lambda$4q_qkXixpVR3Lg9qj-kTBb0skKY(LDMSettingFragment lDMSettingFragment0, Boolean boolean0) {
    }

    public static void lambda$9YTtTNzlUt4ecAxrrsVwZQtiNcc(LDMSettingFragment lDMSettingFragment0, boolean z, Boolean boolean0) {
    }

    public static ObservableSource lambda$QKIn5GUfk_msMgKv-CiJWsycHxg(LDMSettingFragment lDMSettingFragment0, Boolean boolean0) {
    }

    public static void lambda$p7kYxI20eOmPfcr-zwUKRQm9BzI(LDMSettingFragment lDMSettingFragment0, boolean z) {
    }

    public static void lambda$wvk7OvRgmHxnZP6RZngqaU8ZMq8(BaseDialog baseDialog0) {
    }

    @Override  // android.widget.CompoundButton$OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {

        class com.dji.industry.pilot.homepage.menu.LDMSettingFragment.3 implements Consumer {
            final LDMSettingFragment eIv;

            com.dji.industry.pilot.homepage.menu.LDMSettingFragment.3(LDMSettingFragment lDMSettingFragment0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void onClickCancel() {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    public void onViewClicked(View view0) {
    }
}

