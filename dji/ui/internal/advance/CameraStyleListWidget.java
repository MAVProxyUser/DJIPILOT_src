package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.PictureStylePreset;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.ui.R.id;
import dji.ui.R.string;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.base.HeaderTitleClient;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.StyleViewWidgetAppearances;

public class CameraStyleListWidget extends DULFrameLayoutWidget implements HeaderTitleClient {
    private static final String TAG;
    private int mAA;
    private int mAB;
    private TextView mAC;
    private TextView mAD;
    private TextView mAE;
    private DJIKey mAh;
    private PictureStylePreset mAi;
    private static final int[] mAj;
    private static final int mAk;
    private static final int mAl;
    private StyleViewWidgetAppearances mAm;
    private static final int mAn;
    private static final int mAo;
    private static final int mAp;
    private static final int mAq;
    private static final int mAr;
    private FrameLayout[] mAs;
    private View mAt;
    private View mAu;
    private View mAv;
    private FrameLayout mAw;
    private int mAx;
    private int mAy;
    private int mAz;
    private View.OnClickListener mvV;

    static {
    }

    public CameraStyleListWidget(Context context0) {
        super(context0, null, 0);
        this.mAA = -1;
        this.mAB = -1;
    }

    public CameraStyleListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraStyleListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illll(int v, int v1, int v2) {
    }

    private static String UD(int v) {
    }

    private void UE(int v) {
    }

    private static int UF(int v) {
    }

    private void UG(int v) {
    }

    @Override  // dji.ui.base.HeaderTitleClient
    public void Wwwwwwwwww(TextView textView0) {
        if(textView0 != null) {
            textView0.setText(string.camera_picture_style);
        }
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(dJIKey0.equals(this.mAh)) {
            this.dZn();
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStyleListWidget cameraStyleListWidget0) {
        cameraStyleListWidget0.dZo();
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStyleListWidget cameraStyleListWidget0) {
        return cameraStyleListWidget0.mAA;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStyleListWidget cameraStyleListWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStyleListWidget cameraStyleListWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStyleListWidget cameraStyleListWidget0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStyleListWidget cameraStyleListWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStyleListWidget cameraStyleListWidget0, int v) {
        cameraStyleListWidget0.UE(v);
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStyleListWidget cameraStyleListWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStyleListWidget cameraStyleListWidget0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PictureStylePreset settingsDefinitions$PictureStylePreset0) {

        class dji.ui.internal.advance.CameraStyleListWidget.2 implements SetCallback {
            final CameraStyleListWidget mAF;
            final PictureStylePreset mAG;

            dji.ui.internal.advance.CameraStyleListWidget.2(CameraStyleListWidget cameraStyleListWidget0, PictureStylePreset settingsDefinitions$PictureStylePreset0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                DJILog.d("DULCameraStyleListWidget", "Camera setting " + this.mAG + " successfully", new Object[0]);
            }
        }

    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    private void aJI() {
        this.mAs = new FrameLayout[CameraStyleListWidget.mAj.length];
        for(int v = 0; true; ++v) {
            int[] arr_v = CameraStyleListWidget.mAj;
            if(v >= arr_v.length) {
                break;
            }
            FrameLayout frameLayout0 = (FrameLayout)this.findViewById(arr_v[v]);
            frameLayout0.setOnClickListener(this.mvV);
            this.mAs[v] = frameLayout0;
        }
        this.mAC = (TextView)this.findViewById(id.camera_style_custom_item_sharpness);
        this.mAD = (TextView)this.findViewById(id.camera_style_custom_item_contrast);
        this.mAE = (TextView)this.findViewById(id.camera_style_custom_item_saturation);
        this.mAt = this.findViewById(id.camera_style_custom_sharpness);
        this.mAu = this.findViewById(id.camera_style_custom_contrast);
        this.mAv = this.findViewById(id.camera_style_custom_saturation);
        this.mAw = (FrameLayout)this.findViewById(id.camera_style_custom_layout);
        ImageView imageView0 = (ImageView)this.findViewById(id.custom_min_img);
        ImageView imageView1 = (ImageView)this.findViewById(id.custom_max_img);
        this.mAt.setOnClickListener(this.mvV);
        this.mAu.setOnClickListener(this.mvV);
        this.mAv.setOnClickListener(this.mvV);
        imageView0.setOnClickListener(this.mvV);
        imageView1.setOnClickListener(this.mvV);
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public boolean dXU() {
    }

    private void dZl() {
    }

    private void dZm() {

        class dji.ui.internal.advance.CameraStyleListWidget.1 implements View.OnClickListener {
            final CameraStyleListWidget mAF;

            dji.ui.internal.advance.CameraStyleListWidget.1(CameraStyleListWidget cameraStyleListWidget0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    private void dZn() {
    }

    private void dZo() {
    }

    private void dZp() {
    }

    private void dZq() {
    }

    private void dZr() {
    }

    static int[] dZs() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
        if(this.mAm == null) {
            this.mAm = new StyleViewWidgetAppearances();
        }
        return this.mAm;
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        super.initView(context0, attributeSet0, v);
        this.dZm();
        this.aJI();
        this.dZl();
    }
}

