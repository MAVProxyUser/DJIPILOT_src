package com.dji.industry.pilot.manualflight.livevideo.widgets.payload;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import butterknife.ButterKnife;
import com.dji.industry.pandora.media.MediaFetcher;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.payload.PayloadWidget;
import java.util.Map;

public class PayloadListWidget extends LinearLayout {
    private MediaFetcher cRw;
    private Map fmd;
    private boolean fme;
    private PayloadWidget fmm;
    LinearLayout mPayLoadLayout;

    public PayloadListWidget(Context context0) {
    }

    public PayloadListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public PayloadListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void atQ() {
    }

    private void bjc() {
    }

    private void init(Context context0) {
        LayoutInflater.from(context0).inflate(0x7F0D023E, this);  // layout:payload_list_setting
        ButterKnife.bind(this);
        RxBus.aWN().register(this);
        this.atQ();
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onPayloadListEvent(PayloadWidget payloadWidget0) {
    }

    @Subscribe(tags = {@Tag("tag_payload_mediafetcher")}, thread = EventThread.MAIN_THREAD)
    public void onPayloadMediaFetcherEvent(MediaFetcher mediaFetcher0) {
        this.cRw = mediaFetcher0;
        this.bjc();
    }

    @Subscribe(tags = {@Tag("tag_show_payload_list_widget")}, thread = EventThread.MAIN_THREAD)
    public void onShowPayloadListEvent(Boolean boolean0) {
        this.setVisibility((boolean0.booleanValue() ? 0 : 8));
    }
}

