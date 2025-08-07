package dji.publics.DJIObject;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.view.MotionEvent;
import android.view.Window;
import com.dji.frame.util.V_AppUtils.DJI_SYS_UI_EVENT;
import dji.thirdparty.afinal.FinalActivity;

public class DJIBaseActivityForVirtualKey extends FinalActivity {
    private Handler handler;
    protected boolean isVisible;
    protected Window lAC;

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Window window0) {
    }

    @Override  // android.app.Activity
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
    }

    public void onEventMainThread(DJI_SYS_UI_EVENT v_AppUtils$DJI_SYS_UI_EVENT0) {
        if(!this.isVisible) {
            return;
        }
        switch(v_AppUtils$DJI_SYS_UI_EVENT0) {
            case HIDE: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lAC);
                return;
            }
            case HIDE_DELAY: {
                this.handler.sendEmptyMessageDelayed(3, 2000L);
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.isVisible = false;
    }

    @Override  // android.app.Activity
    protected void onResume() {
    }

    @Override  // dji.thirdparty.afinal.FinalActivity
    public void setContentView(int v) {
    }

    class dji.publics.DJIObject.DJIBaseActivityForVirtualKey.1 implements Handler.Callback {
        final DJIBaseActivityForVirtualKey lAD;

        dji.publics.DJIObject.DJIBaseActivityForVirtualKey.1() {
            DJIBaseActivityForVirtualKey.this = dJIBaseActivityForVirtualKey0;
            super();
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }

}

