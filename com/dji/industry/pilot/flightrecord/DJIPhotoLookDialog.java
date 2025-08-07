package com.dji.industry.pilot.flightrecord;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import dji.publics.widget.djiviewpager.DJIViewPager;
import java.util.ArrayList;
import java.util.List;

public class DJIPhotoLookDialog extends BaseDialog {
    final class LoopAdapter extends PagerAdapter {
        final DJIPhotoLookDialog eyQ;

        private LoopAdapter(DJIPhotoLookDialog dJIPhotoLookDialog0) {
        }

        LoopAdapter(DJIPhotoLookDialog dJIPhotoLookDialog0, com.dji.industry.pilot.flightrecord.DJIPhotoLookDialog.1 dJIPhotoLookDialog$10) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
        }
    }

    static final class ViewHolder {
        public View eyR;
        public ImageView eyS;

        private ViewHolder() {
        }

        ViewHolder(com.dji.industry.pilot.flightrecord.DJIPhotoLookDialog.1 dJIPhotoLookDialog$10) {
        }
    }

    private static final boolean eyH;
    private float eyI;
    private TextView eyJ;
    private TextView eyK;
    private DJIViewPager eyL;
    private List eyM;
    private LoopAdapter eyN;
    private final ViewHolder[] eyO;
    private final int[] eyP;
    public int height;
    private TextView mTvTitle;
    public int width;

    public DJIPhotoLookDialog(Context context0) {
        super(context0, 0x7F120100);  // style:NoTitleDialog
        this.eyI = 0.0f;
        this.eyJ = null;
        this.eyK = null;
        this.mTvTitle = null;
        this.eyL = null;
        this.eyM = new ArrayList();
        this.eyN = null;
        this.eyO = new ViewHolder[4];
        this.eyP = new int[]{0x7F080A0A, 0x7F080A0A, 0x7F080A0A, 0x7F080A0A};  // drawable:v2_photo_editor_filter_photo_rise
        this.init();
    }

    public void Ccccccc(List list0) {
    }

    public void Cccccccccc(float f) {
    }

    static DJIViewPager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPhotoLookDialog dJIPhotoLookDialog0) {
    }

    static ViewHolder[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPhotoLookDialog dJIPhotoLookDialog0) {
    }

    static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPhotoLookDialog dJIPhotoLookDialog0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutInflater layoutInflater0) {
        for(int v = 0; v < this.eyO.length; ++v) {
            ViewHolder dJIPhotoLookDialog$ViewHolder0 = new ViewHolder(null);
            View view0 = layoutInflater0.inflate(0x7F0D0240, null);  // layout:photo_look_item
            dJIPhotoLookDialog$ViewHolder0.eyR = view0;
            dJIPhotoLookDialog$ViewHolder0.eyS = (ImageView)view0.findViewById(0x7F0A0A35);  // id:photo_look_item_img
            this.eyO[v] = dJIPhotoLookDialog$ViewHolder0;
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, boolean z, boolean z1) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPhotoLookDialog dJIPhotoLookDialog0) {
    }

    private void aPo() {
    }

    private void init() {

        class com.dji.industry.pilot.flightrecord.DJIPhotoLookDialog.1 implements View.OnClickListener {
            final DJIPhotoLookDialog eyQ;

            com.dji.industry.pilot.flightrecord.DJIPhotoLookDialog.1(DJIPhotoLookDialog dJIPhotoLookDialog0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
                this.eyQ.dismiss();
            }
        }


        class com.dji.industry.pilot.flightrecord.DJIPhotoLookDialog.2 implements OnPageChangeListener {
            final DJIPhotoLookDialog eyQ;

            com.dji.industry.pilot.flightrecord.DJIPhotoLookDialog.2(DJIPhotoLookDialog dJIPhotoLookDialog0) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageScrollStateChanged(int v) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageScrolled(int v, float f, int v1) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageSelected(int v) {
            }
        }

    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void onStart() {
    }

    @Override  // android.app.Dialog
    protected void onStop() {
    }
}

