package com.bumptech.glide.request.target;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.bumptech.glide.request.animation.GlideAnimation;

public class AppWidgetTarget extends SimpleTarget {
    private final ComponentName OA;
    private final int[] bBq;
    private final RemoteViews bBr;
    private final int bBs;
    private final Context context;

    public AppWidgetTarget(Context context0, RemoteViews remoteViews0, int v, int v1, int v2, ComponentName componentName0) {
        super(v1, v2);
        if(context0 != null) {
            if(componentName0 != null) {
                if(remoteViews0 != null) {
                    this.context = context0;
                    this.bBr = remoteViews0;
                    this.bBs = v;
                    this.OA = componentName0;
                    this.bBq = null;
                    return;
                }
                throw new NullPointerException("RemoteViews object can not be null!");
            }
            throw new NullPointerException("ComponentName can not be null!");
        }
        throw new NullPointerException("Context can not be null!");
    }

    public AppWidgetTarget(Context context0, RemoteViews remoteViews0, int v, int v1, int v2, int[] arr_v) {
    }

    public AppWidgetTarget(Context context0, RemoteViews remoteViews0, int v, ComponentName componentName0) {
    }

    public AppWidgetTarget(Context context0, RemoteViews remoteViews0, int v, int[] arr_v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, GlideAnimation glideAnimation0) {
    }

    @Override  // com.bumptech.glide.request.target.Target
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, GlideAnimation glideAnimation0) {
    }

    private void update() {
        AppWidgetManager appWidgetManager0 = AppWidgetManager.getInstance(this.context);
        ComponentName componentName0 = this.OA;
        if(componentName0 != null) {
            appWidgetManager0.updateAppWidget(componentName0, this.bBr);
            return;
        }
        appWidgetManager0.updateAppWidget(this.bBq, this.bBr);
    }
}

