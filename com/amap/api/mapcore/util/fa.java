package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.amap.api.maps.model.CameraPosition;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;

public class fa extends LinearLayout {
    Bitmap a;
    Bitmap b;
    Bitmap c;
    ImageView d;
    IAMapDelegate e;
    Matrix f;

    public fa(Context context0, IAMapDelegate iAMapDelegate0) {
        super(context0);
        this.f = new Matrix();
        this.e = iAMapDelegate0;
        try {
            this.c = eq.a(context0, "maps_dav_compass_needle_large.png");
            this.b = eq.a(this.c, m.a * 0.8f);
            this.c = eq.a(this.c, m.a * 0.7f);
            if(this.b != null && this.c != null) {
                this.a = Bitmap.createBitmap(this.b.getWidth(), this.b.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas0 = new Canvas(this.a);
                Paint paint0 = new Paint();
                paint0.setAntiAlias(true);
                paint0.setFilterBitmap(true);
                canvas0.drawBitmap(this.c, ((float)(this.b.getWidth() - this.c.getWidth())) / 2.0f, ((float)(this.b.getHeight() - this.c.getHeight())) / 2.0f, paint0);
                this.d = new ImageView(context0);
                this.d.setScaleType(ImageView.ScaleType.MATRIX);
                this.d.setImageBitmap(this.a);
                this.d.setClickable(true);
                this.b();
                this.d.setOnTouchListener(new View.OnTouchListener() {
                    final fa a;

                    @Override  // android.view.View$OnTouchListener
                    public boolean onTouch(View view0, MotionEvent motionEvent0) {
                        try {
                            if(!this.a.e.isMaploaded()) {
                                return false;
                            }
                            switch(motionEvent0.getAction()) {
                                case 0: {
                                    this.a.d.setImageBitmap(this.a.b);
                                    return false;
                                }
                                case 1: {
                                    break;
                                }
                                default: {
                                    return false;
                                }
                            }
                            this.a.d.setImageBitmap(this.a.a);
                            CameraPosition cameraPosition0 = this.a.e.getCameraPosition();
                            this.a.e.animateCamera(ah.a(new CameraPosition(cameraPosition0.target, cameraPosition0.zoom, 0.0f, 0.0f)));
                        }
                        catch(Throwable throwable0) {
                            hd.c(throwable0, "CompassView", "onTouch");
                            throwable0.printStackTrace();
                        }
                        return false;
                    }
                });
                this.addView(this.d);
                return;
            }
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "CompassView", "create");
            throwable0.printStackTrace();
            return;
        }
    }

    public void a() {
    }

    public void a(boolean z) {
        if(z) {
            this.setVisibility(0);
            this.b();
            return;
        }
        this.setVisibility(8);
    }

    public void b() {
    }
}

