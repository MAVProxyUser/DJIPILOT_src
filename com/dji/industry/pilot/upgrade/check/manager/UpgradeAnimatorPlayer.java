package com.dji.industry.pilot.upgrade.check.manager;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.os.Handler;
import android.widget.ImageView;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

public class UpgradeAnimatorPlayer {
    static class MyFrame {
        int duration;
        int gth;
        public SoftReference gti;
        private BitmapFactory.Options gtj;

        private MyFrame() {
        }

        MyFrame(com.dji.industry.pilot.upgrade.check.manager.UpgradeAnimatorPlayer.1 upgradeAnimatorPlayer$10) {
        }

        public Bitmap Mmmmmmmmmmm(Context context0) {
        }
    }

    private boolean fTb;
    private Runnable gtc;
    private int gtd;
    private boolean gte;
    private int gtf;
    private ArrayList gtg;
    private Context mContext;
    private Handler mHandler;
    private ImageView mImageView;

    public void Wwwwwwwwwwwwwwwwwwwwww(ImageView imageView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MyFrame upgradeAnimatorPlayer$MyFrame0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Runnable runnable0) {
    }

    public void destroy() {
    }

    public static void lambda$vL9cBNoHgNNEJhzJxbJYLJGKwH4(UpgradeAnimatorPlayer upgradeAnimatorPlayer0, MyFrame upgradeAnimatorPlayer$MyFrame0, int v) {
    }

    private void lr(int v) {
        this.reset();
        XmlResourceParser xmlResourceParser0 = this.mContext.getResources().getXml(v);
        try {
            int v1 = xmlResourceParser0.getEventType();
        label_3:
            switch(v1) {
                case 1: {
                    break;
                }
                case 2: {
                    int v2 = 0;
                    if(xmlResourceParser0.getName().equals("item")) {
                        MyFrame upgradeAnimatorPlayer$MyFrame0 = new MyFrame(null);
                        while(v2 < xmlResourceParser0.getAttributeCount()) {
                            if(xmlResourceParser0.getAttributeName(v2).equals("drawable")) {
                                upgradeAnimatorPlayer$MyFrame0.gth = Integer.parseInt(xmlResourceParser0.getAttributeValue(v2).substring(1));
                            }
                            else if(xmlResourceParser0.getAttributeName(v2).equals("duration")) {
                                upgradeAnimatorPlayer$MyFrame0.duration = xmlResourceParser0.getAttributeIntValue(v2, 1000);
                            }
                            ++v2;
                        }
                        this.gtg.add(upgradeAnimatorPlayer$MyFrame0);
                    }
                    else if(xmlResourceParser0.getName().equals("animation-list")) {
                        while(v2 < xmlResourceParser0.getAttributeCount()) {
                            if(xmlResourceParser0.getAttributeName(v2).equals("oneshot")) {
                                this.gte = xmlResourceParser0.getAttributeBooleanValue(v2, true);
                            }
                            ++v2;
                        }
                    }
                    v1 = xmlResourceParser0.next();
                    goto label_3;
                }
                default: {
                    v1 = xmlResourceParser0.next();
                    goto label_3;
                }
            }
        }
        catch(XmlPullParserException | IOException iOException0) {
            iOException0.printStackTrace();
        }
        this.gtf = this.gtg.size();
    }

    private void reset() {
    }

    public void resume() {
    }

    private void start(int v) {
        this.gtd = v;
        MyFrame upgradeAnimatorPlayer$MyFrame0 = (MyFrame)this.gtg.get(v);
        this.mImageView.setImageBitmap(upgradeAnimatorPlayer$MyFrame0.Mmmmmmmmmmm(this.mImageView.getContext()));
        this.mImageView.setTag(Integer.valueOf(upgradeAnimatorPlayer$MyFrame0.gth));
        int v1 = this.gte ? v + 1 : (v + 1) % this.gtf;
        if(v1 < this.gtf) {
            this.mHandler.postDelayed(new -..Lambda.UpgradeAnimatorPlayer.vL9cBNoHgNNEJhzJxbJYLJGKwH4(this, upgradeAnimatorPlayer$MyFrame0, v1), ((long)upgradeAnimatorPlayer$MyFrame0.duration));
            return;
        }
        Runnable runnable0 = this.gtc;
        if(runnable0 != null) {
            runnable0.run();
        }
    }

    public boolean stop() {
    }

    class com.dji.industry.pilot.upgrade.check.manager.UpgradeAnimatorPlayer.1 {
    }

}

