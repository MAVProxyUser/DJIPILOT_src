package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Map;

public class StateView extends FrameLayout {
    public interface OnInflateListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State arg1, View arg2);
    }

    public interface OnStateChangeListener {
        void onStateChange(State arg1, View arg2, State arg3, View arg4);
    }

    public static class State {
        private int coQ;

        public State(int v) {
        }

        public int Tg() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }
    }

    public static class StateBuilder {
        private int coQ;

        public State Th() {
            return new State(this.coQ);
        }

        public StateBuilder iO(int v) {
        }
    }

    private static final String TAG;
    public static final State coL;
    private Map coM;
    private OnInflateListener coN;
    private OnStateChangeListener coO;
    private State coP;

    static {
    }

    public StateView(Context context0) {
    }

    public StateView(Context context0, AttributeSet attributeSet0) {
    }

    public StateView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public StateView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State stateView$State0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State stateView$State0) {
    }

    public OnInflateListener getOnInflateListener() {
    }

    public OnStateChangeListener getOnStateChangeListener() {
        return this.coO;
    }

    public void setOnInflateListener(OnInflateListener stateView$OnInflateListener0) {
    }

    public void setOnStateChangeListener(OnStateChangeListener stateView$OnStateChangeListener0) {
    }
}

