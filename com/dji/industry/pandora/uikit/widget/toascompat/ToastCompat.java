package com.dji.industry.pandora.uikit.widget.toascompat;

import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.view.View;
import android.widget.Toast;

public final class ToastCompat extends Toast {
    private final Toast cqF;

    private ToastCompat(Context context0, Toast toast0) {
    }

    public Toast Tv() {
    }

    public ToastCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BadTokenListener badTokenListener0) {
    }

    public static ToastCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CharSequence charSequence0, int v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Context context0) {
    }

    @Override  // android.widget.Toast
    public void cancel() {
    }

    @Override  // android.widget.Toast
    public int getDuration() {
    }

    @Override  // android.widget.Toast
    public int getGravity() {
    }

    @Override  // android.widget.Toast
    public float getHorizontalMargin() {
    }

    @Override  // android.widget.Toast
    public float getVerticalMargin() {
    }

    @Override  // android.widget.Toast
    public View getView() {
    }

    @Override  // android.widget.Toast
    public int getXOffset() {
        return this.cqF.getXOffset();
    }

    @Override  // android.widget.Toast
    public int getYOffset() {
    }

    @Override  // android.widget.Toast
    public static Toast makeText(Context context0, int v, int v1) throws Resources.NotFoundException {
        return ToastCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, context0.getResources().getText(v), v1);
    }

    @Override  // android.widget.Toast
    public void setDuration(int v) {
    }

    @Override  // android.widget.Toast
    public void setGravity(int v, int v1, int v2) {
    }

    @Override  // android.widget.Toast
    public void setMargin(float f, float f1) {
    }

    @Override  // android.widget.Toast
    public void setText(int v) {
        this.cqF.setText(v);
    }

    @Override  // android.widget.Toast
    public void setText(CharSequence charSequence0) {
    }

    @Override  // android.widget.Toast
    public void setView(View view0) {
    }

    @Override  // android.widget.Toast
    public void show() {
    }
}

