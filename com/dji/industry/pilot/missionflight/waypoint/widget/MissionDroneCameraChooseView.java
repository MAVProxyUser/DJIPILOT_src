package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.View.OnDragListener;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import butterknife.ButterKnife;
import com.dji.industry.pilot.data.model.DroneCameraModel;
import com.dji.industry.pilot.data.model.DroneInfoModel;
import com.dji.industry.pilot.manualflight.livevideo.widgets.MultiGimbalView;
import com.dji.industry.pilot.missionflight.waypoint.setting.convertor.CameraTypeOption;
import dji.common.camera.SettingsDefinitions.CameraType;
import io.reactivex.disposables.Disposable;

public class MissionDroneCameraChooseView extends RelativeLayout {
    public interface CameraChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, CameraType arg2);

        void Z(int arg1, int arg2);

        void up(int arg1);
    }

    public class DragDeleteListener implements View.OnDragListener {
        final MissionDroneCameraChooseView fWD;

        protected DragDeleteListener(MissionDroneCameraChooseView missionDroneCameraChooseView0) {
        }

        @Override  // android.view.View$OnDragListener
        public boolean onDrag(View view0, DragEvent dragEvent0) {
            switch(dragEvent0.getAction()) {
                case 2: {
                    return true;
                }
                case 3: {
                    view0.setBackgroundColor(0xFFE70102);
                    view0.invalidate();
                    int v = Integer.parseInt(dragEvent0.getClipData().getItemAt(0).getText().toString());
                    MissionDroneCameraChooseView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fWD, v);
                    return true;
                }
                case 4: {
                    view0.setBackgroundColor(0xFFE70102);
                    view0.invalidate();
                    view0.setVisibility(8);
                    this.fWD.cameraDeleteView.startAnimation(AnimationUtils.loadAnimation(this.fWD.getContext(), 0x7F01003B));  // anim:slide_bottom_out
                    MissionDroneCameraChooseView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fWD);
                    return true;
                }
                case 5: {
                    view0.setBackgroundColor(0xFFD93035);
                    this.fWD.invalidate();
                    return true;
                }
                case 1: 
                case 6: {
                    view0.setBackgroundColor(0xFFE70102);
                    view0.invalidate();
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
    }

    public class DragEventListener implements View.OnDragListener {
        final MissionDroneCameraChooseView fWD;

        protected DragEventListener(MissionDroneCameraChooseView missionDroneCameraChooseView0) {
        }

        @Override  // android.view.View$OnDragListener
        public boolean onDrag(View view0, DragEvent dragEvent0) {
        }
    }

    MultiGimbalView camera1;
    MultiGimbalView camera2;
    MultiGimbalView camera3;
    ImageView cameraDeleteView;
    private Disposable csu;
    private boolean fWA;
    private CameraChangeListener fWB;
    private boolean fWC;
    private SparseArray fWu;
    private static final int fWv;
    private static final int fWw;
    private static final int fWx;
    private CameraTypeOption fWy;
    private MissionCameraChooseDialog fWz;

    public MissionDroneCameraChooseView(Context context0) {
    }

    public MissionDroneCameraChooseView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.fWu = new SparseArray();
        this.fWy = new CameraTypeOption();
    }

    public MissionDroneCameraChooseView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkk(DialogInterface dialogInterface0) {
        this.bvZ();
    }

    private void Kkkkk(View view0, int v) {
    }

    private void Ssss(Integer integer0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwww(int v, View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Integer integer0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionDroneCameraChooseView missionDroneCameraChooseView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionDroneCameraChooseView missionDroneCameraChooseView0, int v) {
        missionDroneCameraChooseView0.un(v);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionDroneCameraChooseView missionDroneCameraChooseView0, int v, int v1) {
    }

    private void Y(int v, int v1) {
    }

    public void bvY() {
        if(this.fWz != null && (this.fWz.isShowing())) {
            this.fWz.dismiss();
        }
    }

    private void bvZ() {
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
    }

    public static boolean lambda$I6ktZpRzZRhvFooJbC1e2t13E-g(MissionDroneCameraChooseView missionDroneCameraChooseView0, int v, View view0) {
    }

    public static void lambda$OwkrTAOiM5_2z_RYxu1PtqIwVDM(MissionDroneCameraChooseView missionDroneCameraChooseView0, DialogInterface dialogInterface0) {
    }

    public static void lambda$ir2XRzGwr-usEtWAdlU1VOWJqo8(MissionDroneCameraChooseView missionDroneCameraChooseView0, int v, Integer integer0) {
    }

    public void onChooseCamera(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable0 = this.csu;
        if(disposable0 != null) {
            disposable0.dispose();
            this.csu = null;
        }
        this.bvY();
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ButterKnife.bind(this);
        this.Kkkkk(this.camera1, 0);
        this.Kkkkk(this.camera2, 1);
        this.Kkkkk(this.camera3, 2);
        this.cameraDeleteView.setOnDragListener(new DragDeleteListener(this));
        this.bvZ();
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        this.getParent().requestDisallowInterceptTouchEvent(true);
        return super.onTouchEvent(motionEvent0);
    }

    public void setAdvanceSetting(boolean z) {
        this.fWC = z;
        if(z) {
            this.camera2.setVisibility(0);
            this.camera3.setVisibility(0);
            this.uo(1);
            this.uo(2);
            return;
        }
        this.camera2.setVisibility(8);
        this.camera3.setVisibility(8);
    }

    public void setCameraChangeListener(CameraChangeListener missionDroneCameraChooseView$CameraChangeListener0) {
    }

    public void setDroneInfo(DroneInfoModel droneInfoModel0) {
        this.fWu.clear();
        for(Object object0: droneInfoModel0.getCameras()) {
            DroneCameraModel droneCameraModel0 = (DroneCameraModel)object0;
            if(droneCameraModel0.getCameraIndex() == 0) {
                this.fWu.put(0, droneCameraModel0.getCameraName());
            }
            if(droneCameraModel0.getCameraIndex() == 1) {
                this.fWu.put(1, droneCameraModel0.getCameraName());
            }
            if(droneCameraModel0.getCameraIndex() != 2) {
                continue;
            }
            this.fWu.put(2, droneCameraModel0.getCameraName());
        }
        this.bvY();
        this.bvZ();
    }

    public void setTouchable(boolean z) {
    }

    private int um(int v) {
    }

    private void un(int v) {
    }

    private void uo(int v) {
    }
}

