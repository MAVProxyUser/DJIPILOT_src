package com.dji.industry.pilot.missionflight.waypoint.precise;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager.widget.ViewPager;
import butterknife.OnClick;
import java.util.List;

public class PreciseMapPreview extends RelativeLayout {
    public interface SelectItemListener {
        void R(int arg1, int arg2);

        void onSelect(int arg1);
    }

    ImageView cropBtn;
    private PreciseMapPreviewAdapter fSt;
    private List fSu;
    private SelectItemListener fSv;
    TextView imageIndex;
    TextView pointIndex;
    ViewPager viewPager;
    ImageView zoomBtn;

    public PreciseMapPreview(Context context0) {
    }

    public PreciseMapPreview(Context context0, AttributeSet attributeSet0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseMapPreview preciseMapPreview0, int v) {
        preciseMapPreview0.tK(v);
    }

    private List bsZ() {
    }

    private void init() {

        class com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMapPreview.1 implements OnPageChangeListener {
            final PreciseMapPreview fSw;

            com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMapPreview.1(PreciseMapPreview preciseMapPreview0) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageScrollStateChanged(int v) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageScrolled(int v, float f, int v1) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageSelected(int v) {
                PreciseMapPreview.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fSw, v);
            }
        }

    }

    public static void lambda$jcXrXvan5yeCFAXX7VunsJwPZ2E(PreciseMapPreview preciseMapPreview0, int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @OnClick({0x7F0A0AA1})  // id:precise_preview_crop_btn
    public void onCropClick() {
        SelectItemListener preciseMapPreview$SelectItemListener0 = this.fSv;
        if(preciseMapPreview$SelectItemListener0 != null) {
            preciseMapPreview$SelectItemListener0.onSelect(this.viewPager.getCurrentItem());
        }
    }

    public void onZoomClick() {
    }

    public void setSelectItemListener(SelectItemListener preciseMapPreview$SelectItemListener0) {
    }

    private void tK(int v) {
    }

    private void tL(int v) {
    }
}

