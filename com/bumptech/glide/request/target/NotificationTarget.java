package com.bumptech.glide.request.target;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.bumptech.glide.request.animation.GlideAnimation;

public class NotificationTarget extends SimpleTarget {
    private final RemoteViews bBr;
    private final int bBs;
    private final int bBv;
    private final Notification bBw;
    private final Context context;

    public NotificationTarget(Context context0, RemoteViews remoteViews0, int v, int v1, int v2, Notification notification0, int v3) {
    }

    public NotificationTarget(Context context0, RemoteViews remoteViews0, int v, Notification notification0, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, GlideAnimation glideAnimation0) {
    }

    @Override  // com.bumptech.glide.request.target.Target
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, GlideAnimation glideAnimation0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Bitmap)object0), glideAnimation0);
    }

    private void update() {
    }
}

