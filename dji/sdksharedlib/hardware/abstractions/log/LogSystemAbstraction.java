package dji.sdksharedlib.hardware.abstractions.log;

import dji.common.error.DJIDiagnosticError;
import dji.common.log.FTPStatus;
import dji.common.log.LogCmdReceiver;
import dji.common.log.LogCompressProgressModel;
import dji.common.log.LogExportSelect;
import dji.common.log.LogPushInfoRequest;
import dji.common.logics.warningstatuslogic.WarningStatusLogic;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetPushLogExportProgress;
import dji.midware.data.model.P3.DataCommonGetPushLogInfoRequest;
import dji.midware.data.model.P3.DataCommonSetLogExportStatus;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class LogSystemAbstraction extends DJISDKCacheHWAbstraction {
    @Action("CloseFTPPort")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, LogCmdReceiver logCmdReceiver0) {
        new DataCommonSetLogExportStatus().LB(FTPStatus.CLOSE.value()).cz(logCmdReceiver0.getReceiverType(), logCmdReceiver0.getReceiverId()).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final LogSystemAbstraction maX;
            final InnerCallback val$callback;

            {
                LogSystemAbstraction.this = logSystemAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, LogCmdReceiver logCmdReceiver0) {

        class dji.sdksharedlib.hardware.abstractions.log.LogSystemAbstraction.2 implements DJIDataCallBack {
            final LogSystemAbstraction maX;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.log.LogSystemAbstraction.2(LogSystemAbstraction logSystemAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private LogCompressProgressModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCommonGetPushLogExportProgress dataCommonGetPushLogExportProgress0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, LogCmdReceiver logCmdReceiver0) {

        class dji.sdksharedlib.hardware.abstractions.log.LogSystemAbstraction.1 implements DJIDataCallBack {
            final LogSystemAbstraction maX;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.log.LogSystemAbstraction.1(LogSystemAbstraction logSystemAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, LogExportSelect logExportSelect0) {

        class dji.sdksharedlib.hardware.abstractions.log.LogSystemAbstraction.4 implements DJIDataCallBack {
            final LogSystemAbstraction maX;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.log.LogSystemAbstraction.4(LogSystemAbstraction logSystemAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Action("PushLogInfoRequest")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, LogPushInfoRequest logPushInfoRequest0) {
        DataCommonGetPushLogInfoRequest.getInstance().setIp(logPushInfoRequest0.getIp()).setDomain(logPushInfoRequest0.getDomain()).setKey(logPushInfoRequest0.getKey()).setValue_len(logPushInfoRequest0.getValue_len()).setValue(logPushInfoRequest0.getValue()).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final LogSystemAbstraction maX;
            final InnerCallback val$callback;

            {
                LogSystemAbstraction.this = logSystemAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, DJIDiagnosticError.getError(ccode0.relValue()));
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                this.val$callback.onSuccess(object0);
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
        WarningStatusLogic.getInstance().destroy();
        DJIEventBusUtil.fj(this);
        super.destroy();
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCommonGetPushLogExportProgress dataCommonGetPushLogExportProgress0) {
        if(!DataCommonGetPushLogExportProgress.getInstance().isGetted()) {
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCommonGetPushLogExportProgress0), "ExportProgress");
    }
}

