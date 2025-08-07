package com.dji.industry.pilot.upgrade.check.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;

public class UpgradeSyncStepView extends LinearLayout {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Step extends Enum {
        public static final enum Step Done;
        public static final enum Step Later_upgrading;
        public static final enum Step Prev_upgrading;
        public static final enum Step Start;
        private static final Step[] gtv;

        static {
        }

        private Step(String s, int v) {
        }

        public static Step valueOf(String s) {
            return (Step)Enum.valueOf(Step.class, s);
        }

        public static Step[] values() {
        }
    }

    private ImageView gts;
    private ImageView gtt;

    public UpgradeSyncStepView(Context context0) {
    }

    public UpgradeSyncStepView(Context context0, AttributeSet attributeSet0) {
    }

    public UpgradeSyncStepView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void amQ() {
    }

    public void setSyncUpgradeStep(Step upgradeSyncStepView$Step0) {
    }

    class com.dji.industry.pilot.upgrade.check.widget.UpgradeSyncStepView.1 {
        static final int[] gtu;

        static {
        }
    }

}

