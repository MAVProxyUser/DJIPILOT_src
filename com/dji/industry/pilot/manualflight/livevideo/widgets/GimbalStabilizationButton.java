package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageButton;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.hwangjr.rxbus.RxBus;

public class GimbalStabilizationButton extends AppCompatImageButton {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GimbalStabilizationState extends Enum {
        public static final enum GimbalStabilizationState Close;
        public static final enum GimbalStabilizationState Normal;
        public static final enum GimbalStabilizationState Pause;
        private static final GimbalStabilizationState[] feA;
        private int value;

        static {
        }

        private GimbalStabilizationState(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static GimbalStabilizationState find(int v) {
        }

        public int value() {
        }

        public static GimbalStabilizationState valueOf(String s) {
            return (GimbalStabilizationState)Enum.valueOf(GimbalStabilizationState.class, s);
        }

        public static GimbalStabilizationState[] values() {
        }
    }

    private static final String TAG;
    public static final String few;
    private GimbalStabilizationState fex;
    private GimbalStabilizationState fey;

    public GimbalStabilizationButton(Context context0) {
        super(context0);
        this.fex = GimbalStabilizationState.Close;
        this.fey = GimbalStabilizationState.Close;
    }

    public GimbalStabilizationButton(Context context0, AttributeSet attributeSet0) {
    }

    public GimbalStabilizationButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType diagnostics$DiagnosticsType0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalStabilizationState gimbalStabilizationButton$GimbalStabilizationState0) {
    }

    public GimbalStabilizationState getCurState() {
    }

    private void ic(boolean z) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
        RxBus.aWN().unregister(this);
        super.onDetachedFromWindow();
    }

    public void onEventMultiGimbalStabilizationStateChanged(Integer integer0) {
    }

    public void onStabilizationStateChanged(GimbalStabilizationState gimbalStabilizationButton$GimbalStabilizationState0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.GimbalStabilizationButton.1 {
        static final int[] fez;

        static {
        }
    }

}

