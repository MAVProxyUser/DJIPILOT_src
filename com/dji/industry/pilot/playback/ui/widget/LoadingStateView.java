package com.dji.industry.pilot.playback.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pilot.playback.R.color;
import com.dji.industry.pilot.playback.R.id;
import com.dji.industry.pilot.playback.R.layout;
import com.dji.industry.pilot.playback.R.styleable;

public class LoadingStateView extends ConstraintLayout {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class State extends Enum {
        public static final enum State ERROR;
        public static final enum State LOADING;
        public static final enum State SUCCESS;
        private static final State[] gkZ;

        static {
        }

        private State(String s, int v) {
        }

        public static State valueOf(String s) {
        }

        public static State[] values() {
        }
    }

    private TextView gkW;
    private TextView gkX;
    private ImageView mIconView;
    private ProgressBar mProgressBar;

    public LoadingStateView(Context context0) {
    }

    public LoadingStateView(Context context0, AttributeSet attributeSet0) {
    }

    public LoadingStateView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        LayoutInflater.from(context0).inflate(layout.view_loading_state, this, true);
        this.gkW = (TextView)this.findViewById(id.state_text);
        this.mProgressBar = (ProgressBar)this.findViewById(id.progress_bar);
        this.mIconView = (ImageView)this.findViewById(id.error_icon);
        this.gkX = (TextView)this.findViewById(id.tips);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.LoadingStateView);
        int v1 = this.getResources().getColor(color.playback_text_secondary);
        int v2 = typedArray0.getColor(styleable.LoadingStateView_loadingTextColor, v1);
        this.gkW.setTextColor(v2);
        typedArray0.recycle();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State loadingStateView$State0, String s, int v) {
    }

    class com.dji.industry.pilot.playback.ui.widget.LoadingStateView.1 {
        static final int[] gkY;

        static {
            com.dji.industry.pilot.playback.ui.widget.LoadingStateView.1.gkY = new int[State.values().length];
            try {
                com.dji.industry.pilot.playback.ui.widget.LoadingStateView.1.gkY[State.SUCCESS.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.ui.widget.LoadingStateView.1.gkY[State.ERROR.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.ui.widget.LoadingStateView.1.gkY[State.LOADING.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

