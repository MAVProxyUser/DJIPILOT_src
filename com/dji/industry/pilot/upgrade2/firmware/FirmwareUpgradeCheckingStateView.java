package com.dji.industry.pilot.upgrade2.firmware;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

public class FirmwareUpgradeCheckingStateView extends ConstraintLayout {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class State extends Enum {
        public static final enum State CHECKING;
        public static final enum State IDEL;
        public static final enum State NEED_UPDATE;
        public static final enum State UP_TO_DATE;
        private static final State[] gBi;

        static {
        }

        private State(String s, int v) {
        }

        public static State valueOf(String s) {
        }

        public static State[] values() {
        }
    }

    private State gBg;
    View mArrow;
    ImageView mIcon;
    View mScrollUpTips;
    TextView mTextView;

    public FirmwareUpgradeCheckingStateView(Context context0) {
        this(context0, null);
    }

    public FirmwareUpgradeCheckingStateView(Context context0, AttributeSet attributeSet0) {
    }

    public FirmwareUpgradeCheckingStateView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void bLS() {
        if((this.mIcon.getDrawable() instanceof AnimationDrawable)) {
            ((AnimationDrawable)this.mIcon.getDrawable()).stop();
        }
    }

    public void setState(State firmwareUpgradeCheckingStateView$State0) {
    }

    class com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeCheckingStateView.1 {
        static final int[] gBh;

        static {
        }
    }

}

