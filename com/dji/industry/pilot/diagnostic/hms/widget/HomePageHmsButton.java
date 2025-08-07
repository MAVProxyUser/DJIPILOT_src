package com.dji.industry.pilot.diagnostic.hms.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.logics.GlobalBusinessLogicManager;
import com.dji.industry.pilot.logics.LinkModeLogic;
import com.dji.industry.pilot.utils.Navigator;
import com.dji.industry.pilot.utils.PermissionUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class HomePageHmsButton extends CardView implements View.OnClickListener {
    private Disposable csu;
    private Disposable deH;
    AircraftRepository dev;
    FirmwareUpgradeRepository dfZ;
    private CompositeDisposable mCompositeDisposable;
    ImageView mIvException;

    public HomePageHmsButton(Context context0) {
    }

    public HomePageHmsButton(Context context0, AttributeSet attributeSet0) {
    }

    public HomePageHmsButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private void Kkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    public void QQOOOO(List list0) {
    }

    private void amm() {
    }

    public static void lambda$0csfCHEVP-WHPoscViAySSu-bYM(HomePageHmsButton homePageHmsButton0, Boolean boolean0) {
    }

    public static void lambda$E2iqn-qzU--stEtmuRT4Y9_GyP4(HomePageHmsButton homePageHmsButton0, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        LinkModeLogic linkModeLogic0 = (LinkModeLogic)GlobalBusinessLogicManager.getInstance().Kkkkkkkkkkkkkkkkkkkkkkkk(LinkModeLogic.class);
        if(this.dfZ.isUpgrading()) {
            ToastBox.iT(0x7F1117B0);  // string:rollback_forbidden_quit "Updating firmware…"
            return;
        }
        if(linkModeLogic0.aWV()) {
            linkModeLogic0.aWY();
            return;
        }
        if(Navigator.getCurrentActivity() != null) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(PermissionUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Navigator.getCurrentActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).subscribe(new -..Lambda.HomePageHmsButton.0csfCHEVP-WHPoscViAySSu-bYM(this)));
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }
}

