package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageButton;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;

public class HotSpotButton extends AppCompatImageButton implements View.OnClickListener {
    private Presenter eWD;

    public HotSpotButton(Context context0) {
        this(context0, null);
    }

    public HotSpotButton(Context context0, AttributeSet attributeSet0) {
    }

    public HotSpotButton(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.setClickable(true);
        this.setOnClickListener(this);
        this.setImageResource(0x7F080815);  // drawable:selector_hot_spot
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMode leftActionBar$TrackingMode0) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    public void onEventHotSpotEnable(Object object0) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }
}

