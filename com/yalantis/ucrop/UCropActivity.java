package com.yalantis.ucrop;

import android.content.Intent;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.PorterDuff.Mode;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.TransformImageView.TransformImageListener;
import com.yalantis.ucrop.view.UCropView;
import com.yalantis.ucrop.view.widget.AspectRatioTextView;
import com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.ScrollingListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class UCropActivity extends AppCompatActivity {
    public @interface GestureTypes {
    }

    public static final int ALL;
    public static final int NONE;
    private static final String TAG;
    private static final int iNA;
    private static final int iNB;
    private String iNC;
    private int iND;
    private int iNE;
    private int iNF;
    private int iNG;
    private int iNH;
    private boolean iNI;
    private boolean iNJ;
    private UCropView iNK;
    private GestureCropImageView iNL;
    private OverlayView iNM;
    private ViewGroup iNN;
    private ViewGroup iNO;
    private ViewGroup iNP;
    private ViewGroup iNQ;
    private ViewGroup iNR;
    private ViewGroup iNS;
    private List iNT;
    private TextView iNU;
    private TextView iNV;
    private View iNW;
    private Bitmap.CompressFormat iNX;
    private int iNY;
    private int[] iNZ;
    public static final int iNv;
    public static final Bitmap.CompressFormat iNw;
    public static final int iNx;
    public static final int iNy;
    private static final int iNz;
    private TransformImageListener iOa;
    private final View.OnClickListener iOb;

    static {
    }

    private void EO(int v) {
    }

    private void EP(int v) {
    }

    private void EQ(int v) {
    }

    private void Kkkkkkkkkkkkkkkkkkkk(Intent intent0) {
        int v = intent0.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList arrayList0 = intent0.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
        if(arrayList0 == null || (arrayList0.isEmpty())) {
            v = 2;
            arrayList0 = new ArrayList();
            arrayList0.add(new AspectRatio(null, 1.0f, 1.0f));
            arrayList0.add(new AspectRatio(null, 3.0f, 4.0f));
            arrayList0.add(new AspectRatio(this.getString(string.ucrop_label_original).toUpperCase(), 0.0f, 0.0f));
            arrayList0.add(new AspectRatio(null, 3.0f, 2.0f));
            arrayList0.add(new AspectRatio(null, 16.0f, 9.0f));
        }
        LinearLayout linearLayout0 = (LinearLayout)this.findViewById(id.layout_aspect_ratio);
        LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(0, -1);
        linearLayout$LayoutParams0.weight = 1.0f;
        for(Object object0: arrayList0) {
            FrameLayout frameLayout0 = (FrameLayout)this.getLayoutInflater().inflate(layout.ucrop_aspect_ratio, null);
            frameLayout0.setLayoutParams(linearLayout$LayoutParams0);
            AspectRatioTextView aspectRatioTextView0 = (AspectRatioTextView)frameLayout0.getChildAt(0);
            aspectRatioTextView0.setActiveColor(this.iNF);
            aspectRatioTextView0.setAspectRatio(((AspectRatio)object0));
            linearLayout0.addView(frameLayout0);
            this.iNT.add(frameLayout0);
        }
        ((ViewGroup)this.iNT.get(v)).setSelected(true);
        for(Object object1: this.iNT) {
            ((ViewGroup)object1).setOnClickListener(new View.OnClickListener() {
                final UCropActivity iOc;

                @Override  // android.view.View$OnClickListener
                public void onClick(View view0) {
                }
            });
        }
    }

    private void Kkkkkkkkkkkkkkkkkkkkk(Intent intent0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(Intent intent0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(Intent intent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UCropActivity uCropActivity0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UCropActivity uCropActivity0) {
        return uCropActivity0.iNT;
    }

    static GestureCropImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UCropActivity uCropActivity0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UCropActivity uCropActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UCropActivity uCropActivity0, int v) {
        uCropActivity0.EP(v);
    }

    static UCropView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UCropActivity uCropActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UCropActivity uCropActivity0, float f) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UCropActivity uCropActivity0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UCropActivity uCropActivity0, boolean z) {
        uCropActivity0.iNJ = z;
        return z;
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, float f, int v, int v1) {
    }

    protected void ad(Throwable throwable0) {
    }

    private void cLD() {
    }

    private void cLE() {
        this.iNK = (UCropView)this.findViewById(id.ucrop);
        this.iNL = this.iNK.getCropImageView();
        this.iNM = this.iNK.getOverlayView();
        this.iNL.setTransformImageListener(this.iOa);
        ((ImageView)this.findViewById(id.image_view_logo)).setColorFilter(this.iNH, PorterDuff.Mode.SRC_ATOP);
    }

    private void cLF() {
    }

    private void cLG() {

        class com.yalantis.ucrop.UCropActivity.4 implements View.OnClickListener {
            final UCropActivity iOc;

            com.yalantis.ucrop.UCropActivity.4(UCropActivity uCropActivity0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.yalantis.ucrop.UCropActivity.5 implements View.OnClickListener {
            final UCropActivity iOc;

            com.yalantis.ucrop.UCropActivity.5(UCropActivity uCropActivity0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.yalantis.ucrop.UCropActivity.3 implements ScrollingListener {
            final UCropActivity iOc;

            com.yalantis.ucrop.UCropActivity.3(UCropActivity uCropActivity0) {
            }

            @Override  // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView$ScrollingListener
            public void cLN() {
            }

            @Override  // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView$ScrollingListener
            public void cLO() {
            }

            @Override  // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView$ScrollingListener
            public void onScroll(float f, float f1) {
            }
        }

    }

    private void cLH() {

        class com.yalantis.ucrop.UCropActivity.6 implements ScrollingListener {
            final UCropActivity iOc;

            com.yalantis.ucrop.UCropActivity.6(UCropActivity uCropActivity0) {
            }

            @Override  // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView$ScrollingListener
            public void cLN() {
            }

            @Override  // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView$ScrollingListener
            public void cLO() {
            }

            @Override  // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView$ScrollingListener
            public void onScroll(float f, float f1) {
            }
        }

    }

    private void cLI() {
        this.iNL.cm(-this.iNL.getCurrentAngle());
        this.iNL.cMh();
    }

    private void cLJ() {
    }

    private void cLK() {
    }

    protected void cLL() {

        class com.yalantis.ucrop.UCropActivity.8 implements BitmapCropCallback {
            final UCropActivity iOc;

            com.yalantis.ucrop.UCropActivity.8(UCropActivity uCropActivity0) {
            }

            @Override  // com.yalantis.ucrop.callback.BitmapCropCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, int v, int v1) {
            }

            @Override  // com.yalantis.ucrop.callback.BitmapCropCallback
            public void ae(Throwable throwable0) {
            }
        }

    }

    private void cg(float f) {
    }

    private void ch(float f) {
        TextView textView0 = this.iNV;
        if(textView0 != null) {
            textView0.setText(String.format(Locale.getDefault(), "%d%%", ((int)(f * 100.0f))));
        }
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu0) {
    }

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
        if(menuItem0.getItemId() == id.menu_crop) {
            this.cLL();
            return super.onOptionsItemSelected(menuItem0);
        }
        if(menuItem0.getItemId() == 0x102002C) {
            this.onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem0);
    }

    @Override  // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu0) {
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public void onStop() {
    }

    private void setStatusBarColor(int v) {
    }

    class com.yalantis.ucrop.UCropActivity.7 implements View.OnClickListener {
        final UCropActivity iOc;

        com.yalantis.ucrop.UCropActivity.7(UCropActivity uCropActivity0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }
    }


    class com.yalantis.ucrop.UCropActivity.1 implements TransformImageListener {
        final UCropActivity iOc;

        com.yalantis.ucrop.UCropActivity.1(UCropActivity uCropActivity0) {
        }

        @Override  // com.yalantis.ucrop.view.TransformImageView$TransformImageListener
        public void U(float f) {
            this.iOc.ch(f);
        }

        @Override  // com.yalantis.ucrop.view.TransformImageView$TransformImageListener
        public void Wwwwwwwwwwwwwwwwwwww(Exception exception0) {
        }

        @Override  // com.yalantis.ucrop.view.TransformImageView$TransformImageListener
        public void cLM() {
        }

        @Override  // com.yalantis.ucrop.view.TransformImageView$TransformImageListener
        public void ci(float f) {
        }
    }

}

