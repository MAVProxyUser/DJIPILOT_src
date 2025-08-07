package dji.log;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.NumberPicker;
import android.widget.RadioButton;
import android.widget.RadioGroup.OnCheckedChangeListener;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCameraGetPushLog;
import dji.midware.data.model.P3.DataCenterGetPushLog;
import dji.midware.data.model.P3.DataFlycGetPushLog;
import dji.midware.data.model.P3.DataGimbalGetPushLog;
import dji.midware.data.model.P3.DataOsdGetPushLog;
import dji.midware.data.model.P3.DataRcGetPushLog;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class LogDialog extends Dialog {
    private RadioButton appButton;
    private RadioButton cameraButton;
    private RadioButton centerButton;
    private DeviceType deviceType;
    private RadioButton flycButton;
    private RadioButton gimbalButton;
    private Handler handler;
    private int mCheckedId;
    private boolean mClosed;
    private int mDisplayHeight;
    private ImageView mImgControl;
    private ImageView mImgLock;
    private boolean mLock;
    private TextView mLogView;
    private RadioGroup mRadioGroup;
    private int mScreenHeight;
    private int mScreenWidth;
    private ScrollView mScrollView;
    private Button mSetSreBtn;
    private NumberPicker mSreValue;
    private View.OnClickListener mWidgetClickListener;
    private RadioButton osdButton;
    private RadioButton rcButton;

    public LogDialog(Context context0) {
    }

    static NumberPicker access$000(LogDialog logDialog0) {
    }

    static int access$100(LogDialog logDialog0) {
        return logDialog0.mCheckedId;
    }

    static int access$102(LogDialog logDialog0, int v) {
    }

    static DeviceType access$202(LogDialog logDialog0, DeviceType deviceType0) {
        logDialog0.deviceType = deviceType0;
        return deviceType0;
    }

    static boolean access$300(LogDialog logDialog0) {
        return logDialog0.mClosed;
    }

    static boolean access$302(LogDialog logDialog0, boolean z) {
    }

    static int access$400(LogDialog logDialog0) {
    }

    static boolean access$500(LogDialog logDialog0) {
    }

    static boolean access$502(LogDialog logDialog0, boolean z) {
        logDialog0.mLock = z;
        return z;
    }

    static ScrollView access$600(LogDialog logDialog0) {
    }

    static RadioGroup access$700(LogDialog logDialog0) {
    }

    private RadioButton addButton(RadioButton radioButton0, DeviceType deviceType0, int v) {
    }

    private void addLog(DeviceType deviceType0, int v, String s) {
    }

    public DeviceType getDeviceType() {
        return this.deviceType;
    }

    private void init() {

        class dji.log.LogDialog.1 implements View.OnClickListener {
            dji.log.LogDialog.1(LogDialog logDialog0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class dji.log.LogDialog.2 implements RadioGroup.OnCheckedChangeListener {
            dji.log.LogDialog.2(LogDialog logDialog0) {
            }

            @Override  // android.widget.RadioGroup$OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup0, int v) {
            }
        }


        class dji.log.LogDialog.3 implements View.OnClickListener {
            dji.log.LogDialog.3(LogDialog logDialog0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    @Override  // android.app.Dialog
    public void onAttachedToWindow() {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushLog dataCameraGetPushLog0) {
    }

    public void onEvent3BackgroundThread(DataCenterGetPushLog dataCenterGetPushLog0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushLog dataFlycGetPushLog0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataGimbalGetPushLog dataGimbalGetPushLog0) {
        this.gimbalButton = this.addButton(this.gimbalButton, DeviceType.GIMBAL, 1);
        dataGimbalGetPushLog0.getType();
        dataGimbalGetPushLog0.getLog();
    }

    public void onEvent3BackgroundThread(DataOsdGetPushLog dataOsdGetPushLog0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushLog dataRcGetPushLog0) {
    }

    public void updateLog(String s) {
        this.mLogView.setText(s);
        if(!this.mLock) {
            this.mScrollView.fullScroll(130);
        }
    }

    class dji.log.LogDialog.4 implements Handler.Callback {
        dji.log.LogDialog.4() {
            LogDialog.this = logDialog0;
            super();
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }

}

