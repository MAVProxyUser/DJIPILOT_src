package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageButton;
import java.lang.ref.WeakReference;

public class LongClickButton extends AppCompatImageButton {
    static class LongClickHandler extends Handler {
        private WeakReference dxY;

        LongClickHandler(LongClickButton longClickButton0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    public interface LongClickRepeatListener {
        void repeatAction();
    }

    class LongClickThread implements Runnable {
        final LongClickButton fVK;
        private int num;

        private LongClickThread(LongClickButton longClickButton0) {
        }

        LongClickThread(LongClickButton longClickButton0, com.dji.industry.pilot.missionflight.waypoint.widget.LongClickButton.1 longClickButton$10) {
        }

        @Override
        public void run() {
            while(this.fVK.isPressed()) {
                ++this.num;
                if(this.num % 5 == 0) {
                    this.fVK.fVJ.sendEmptyMessage(1);
                }
                SystemClock.sleep(this.fVK.fVI / 5L);
            }
        }
    }

    private static final int fVG;
    private LongClickRepeatListener fVH;
    private long fVI;
    private LongClickHandler fVJ;

    public LongClickButton(Context context0) {
    }

    public LongClickButton(Context context0, AttributeSet attributeSet0) {
    }

    public LongClickButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    static LongClickRepeatListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongClickButton longClickButton0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongClickRepeatListener longClickButton$LongClickRepeatListener0, long v) {
        this.fVH = longClickButton$LongClickRepeatListener0;
        this.fVI = v;
    }

    private boolean bk(View view0) {
        new Thread(new LongClickThread(this, null)).start();
        return true;
    }

    private void init() {
    }

    public static boolean lambda$m8Gbr-4NoWflBpKmHxNDl1DICO0(LongClickButton longClickButton0, View view0) {
    }

    public void setLongClickRepeatListener(LongClickRepeatListener longClickButton$LongClickRepeatListener0) {
    }

    class com.dji.industry.pilot.missionflight.waypoint.widget.LongClickButton.1 {
    }

}

