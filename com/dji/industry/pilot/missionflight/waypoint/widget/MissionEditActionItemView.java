package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.dji.industry.pilot.data.cache.converter.PilotWaypointActionType;
import com.dji.industry.pilot.missionflight.waypoint.adapter.MissionEditActionItemModel;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.ActionConfig;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.internal.SlidingDialog;
import io.reactivex.disposables.Disposable;

public class MissionEditActionItemView extends LeftSliderToDeleteItemView implements LeftSlideToDeleteViewListener {
    public interface ValueChangeListener {
        void kp(String arg1);

        void z(float arg1);
    }

    LinearLayout actionContentLayout;
    View actionDeleteText;
    SeekbarEditorView actionParamLayout;
    TextView actionTags;
    TextView actionTitle;
    RelativeLayout actionTitleLayout;
    private static final String fWR;
    private ValueChangeListener fWS;
    private Disposable fWT;
    private MissionEditActionItemModel fWU;
    TextView mediaNameText;
    MissionActionPreciseInfoView preciseInfoView;

    public MissionEditActionItemView(Context context0) {
    }

    public MissionEditActionItemView(Context context0, AttributeSet attributeSet0) {
    }

    public MissionEditActionItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkkkk(Float float0) throws Exception {
    }

    private float M(float f) {
        return this.fWU == null || this.fWU.btC().buR() != PilotWaypointActionType.CAMERA_ZOOM ? f : f * this.fWU.btD().bva();
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionConfig actionConfig0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionEditActionItemModel missionEditActionItemModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.LeftSliderToDeleteItemView$LeftSlideToDeleteViewListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LeftSliderToDeleteItemView leftSliderToDeleteItemView0) {
        this.bvR();
    }

    static ValueChangeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionEditActionItemView missionEditActionItemView0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.LeftSliderToDeleteItemView$LeftSlideToDeleteViewListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LeftSliderToDeleteItemView leftSliderToDeleteItemView0) {
    }

    private void aQ(View view0) {
    }

    private void bm(View view0) {
    }

    private void kv(String s) {

        class com.dji.industry.pilot.missionflight.waypoint.widget.MissionEditActionItemView.1 implements OnEventListener {
            final SlidingDialog fWV;
            final MissionEditActionItemView fWW;

            com.dji.industry.pilot.missionflight.waypoint.widget.MissionEditActionItemView.1(SlidingDialog slidingDialog0) {
                MissionEditActionItemView.this = missionEditActionItemView0;
                this.fWV = slidingDialog0;
                super();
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

    public static void lambda$0DPOuD4xgktqEIxd4JKLu7SGu28(MissionEditActionItemView missionEditActionItemView0, Float float0) {
    }

    public static void lambda$dCDhUXZQLXa4qTRdErYkcf6MVNY(MissionEditActionItemView missionEditActionItemView0, View view0) {
    }

    public static void lambda$wBZN9rYZc0zzImjS43Rsiir_JjI(MissionEditActionItemView missionEditActionItemView0, View view0) {
        missionEditActionItemView0.bm(view0);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.fWT = this.actionParamLayout.getValueObservable().subscribe(new -..Lambda.MissionEditActionItemView.0DPOuD4xgktqEIxd4JKLu7SGu28(this));
        this.mediaNameText.setOnClickListener(new -..Lambda.MissionEditActionItemView.dCDhUXZQLXa4qTRdErYkcf6MVNY(this));
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    public void setOnValueChangedListener(ValueChangeListener missionEditActionItemView$ValueChangeListener0) {
        this.fWS = missionEditActionItemView$ValueChangeListener0;
    }
}

