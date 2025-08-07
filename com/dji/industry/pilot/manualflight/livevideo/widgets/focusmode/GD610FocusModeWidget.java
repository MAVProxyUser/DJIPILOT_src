package com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.CommonListPopupWindow;

public class GD610FocusModeWidget extends ConstraintLayout implements IFocusModeWidget {
    private static final String TAG;
    private OnFocusModeChangeListener fkG;
    private FocusModeKeyLogic fkI;
    private static final int[] fkL;
    public static final int fkM;
    public static final int fkN;
    public static final int fkO;
    CardView fkP;
    ImageView fkQ;
    ImageView fkR;
    private int fkS;
    private boolean fkT;
    private boolean fkU;
    private CommonListPopupWindow fkV;

    static {
    }

    public GD610FocusModeWidget(Context context0, FocusModeKeyLogic focusModeKeyLogic0) {
    }

    private void Vb() {
    }

    private void be(View view0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void bir() {
        this.onItemSelect(0);
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void bis() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public boolean bit() {
        return this.fkS == 2;
    }

    private void biv() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public View getView() {
    }

    private void initView() {
    }

    public static void lambda$ealN70ovQAdo1n_9cNFZTMz70OA(GD610FocusModeWidget gD610FocusModeWidget0, int v) {
    }

    public static void lambda$gva0ZZaV29_7lbgC9Bec-56c95c(GD610FocusModeWidget gD610FocusModeWidget0) {
    }

    public static void lambda$vF1rmXUFAUuSWisGMXL4mEjfO5k(GD610FocusModeWidget gD610FocusModeWidget0, View view0) {
    }

    private void onItemSelect(int v) {
    }

    private void ra(int v) {
    }

    private void rb(int v) {
        this.ra(v);
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void setChecked(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void setClickAble(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void setOnFocusModeChangeListener(OnFocusModeChangeListener iFocusModeWidget$OnFocusModeChangeListener0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void setTopMode(boolean z) {
        this.fkU = z;
        if(this.fkU) {
            CommonListPopupWindow commonListPopupWindow0 = this.fkV;
            if(commonListPopupWindow0 != null) {
                commonListPopupWindow0.dismiss();
            }
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void toggle() {
    }
}

