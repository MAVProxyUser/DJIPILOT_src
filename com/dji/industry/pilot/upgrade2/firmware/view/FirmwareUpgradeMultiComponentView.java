package com.dji.industry.pilot.upgrade2.firmware.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.coordinatorlayout.widget.ViewGroupUtils;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.dji.industry.pilot.upgrade2.firmware.adapters.ComponentItemAdapter;
import com.dji.industry.pilot.upgrade2.model.UpElement.FirmwareInfo;
import com.dji.industry.pilot.upgrade2.model.UpElement;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class FirmwareUpgradeMultiComponentView extends FirmwareUpgradeComponentView {
    private static final String TAG;
    private ComponentItemAdapter gBJ;
    private ConstraintSet gBK;
    private List gBs;
    private Disposable gxI;
    View mArrow;
    private CompositeDisposable mCompositeDisposable;
    FirmwareUpgradeReleaseNoteRetryView mFirmwareUpgradeReleaseNoteRetryView;
    RecyclerView mRecyclerView;
    NestedScrollView mReleaseNoteScrollView;
    TextView mReleaseNoteTv;
    ConstraintLayout mRootView;
    private Rect mTempRect;
    TextView mTipsTv;
    TextView mVersionSizeTv;
    TextView mVersionTitleTv;
    TextView mVersionTv;

    static {
    }

    public FirmwareUpgradeMultiComponentView(Context context0) {
        this(context0, null);
    }

    public FirmwareUpgradeMultiComponentView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public FirmwareUpgradeMultiComponentView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kk(View view0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpElement upElement0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareInfo upElement$FirmwareInfo0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpElement upElement0, View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpElement upElement0, int v, View view0) {
        this.Kk(view0, v);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpElement upElement0, Throwable throwable0) throws Exception {
    }

    private void bJ(View view0) {
        ViewGroupUtils.getDescendantRect(this.mRootView, view0, this.mTempRect);
        LayoutParams constraintLayout$LayoutParams0 = (LayoutParams)this.mArrow.getLayoutParams();
        constraintLayout$LayoutParams0.leftMargin = this.mTempRect.centerX() - this.mArrow.getMeasuredWidth() / 2 - this.mReleaseNoteScrollView.getLeft();
        this.mArrow.setLayoutParams(constraintLayout$LayoutParams0);
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.view.FirmwareUpgradeComponentView
    public void cX(List list0) {
    }

    public static void lambda$-0cVhIKzX1SX-MuVObV6LZ5rTFU(FirmwareUpgradeMultiComponentView firmwareUpgradeMultiComponentView0, View view0) {
    }

    public static void lambda$08NHgupVVnvUcCFRC56K1hFvGzw(FirmwareUpgradeMultiComponentView firmwareUpgradeMultiComponentView0, UpElement upElement0, int v, View view0) {
    }

    public static void lambda$7E7By4AEQ1vm3QIbakQquC76yL4(FirmwareUpgradeMultiComponentView firmwareUpgradeMultiComponentView0, UpElement upElement0, Throwable throwable0) {
    }

    public static void lambda$AvAG-qudmXYdbllqXyR2fxOoAPs(FirmwareUpgradeMultiComponentView firmwareUpgradeMultiComponentView0, UpElement upElement0, View view0) {
        firmwareUpgradeMultiComponentView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upElement0, view0);
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }
}

