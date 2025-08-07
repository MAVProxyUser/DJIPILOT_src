package com.dji.industry.pilot.data.repository;

import android.content.Intent;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.exception.ComponentException;
import com.dji.industry.pilot.data.exception.DjiSdkErrorException;
import com.dji.industry.pilot.data.exception.UnavailableException;
import com.dji.industry.pilot.data.utils.MultiRcHelper;
import com.dji.industry.pilot.domain.model.CommonPosition;
import com.dji.industry.pilot.domain.model.CustomButtonTag;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.domain.model.RCMappingStyle;
import com.dji.industry.pilot.domain.model.RcAuthorizationInfo;
import com.dji.industry.pilot.domain.model.RcResponseForGimbalControl;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import com.dji.industry.pilot.domain.model.SecondaryDisplayMode;
import com.dji.industry.pilot.domain.model.SecondaryVideoFormat;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import dji.common.Stick;
import dji.common.error.DJIError;
import dji.common.remotecontroller.AircraftMappingStyle;
import dji.common.remotecontroller.AuthorizationInfo;
import dji.common.remotecontroller.ConnectToMasterResult;
import dji.common.remotecontroller.Credentials;
import dji.common.remotecontroller.CustomButtonTags;
import dji.common.remotecontroller.HardwareState.Button;
import dji.common.remotecontroller.HardwareState;
import dji.common.remotecontroller.Information;
import dji.common.remotecontroller.MasterSlaveState;
import dji.common.remotecontroller.PIPPosition;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import dji.common.remotecontroller.ProfessionalRC.CustomizableButton;
import dji.common.remotecontroller.ProfessionalRC.Event;
import dji.common.remotecontroller.RCMode;
import dji.common.remotecontroller.RCType;
import dji.common.remotecontroller.RequestGimbalControlResult;
import dji.common.remotecontroller.SecondaryVideoDisplayMode;
import dji.common.remotecontroller.SecondaryVideoOutputPort;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.KeyManager;
import dji.keysdk.ProductKey;
import dji.keysdk.RemoteControllerKey;
import dji.keysdk.callback.KeyListener;
import dji.log.DJILog;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataGetPushMultiRcAuthOwnerStatus.RCModeChannel;
import dji.midware.data.model.P3.DataMultiRcControlAuthorityLostNotice.MultiRcLostNotice;
import dji.sdk.remotecontroller.RemoteController.MasterSearchingCallback;
import dji.sdk.remotecontroller.RemoteController;
import dji.sdk.remotecontroller.SmartEnterpriseRemoteController;
import io.reactivex.CompletableEmitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import javax.inject.Inject;

public class RemoteControllerDataRepository extends ComponentDataRepository implements RemoteControllerRepository {
    private static final String TAG;
    private CompositeDisposable cCd;
    private boolean cPP;
    private ButtonConfiguration cPQ;
    private boolean cPR;
    private boolean cPS;
    private boolean cPT;
    private boolean cPU;
    private long cPV;
    private long cPW;
    private long cPX;
    private long cPY;
    private CustomButtonTag cPZ;
    private int cQa;
    private Stick cQb;

    @Inject
    public RemoteControllerDataRepository() {
        this.cPP = true;
        this.cCd = new CompositeDisposable();
        this.cPR = false;
        this.cPS = false;
        this.cPT = false;
        this.cPU = false;
        this.cPV = 0L;
        this.cPW = 0L;
        this.cPX = 0L;
        this.cPY = 0L;
        this.cPZ = new CustomButtonTag(0, 0);
        this.cQa = 0;
        this.cQb = new Stick(0, 0);
    }

    private static void A(Object object0) throws Exception {
    }

    private static String B(Object object0) throws Exception {
        return (String)object0;
    }

    private static String C(Object object0) throws Exception {
    }

    private static Integer D(Object object0) throws Exception {
    }

    private static RCMappingStyle E(Object object0) throws Exception {
    }

    private void Illllllllllllllllllllllll(ObservableEmitter observableEmitter0) throws Exception {
        RemoteController remoteController0 = this.Wwww(observableEmitter0);
        if(remoteController0 == null) {
            return;
        }
        remoteController0.getAircraftMappingStyle(new CompletionCallbackWith(this, observableEmitter0));
    }

    private void Illlllllllllllllllllllllll(ObservableEmitter observableEmitter0) throws Exception {
        RemoteController remoteController0 = this.Wwww(observableEmitter0);
        if(remoteController0 != null) {
            remoteController0.startPairing(new CompletionCallback(this, observableEmitter0));
        }
    }

    private void Illllllllllllllllllllllllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Illlllllllllllllllllllllllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Illllllllllllllllllllllllllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Kk(ObservableEmitter observableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Kk(Integer integer0) {
    }

    private void Kkk(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Kkkk(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Kkkkk(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.2 implements dji.common.util.CommonCallbacks.CompletionCallbackWith {
            final ObservableEmitter cBN;
            final RemoteControllerDataRepository cQc;

            com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.2(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMode rCMode0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
                ComponentException componentException0 = new ComponentException(dJIError0.getDescription());
                this.cBN.onError(componentException0);
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    private static void Kkkkkk(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Kkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Kkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
        RemoteController remoteController0 = this.Wwww(observableEmitter0);
        if(remoteController0 != null) {
            observableEmitter0.onNext(Boolean.valueOf(remoteController0.isMasterSlaveModeSupported()));
            observableEmitter0.onComplete();
            return;
        }
        observableEmitter0.onError(new UnavailableException("remote controller is null"));
    }

    private void Kkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.4 implements dji.common.util.CommonCallbacks.CompletionCallbackWith {
            final ObservableEmitter cBN;
            final RemoteControllerDataRepository cQc;

            com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.4(ObservableEmitter observableEmitter0) {
                RemoteControllerDataRepository.this = remoteControllerDataRepository0;
                this.cBN = observableEmitter0;
                super();
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
                UnknownError unknownError0 = new UnknownError(dJIError0.getDescription());
                this.cBN.onError(unknownError0);
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
                this.onSuccess(((String)object0));
            }

            public void onSuccess(String s) {
            }
        }

    }

    private void Kkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.5 implements dji.common.util.CommonCallbacks.CompletionCallbackWith {
            final ObservableEmitter cBN;
            final RemoteControllerDataRepository cQc;

            com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.5(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
                this.onSuccess(((String)object0));
            }

            public void onSuccess(String s) {
            }
        }

    }

    private void Kkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.6 implements MasterSearchingCallback {
            final ObservableEmitter cBN;
            final RemoteControllerDataRepository cQc;

            com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.6(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.sdk.remotecontroller.RemoteController$MasterSearchingCallback
            public void onMasterListUpdate(Information[] arr_information) {
            }

            @Override  // dji.sdk.remotecontroller.RemoteController$MasterSearchingCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    private void Kkkkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.8 implements dji.common.util.CommonCallbacks.CompletionCallback {
            final ObservableEmitter cBN;
            final RemoteControllerDataRepository cQc;

            com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.8(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }


        class com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.9 implements dji.common.util.CommonCallbacks.CompletionCallbackWith {
            final ObservableEmitter cBN;
            final RemoteControllerDataRepository cQc;

            com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.9(ObservableEmitter observableEmitter0) {
                RemoteControllerDataRepository.this = remoteControllerDataRepository0;
                this.cBN = observableEmitter0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestGimbalControlResult requestGimbalControlResult0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Kkkkkkkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
        RemoteController remoteController0 = this.Wwww(observableEmitter0);
        if(remoteController0 != null) {
            if((remoteController0 instanceof SmartEnterpriseRemoteController)) {
                DJILog.saveLog("removeReceivedMultiRcSyncDataListener, addMultiRcDataCallback(null)", "MultiRcManager");
                ((SmartEnterpriseRemoteController)remoteController0).addMultiRcDataCallback(null);
                observableEmitter0.onNext(Boolean.valueOf(true));
                observableEmitter0.onComplete();
                return;
            }
            observableEmitter0.onError(new UnavailableException("multi rc is not supported!"));
            return;
        }
        observableEmitter0.onError(new UnavailableException("remote controller is null"));
    }

    private void Kkkkkkkkkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
        RemoteController remoteController0 = this.Wwww(observableEmitter0);
        if(remoteController0 != null) {
            remoteController0.releaseGimbalControl(new CompletionCallback(this, observableEmitter0));
            return;
        }
        observableEmitter0.onError(new UnavailableException("remote controller is null"));
    }

    private void Kkkkkkkkkkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
        RemoteController remoteController0 = this.Wwww(observableEmitter0);
        if(remoteController0 != null) {
            remoteController0.getSecondaryVideoOutputPort(new CompletionCallbackWith(this, observableEmitter0));
        }
    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
        RemoteController remoteController0 = this.Wwww(observableEmitter0);
        if(remoteController0 != null) {
            remoteController0.getSecondaryVideoOSDEnabled(new CompletionCallbackWith(this, observableEmitter0));
        }
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
        RemoteController remoteController0 = this.Wwww(observableEmitter0);
        if(remoteController0 != null) {
            remoteController0.getSecondaryVideoPIPPosition(new CompletionCallbackWith(this, observableEmitter0));
        }
    }

    private static void Kkkkkkkkkkkkkkkkkkkkkkkkkk(ObservableEmitter observableEmitter0) throws Exception {
    }

    private boolean Mm(Object object0) {
        if(!(object0 instanceof RCModeChannel)) {
            return false;
        }
        RemoteControllerMode remoteControllerMode0 = this.agy();
        switch(com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.10.cQd[((RCModeChannel)object0).ordinal()]) {
            case 1: {
                return remoteControllerMode0 == RemoteControllerMode.ChannelB || remoteControllerMode0 == RemoteControllerMode.SLAVE;
            }
            case 2: {
                return remoteControllerMode0 == RemoteControllerMode.ChannelA || remoteControllerMode0 == RemoteControllerMode.MASTER;
            }
            default: {
                return false;
            }
        }
    }

    private boolean Mmm(Object object0) {
    }

    private void Mmmm(Object object0) {
    }

    private static void Www(ObservableEmitter observableEmitter0) throws Exception {
    }

    private RemoteController Wwww(ObservableEmitter observableEmitter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) throws Exception {
    }

    static Stick Wwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) throws Exception {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, ObservableEmitter observableEmitter0) throws Exception {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0) {
        return remoteControllerDataRepository0.cPX;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
        if(dJIError0 == null) {
            observableEmitter0.onNext(Boolean.valueOf(true));
        }
        else {
            observableEmitter0.onError(new DjiSdkErrorException(dJIError0));
        }
        observableEmitter0.onComplete();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1) {
        if(boolean0 != null) {
            MultiRcAuthority.getInstance().setControlFlight(boolean0.booleanValue());
        }
        if(boolean1 != null) {
            boolean z = true;
            MultiRcAuthority.getInstance().setLockControlFlight((boolean1.booleanValue()) && (MultiRcAuthority.getInstance().Gz()));
            MultiRcAuthority multiRcAuthority0 = MultiRcAuthority.getInstance();
            if(!boolean1.booleanValue() || (MultiRcAuthority.getInstance().Gz())) {
                z = false;
            }
            multiRcAuthority0.setProhibitControlFlight(z);
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("downlayer: onControlFlightStateChanged: , push data (after check getRcMode()) = { ");
        if(boolean0 != null) {
            stringBuilder0.append(", control=");
            stringBuilder0.append(boolean0);
        }
        if(boolean1 != null) {
            stringBuilder0.append(", lock=");
            stringBuilder0.append(boolean1);
        }
        stringBuilder0.append(" }, getRcMode()=");
        stringBuilder0.append((this.agy() == null ? null : this.agy().name()));
        stringBuilder0.append(", result controlFlight = { control=");
        stringBuilder0.append(MultiRcAuthority.getInstance().Gz());
        stringBuilder0.append(", lock=");
        stringBuilder0.append(MultiRcAuthority.getInstance().aqh());
        stringBuilder0.append(", prohibit=");
        stringBuilder0.append(MultiRcAuthority.getInstance().aqi());
        stringBuilder0.append(" }");
        DJILog.saveLog(stringBuilder0.toString(), "MultiRcLog");
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, ObservableEmitter observableEmitter0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, ObservableEmitter observableEmitter0) throws Exception {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0, long v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyManager keyManager0, KeyListener keyListener0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteController remoteController0) throws Exception {
        remoteController0.setHardwareStateCallback(null);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0, boolean z) {
        remoteControllerDataRepository0.cPT = z;
        return z;
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0, long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition commonPosition0, ObservableEmitter observableEmitter0) throws Exception {
        RemoteController remoteController0 = this.Wwww(observableEmitter0);
        if(remoteController0 != null) {
            switch(com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.10.cQg[commonPosition0.ordinal()]) {
                case 1: {
                    remoteController0.getSecondaryVideoOSDTopMargin(new CompletionCallbackWith(this, observableEmitter0));
                    return;
                }
                case 2: {
                    remoteController0.getSecondaryVideoOSDLeftMargin(new CompletionCallbackWith(this, observableEmitter0));
                    return;
                }
                case 3: {
                    remoteController0.getSecondaryVideoOSDRightMargin(new CompletionCallbackWith(this, observableEmitter0));
                    return;
                }
                case 4: {
                    break;
                }
                default: {
                    return;
                }
            }
            remoteController0.getSecondaryVideoOSDBottomMargin(new CompletionCallbackWith(this, observableEmitter0));
            return;
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyManager keyManager0, KeyListener keyListener0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteController remoteController0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, Object object0, Object object1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ObservableEmitter observableEmitter0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0, boolean z) {
        remoteControllerDataRepository0.cPS = z;
        return z;
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition commonPosition0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0, int v) {
        remoteControllerDataRepository0.cQa = v;
        return v;
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0, long v) {
    }

    private static CommonPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PIPPosition pIPPosition0) throws Exception {
    }

    private static CustomButtonTag Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomButtonTags customButtonTags0) throws Exception {
        return new CustomButtonTag(customButtonTags0.getC1ButtonTag(), customButtonTags0.getC2ButtonTag(), customButtonTags0.getC3ButtonTag());
    }

    private static RCMappingStyle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftMappingStyle aircraftMappingStyle0) throws Exception {
    }

    private RemoteControllerMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCType rCType0) {
    }

    private static SecondaryDisplayMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryVideoDisplayMode secondaryVideoDisplayMode0) throws Exception {
        return SecondaryDisplayMode.find(secondaryVideoDisplayMode0.value());
    }

    private static SecondaryVideoFormat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.remotecontroller.SecondaryVideoFormat secondaryVideoFormat0) throws Exception {
        return SecondaryVideoFormat.find(secondaryVideoFormat0.value());
    }

    static Stick Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0, Stick stick0) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AuthorizationInfo authorizationInfo0) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Credentials credentials0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMode rCMode0, RemoteController remoteController0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryVideoOutputPort secondaryVideoOutputPort0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Button hardwareState$Button0, boolean z, CustomButtonTag customButtonTag0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0, Button hardwareState$Button0, int v, boolean z) {
        remoteControllerDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hardwareState$Button0, v, z);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0, HardwareState hardwareState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition commonPosition0, int v, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition commonPosition0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMappingStyle rCMappingStyle0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcResponseForGimbalControl rcResponseForGimbalControl0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryDisplayMode secondaryDisplayMode0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryVideoFormat secondaryVideoFormat0, boolean z, ObservableEmitter observableEmitter0) throws Exception {
        RemoteController remoteController0 = this.Wwww(observableEmitter0);
        if(remoteController0 != null) {
            if(secondaryVideoFormat0 == SecondaryVideoFormat.UNKNOWN) {
                observableEmitter0.onNext(Boolean.valueOf(false));
                observableEmitter0.onComplete();
                return;
            }
            dji.common.remotecontroller.SecondaryVideoFormat secondaryVideoFormat1 = dji.common.remotecontroller.SecondaryVideoFormat.find(secondaryVideoFormat0.value());
            if(z) {
                remoteController0.setSecondaryVideoOutputFormatForHDMI(secondaryVideoFormat1, new CompletionCallback(this, observableEmitter0));
                return;
            }
            remoteController0.setSecondaryVideoOutputFormatForSDI(secondaryVideoFormat1, new CompletionCallback(this, observableEmitter0));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AuthorizationInfo authorizationInfo0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Credentials credentials0, ObservableEmitter observableEmitter0) throws Exception {
        RemoteController remoteController0 = this.Wwww(observableEmitter0);
        if(remoteController0 != null) {
            remoteController0.connectToMaster(credentials0, new dji.common.util.CommonCallbacks.CompletionCallbackWith(observableEmitter0) {
                final ObservableEmitter cBN;
                final RemoteControllerDataRepository cQc;

                {
                    RemoteControllerDataRepository.this = remoteControllerDataRepository0;
                    this.cBN = observableEmitter0;
                    super();
                }

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectToMasterResult connectToMasterResult0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        observableEmitter0.onError(new UnavailableException("remote controller is null"));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Button hardwareState$Button0, int v, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HardwareState hardwareState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCModeChannel dataGetPushMultiRcAuthOwnerStatus$RCModeChannel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteController remoteController0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteController remoteController0, RCMode rCMode0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, RemoteController remoteController0, HardwareState hardwareState0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, RemoteController remoteController0, Information information0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, RemoteController remoteController0, MasterSlaveState masterSlaveState0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, Object object0, Object object1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, byte[] arr_b, RCType rCType0, RCType[] arr_rCType) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, short v1, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, short v1, short v2, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, CompletableEmitter completableEmitter0) throws Exception {
        Intent intent0 = new Intent();
        intent0.setAction("dji.intent.action.CHANGE_HDMI_STATE");
        intent0.putExtra("state", z);
        ServiceManager.getContext().sendBroadcast(intent0);
        completableEmitter0.onComplete();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode[] arr_remoteControllerMode, byte[] arr_b, ObservableEmitter observableEmitter0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0) {
        return remoteControllerDataRepository0.cPR;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerDataRepository remoteControllerDataRepository0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Event professionalRC$Event0) throws Exception {
    }

    private RCType[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode[] arr_remoteControllerMode) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition commonPosition0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition commonPosition0, int v) {
        return Observable.create(new -..Lambda.RemoteControllerDataRepository.t2rujIKa8pSCfYFNveFr4clvazY(this, commonPosition0, v)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMappingStyle rCMappingStyle0) {
        return Observable.create(new -..Lambda.RemoteControllerDataRepository.q9RB3YsVlsi6vjoerFJ2SI_vheo(this, rCMappingStyle0)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcAuthorizationInfo rcAuthorizationInfo0) {
        if(rcAuthorizationInfo0 == null) {
            return Observable.just(Boolean.valueOf(false));
        }
        String s = this.getDisplayName();
        LogUtil.d("connectToMaster", "displayName:" + s);
        if(!"Inspire2 Remote Controller".equalsIgnoreCase(s) && !"Cendence Remote Controller".equalsIgnoreCase(s)) {
            try {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Credentials(Integer.parseInt(rcAuthorizationInfo0.getId()), rcAuthorizationInfo0.getName(), rcAuthorizationInfo0.getCode()));
            }
            catch(Exception exception0) {
                return Observable.error(exception0);
            }
        }
        AuthorizationInfo authorizationInfo0 = new AuthorizationInfo();
        authorizationInfo0.setMasterId(rcAuthorizationInfo0.getId());
        authorizationInfo0.setAuthCode(rcAuthorizationInfo0.getCode());
        LogUtil.d("connectToMaster", "connectTo authInfo");
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(authorizationInfo0);
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcResponseForGimbalControl rcResponseForGimbalControl0) {
        return Observable.create(new -..Lambda.RemoteControllerDataRepository.GiiM0mUNsp1jArrLpHlicNOvtZU(this, rcResponseForGimbalControl0)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryDisplayMode secondaryDisplayMode0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomizableButton professionalRC$CustomizableButton0, ButtonAction professionalRC$ButtonAction0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerKey.create("set_single_config_of_professional_rc"), new Object[]{professionalRC$CustomizableButton0, professionalRC$ButtonAction0});
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, short v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, short v1) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, short v1, short v2) {
        return Observable.create(new -..Lambda.RemoteControllerDataRepository.-MqEP-b4YqcNtItN6Ph1syXNP4g(this, v, v1, v2)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, SecondaryVideoFormat secondaryVideoFormat0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, RemoteControllerMode[] arr_remoteControllerMode) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Zp() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Zq() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Zr() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable Zs() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable aco() {
        return Observable.create(new -..Lambda.RemoteControllerDataRepository.i8upCmtqGDEjXEBJP4oLZl7h2o4(this)).retryWhen(this.kt(3)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable adg() {
        return Observable.create(-..Lambda.RemoteControllerDataRepository.PkG2Qz_pH6ygdw2UbB4h6CqQba0.INSTANCE).subscribeOn(Schedulers.ekL()).onErrorReturnItem(Boolean.FALSE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable aed() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerKey.create("SerialNumber")).map(-..Lambda.RemoteControllerDataRepository.LXTQMdPg9IkvyPafXfrsOvzji4g.INSTANCE).retryWhen(this.kt(3));
    }

    private boolean agA() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agB() {

        class com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.3 implements ObservableOnSubscribe {
            final RemoteControllerDataRepository cQc;
            private Disposable cQh;

            com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.3(RemoteControllerDataRepository remoteControllerDataRepository0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, Object object0) throws Exception {
            }

            public static void lambda$eqwOAbT4eH7U9NImSe7WWciPip0(com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.3 remoteControllerDataRepository$30, ObservableEmitter observableEmitter0, Object object0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agC() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerKey.create("DisplayName"), true).map(-..Lambda.RemoteControllerDataRepository.fTGiYlVCHDf7lYbVIS_SkFeQgzg.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agD() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agE() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agF() {
        return Observable.create(new -..Lambda.RemoteControllerDataRepository.cM2booL-BNXIxCiKJFxKxGduwGk(this)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agG() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agH() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agI() {
        return Observable.create(new -..Lambda.RemoteControllerDataRepository.YlGMbx0jZVlGMFFFIPOB2xVE37E(this)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agJ() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agK() {
        return Observable.create(new -..Lambda.RemoteControllerDataRepository.s2K7hyZ2aWhzEEizxhZiNDnd19k(this)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agL() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agM() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agN() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agO() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agP() {
    }

    public Observable agQ() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agR() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agS() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agT() {
    }

    public Observable agU() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agV() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agW() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agX() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agY() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agZ() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agj() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agk() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agl() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agm() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agn() {
        return Observable.create(new -..Lambda.RemoteControllerDataRepository.xd1LLamCWwdtOo53dTNjKo-DjBE(this)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable ago() {
        return Observable.create(new -..Lambda.RemoteControllerDataRepository.wQ2ekjU0FJrFyw-MNfBYrjY4g9Y(this)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agp() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agq() {
        return Observable.create(new -..Lambda.RemoteControllerDataRepository.PS0hHFzGGEd2nXhcGlrlCBeugSk(this)).map(-..Lambda.RemoteControllerDataRepository.1a55t_LwHyOHAbi0eZa7Iwbd898.INSTANCE).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agr() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable ags() {

        class com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.1 implements Function {
            final RemoteControllerDataRepository cQc;

            com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.1(RemoteControllerDataRepository remoteControllerDataRepository0) {
            }

            public Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HardwareState hardwareState0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((HardwareState)object0));
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public void agt() {
        DJILog.saveLog(("refreshMultiRcState: cur rc is " + (this.agy() == null ? null : this.agy().name())), "MultiRcLog");
        RemoteControllerKey remoteControllerKey0 = RemoteControllerKey.create("MultiRcRcsCount");
        RemoteControllerKey remoteControllerKey1 = RemoteControllerKey.create("MultiRcAppsCount");
        RemoteControllerKey remoteControllerKey2 = RemoteControllerKey.create("MultiRcRcsOnlineState");
        RemoteControllerKey remoteControllerKey3 = RemoteControllerKey.create("MultiRcAppsOnlineState");
        FlightControllerKey flightControllerKey0 = FlightControllerKey.createFlightAssistantKey("MultiRcFlightControlAuthOwner");
        FlightControllerKey flightControllerKey1 = FlightControllerKey.createFlightAssistantKey("MultiRcFlightControlAuthLockState");
        RemoteControllerKey remoteControllerKey4 = RemoteControllerKey.create("MultiRcGimbalsControlAuthOwner");
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerKey0).subscribeOn(Schedulers.ekL()).subscribe(-..Lambda.RemoteControllerDataRepository.e3hDv6SRLOn7pqg-jwSnmflBC3Y.INSTANCE));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerKey0).subscribeOn(Schedulers.ekL()).subscribe(-..Lambda.RemoteControllerDataRepository.lH7J4h_mtSqr-J1JyfBgHbqWF0Q.INSTANCE));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerKey1).subscribeOn(Schedulers.ekL()).subscribe(-..Lambda.RemoteControllerDataRepository.KiFEu9uevgCWDfye3MNXSNOy66M.INSTANCE));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerKey2).subscribeOn(Schedulers.ekL()).subscribe(-..Lambda.RemoteControllerDataRepository.FGFjjFLBij9X8u90uah71RpxvB4.INSTANCE));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerKey3).subscribeOn(Schedulers.ekL()).subscribe(-..Lambda.RemoteControllerDataRepository.qByTL2H5L5-7XpL9PWca2W_j5F4.INSTANCE));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey0).subscribeOn(Schedulers.ekL()).subscribe(new -..Lambda.RemoteControllerDataRepository.f0akkqYSRoYUhJUuCoN-p35QL0c(this)));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey1).subscribeOn(Schedulers.ekL()).subscribe(new -..Lambda.RemoteControllerDataRepository.t4kfr4PtPdrmyfsPVUwSAzp3o2o(this)));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerKey4).subscribeOn(Schedulers.ekL()).subscribe(new -..Lambda.RemoteControllerDataRepository.s5JYImvWsBrM3wLHp8fx-Flhky4(this)));
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public void agu() {
        RemoteControllerKey remoteControllerKey0 = RemoteControllerKey.create("MultiRcRcsCount");
        RemoteControllerKey remoteControllerKey1 = RemoteControllerKey.create("MultiRcAppsCount");
        RemoteControllerKey remoteControllerKey2 = RemoteControllerKey.create("MultiRcRcsOnlineState");
        RemoteControllerKey remoteControllerKey3 = RemoteControllerKey.create("MultiRcAppsOnlineState");
        FlightControllerKey flightControllerKey0 = FlightControllerKey.createFlightAssistantKey("MultiRcFlightControlAuthOwner");
        FlightControllerKey flightControllerKey1 = FlightControllerKey.createFlightAssistantKey("MultiRcFlightControlAuthLockState");
        RemoteControllerKey remoteControllerKey4 = RemoteControllerKey.create("MultiRcGimbalsControlAuthOwner");
        RemoteControllerKey remoteControllerKey5 = RemoteControllerKey.create("Mode");
        ProductKey productKey0 = ProductKey.create("ModelName");
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerKey0).subscribeOn(Schedulers.ekL()).subscribe(-..Lambda.RemoteControllerDataRepository.uLx42j09PfR5R3T_MzWf-DZCHdc.INSTANCE));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerKey1).subscribeOn(Schedulers.ekL()).subscribe(-..Lambda.RemoteControllerDataRepository.1MXpW8_rwjug20ytoPfwReXndBk.INSTANCE));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerKey2).subscribeOn(Schedulers.ekL()).subscribe(-..Lambda.RemoteControllerDataRepository.FVrhn3a0ZXO0B3dAd42KO_VUROg.INSTANCE));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerKey3).subscribeOn(Schedulers.ekL()).subscribe(-..Lambda.RemoteControllerDataRepository.4nWtC7q48VHl7wQVIBEeHjKVIp0.INSTANCE));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey0).subscribeOn(Schedulers.ekL()).subscribe(new -..Lambda.RemoteControllerDataRepository.b-BjahzB0NXNWBfRGxnFvmPRJ08(this)));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey1).subscribeOn(Schedulers.ekL()).subscribe(new -..Lambda.RemoteControllerDataRepository.qr94Vtfxk-ip5UXBP3Ms7dLZg7Q(this)));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerKey4).subscribeOn(Schedulers.ekL()).subscribe(new -..Lambda.RemoteControllerDataRepository.s5JYImvWsBrM3wLHp8fx-Flhky4(this)));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(productKey0).subscribeOn(Schedulers.ekL()).subscribe(new -..Lambda.RemoteControllerDataRepository.0uVxu_3xMrMeVjj0PDIWsw3BvRU(this, productKey0)));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerKey5).subscribeOn(Schedulers.ekL()).subscribe(new -..Lambda.RemoteControllerDataRepository.sXPHckxyIpfTKX_7xYw7_Kc6KxU(this, productKey0)));
    }

    private void agv() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agw() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerKey.create("MultiRcAppsCount")).map(-..Lambda.RemoteControllerDataRepository.-1ivP2_kK8OuqWSGKEuMK7QTVss.INSTANCE).retryWhen(this.kt(3));
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable agx() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public RemoteControllerMode agy() {
    }

    private Observable agz() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable aha() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable ahb() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable ahc() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable ahd() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable ahe() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable ahf() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable ahg() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable ahh() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable bC(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable bD(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable bE(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable bF(boolean z) {
        return Observable.create(new -..Lambda.RemoteControllerDataRepository.U42NoYSvW-KK0_jod9HGE4MnkMY(this, z)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public void bG(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable bH(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable bI(boolean z) {
        return Observable.create(new -..Lambda.RemoteControllerDataRepository.fRbkjQK11bQF_zsRV8aWcljSnUU(this, z)).map(-..Lambda.RemoteControllerDataRepository.D4ziCm8PiC6Yo7_pt4jx8qsPgUM.INSTANCE).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable bJ(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable eZ(String s) {
    }

    private static Integer f(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable fa(String s) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable fb(String s) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable fc(String s) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable fd(String s) {
    }

    private static ObservableSource g(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public String getDisplayName() {
    }

    private void h(Object object0) throws Exception {
    }

    private static Event i(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public boolean isConnected() {
    }

    private static Boolean j(Object object0) throws Exception {
        return (Boolean)object0;
    }

    private static Boolean k(Object object0) throws Exception {
    }

    private static String l(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.RemoteControllerRepository
    public Observable la(int v) {
    }

    public static Integer lambda$-1ivP2_kK8OuqWSGKEuMK7QTVss(Object object0) {
    }

    public static void lambda$-IANFlmJBhaXz7-_9knaKuL8znY(RemoteControllerDataRepository remoteControllerDataRepository0, Credentials credentials0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$-MqEP-b4YqcNtItN6Ph1syXNP4g(RemoteControllerDataRepository remoteControllerDataRepository0, short v, short v1, short v2, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$0f25dGwZptmtqBMP_yHnQuRoUz4(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$0uVxu_3xMrMeVjj0PDIWsw3BvRU(RemoteControllerDataRepository remoteControllerDataRepository0, DJIKey dJIKey0, Object object0) {
    }

    public static void lambda$1MXpW8_rwjug20ytoPfwReXndBk(Object object0) {
        RemoteControllerDataRepository.s(object0);
    }

    public static CustomButtonTag lambda$1a55t_LwHyOHAbi0eZa7Iwbd898(CustomButtonTags customButtonTags0) {
    }

    public static boolean lambda$1o8k3FOh90uzdoL4ANN5h3qCwgQ(RemoteControllerDataRepository remoteControllerDataRepository0, Event professionalRC$Event0) {
    }

    public static Boolean lambda$2CuUTzR6S2qpFhrIAL4g5mkttas(Object object0) {
        return RemoteControllerDataRepository.k(object0);
    }

    public static Boolean lambda$38s7WXTLCQVv81y9oub8cQjBXRs(SecondaryVideoOutputPort secondaryVideoOutputPort0) {
    }

    public static void lambda$3hDp_qu65JfBRPgT6tmj7W8VAPw(RemoteControllerDataRepository remoteControllerDataRepository0, RemoteControllerMode[] arr_remoteControllerMode, byte[] arr_b, ObservableEmitter observableEmitter0) {
    }

    public static ObservableSource lambda$46dAox0nP9o7ywAWSbs1RvN3qxU(RemoteControllerDataRepository remoteControllerDataRepository0, RCMode rCMode0, RemoteController remoteController0) {
    }

    public static void lambda$4nWtC7q48VHl7wQVIBEeHjKVIp0(Object object0) {
    }

    public static Boolean lambda$4vfX5-OPvVlfwS256UPcoKK6oKA(Object object0) {
    }

    public static ObservableSource lambda$6Yp9SqHTU5GVawDQfow8eST2f3k(RemoteControllerDataRepository remoteControllerDataRepository0, DJIKey dJIKey0, Object object0) {
    }

    public static void lambda$7L38wNSTywldsAiWsOveUxb4EeA(RemoteController remoteController0) {
        RemoteControllerDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteController0);
    }

    public static void lambda$8d47IGct75u3RSR49QaeTfXCpDc(RemoteControllerDataRepository remoteControllerDataRepository0, boolean z, ObservableEmitter observableEmitter0) {
        remoteControllerDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, observableEmitter0);
    }

    public static void lambda$8iChAY1Ys5lNPDjuYELNs3T7ia8(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$9xJMoiqy9YYwW1i33RVdgVehcbQ(RemoteControllerDataRepository remoteControllerDataRepository0, SecondaryVideoFormat secondaryVideoFormat0, boolean z, ObservableEmitter observableEmitter0) {
    }

    public static SecondaryDisplayMode lambda$AIs2pFzhzJ3WnmLLrEeDO7g6jNo(SecondaryVideoDisplayMode secondaryVideoDisplayMode0) {
        return RemoteControllerDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(secondaryVideoDisplayMode0);
    }

    public static void lambda$AX682mrnHImeM7HzsbDLzx43AsQ(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static SecondaryVideoFormat lambda$D4ziCm8PiC6Yo7_pt4jx8qsPgUM(dji.common.remotecontroller.SecondaryVideoFormat secondaryVideoFormat0) {
    }

    public static Integer lambda$DO6EpI5Rgl_IDQq4If1Mne0inq8(Object object0) {
        return RemoteControllerDataRepository.D(object0);
    }

    public static void lambda$D_49j_XtUJfaGNPrpZct5savkv4(ObservableEmitter observableEmitter0, RemoteController remoteController0, HardwareState hardwareState0) {
    }

    public static void lambda$EGpxsKoVuA9ZIOnonGe3kFfARPI(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$EPJtQ-iS9iAlaAOh9IEQXnJLxmE(ObservableEmitter observableEmitter0) {
    }

    public static void lambda$Ee-lbq7EVeSwerYq1YHrjWlQ5-k(RemoteControllerDataRepository remoteControllerDataRepository0, SecondaryDisplayMode secondaryDisplayMode0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$FGFjjFLBij9X8u90uah71RpxvB4(Object object0) {
        RemoteControllerDataRepository.x(object0);
    }

    public static void lambda$FVrhn3a0ZXO0B3dAd42KO_VUROg(Object object0) {
    }

    public static void lambda$FmJ0HpJgrKDSscUGgxsrmf_XZ80(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static ObservableSource lambda$GBbfhR3LW5ypn6Clae6pdEnDKbM(Object object0) {
    }

    public static void lambda$GZfDbnobpq8mZhogDLrIIpv--FM(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
        remoteControllerDataRepository0.Kkkkkkkkkkkkkkk(observableEmitter0);
    }

    public static void lambda$GiiM0mUNsp1jArrLpHlicNOvtZU(RemoteControllerDataRepository remoteControllerDataRepository0, RcResponseForGimbalControl rcResponseForGimbalControl0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$Gvg0PONiJ71Xr9HNoedrR5DrVhI(RemoteControllerDataRepository remoteControllerDataRepository0, String s, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$Ha67xJFh0Mqxs0mTMe0v2ycAYYw(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$Hpp4x8aqOvfsCEZPJzmndFzw7vM(ObservableEmitter observableEmitter0, Object object0, Object object1) {
    }

    public static void lambda$K26nJmBz3rZpYNPmTd_2p3T_08E(RemoteController remoteController0) {
    }

    public static void lambda$KiFEu9uevgCWDfye3MNXSNOy66M(Object object0) {
        RemoteControllerDataRepository.y(object0);
    }

    public static String lambda$LXTQMdPg9IkvyPafXfrsOvzji4g(Object object0) {
    }

    public static void lambda$MnGgcHgyZJR8NPfm2BNdYNBHJvU(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
        remoteControllerDataRepository0.Kkkkkkkkkkkkkkkkkkk(observableEmitter0);
    }

    public static void lambda$NDRcCGzeCwiWXFLVwMJVzZJwSdg(RemoteControllerDataRepository remoteControllerDataRepository0, int v, Button hardwareState$Button0, boolean z, CustomButtonTag customButtonTag0) {
    }

    public static void lambda$NvO8NCMDGA2MpyRbivIRIJrzKvY(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$OCWCoG0G6_8jqB6n4FOmyusRl1g(boolean z, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$OiPx0hX1doNQ9E83gAQg-YR2drY(KeyManager keyManager0, KeyListener keyListener0) {
    }

    public static void lambda$PDPOEHvIP4g4ZEXTo23EJcfQ3yg(ObservableEmitter observableEmitter0) {
    }

    public static void lambda$PE8X8eHdRM-vZyoaKWboTecrRrM(RemoteControllerDataRepository remoteControllerDataRepository0, Object object0) {
    }

    public static void lambda$PS0hHFzGGEd2nXhcGlrlCBeugSk(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$PkG2Qz_pH6ygdw2UbB4h6CqQba0(ObservableEmitter observableEmitter0) {
    }

    public static void lambda$Q4fIZEMVXeGArY1KiLRhpnchuq8(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$SlYLzsIbJgIUpEYJD2WN1gCxcjg(ObservableEmitter observableEmitter0, DJIError dJIError0) {
        RemoteControllerDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, dJIError0);
    }

    public static void lambda$SufivIgEaVFV5jr_jnxyfWjWQTs(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static CommonPosition lambda$Tllmij8yXh2oIGs5zF0VzURlPDM(PIPPosition pIPPosition0) {
    }

    public static void lambda$U42NoYSvW-KK0_jod9HGE4MnkMY(RemoteControllerDataRepository remoteControllerDataRepository0, boolean z, ObservableEmitter observableEmitter0) {
    }

    public static Integer lambda$Uz75uM8D6ZkB1MzKwCo0XLkIjwA(Object object0) {
    }

    public static RCMappingStyle lambda$VD4ZAwZMT4CzcwEo-JpFy_t6kHY(AircraftMappingStyle aircraftMappingStyle0) {
    }

    public static void lambda$VV9BlLXLZiJSvcd7vuU1cdJrOss(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$WBw1xn6gAcm1gfOhbcbpHNuQXgQ(ObservableEmitter observableEmitter0, RemoteController remoteController0, Information information0) {
    }

    public static void lambda$WoI5ThdpC4fRrIwho-oc9K3RUzc(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$XrUN6HCHzlvAu-A-_NdYeOmX6cY(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static String lambda$YefagySdCmx83Se8qzTwW2toe84(Object object0) {
        return (String)object0;
    }

    public static void lambda$YlGMbx0jZVlGMFFFIPOB2xVE37E(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$ZXTo_5Lc7uqTfi5xRt3izWGGAk8(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$b-BjahzB0NXNWBfRGxnFvmPRJ08(RemoteControllerDataRepository remoteControllerDataRepository0, Object object0) {
    }

    public static void lambda$cM2booL-BNXIxCiKJFxKxGduwGk(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$e3hDv6SRLOn7pqg-jwSnmflBC3Y(Object object0) {
    }

    public static void lambda$f0akkqYSRoYUhJUuCoN-p35QL0c(RemoteControllerDataRepository remoteControllerDataRepository0, Object object0) {
    }

    public static void lambda$fRbkjQK11bQF_zsRV8aWcljSnUU(RemoteControllerDataRepository remoteControllerDataRepository0, boolean z, ObservableEmitter observableEmitter0) {
    }

    public static String lambda$fTGiYlVCHDf7lYbVIS_SkFeQgzg(Object object0) {
    }

    public static void lambda$fUAY8aHNKJpkdzw1F2WYTQhAvlU(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$gwFXlPG1-3jQ6zeboE1Jh6YSCS4(KeyManager keyManager0, KeyListener keyListener0) {
    }

    public static void lambda$hE5jaoZXUfB3CqkbLMYG6hcMqcc(RemoteControllerDataRepository remoteControllerDataRepository0, CommonPosition commonPosition0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$hT0BI1Ky1mEprEpzPWsgfFj76eM(RemoteControllerDataRepository remoteControllerDataRepository0, boolean z, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$i8upCmtqGDEjXEBJP4oLZl7h2o4(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$jBmBoDgq_yoLO2bDhTzdHTNpTt8(RemoteControllerDataRepository remoteControllerDataRepository0, String s, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$jH-1Gu2NMEiCgqqLz2Pg23vOVps(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$lH7J4h_mtSqr-J1JyfBgHbqWF0Q(Object object0) {
    }

    public static String lambda$lVT7MUZJvzFTSnnU7eKwpVMMt7w(Object object0) {
    }

    public static void lambda$lfiDdu200ggYFq63ND5t8mWyFX8(RemoteControllerDataRepository remoteControllerDataRepository0, RemoteControllerMode remoteControllerMode0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$lpgxofSRPjE4Qo7_EZcd4K3F8pg(RemoteControllerDataRepository remoteControllerDataRepository0, short v, short v1, ObservableEmitter observableEmitter0) {
    }

    public static RCMappingStyle lambda$m5w99zpnWfpBL7IOwFuIRESKazQ(Object object0) {
    }

    public static void lambda$mJN-jsw5wY4pC_jOh-0H1-abr90(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$mgBgv0oeYWDcymwlbzpr_Oc7IHs(RemoteControllerDataRepository remoteControllerDataRepository0, CommonPosition commonPosition0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$mlsXuOPv_HJ1uCcbp0E7Tad0mPo(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
        remoteControllerDataRepository0.Kkkkkkkkkkkkkkkkkkkkkkkk(observableEmitter0);
    }

    public static void lambda$mocOlXbAM0QK7wHyxqIDPpiH93o(RemoteControllerDataRepository remoteControllerDataRepository0, AuthorizationInfo authorizationInfo0, ObservableEmitter observableEmitter0) {
        remoteControllerDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(authorizationInfo0, observableEmitter0);
    }

    public static void lambda$phyedrcfplMEOpoRmmul-0soZK0(ObservableEmitter observableEmitter0, Object object0, Object object1) {
    }

    public static void lambda$q9RB3YsVlsi6vjoerFJ2SI_vheo(RemoteControllerDataRepository remoteControllerDataRepository0, RCMappingStyle rCMappingStyle0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$qByTL2H5L5-7XpL9PWca2W_j5F4(Object object0) {
    }

    public static Boolean lambda$r3pOSmd8E4FwqrEnYk3uITdI_Ok(Object object0) {
        return (Boolean)object0;
    }

    public static void lambda$s2K7hyZ2aWhzEEizxhZiNDnd19k(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$s5JYImvWsBrM3wLHp8fx-Flhky4(RemoteControllerDataRepository remoteControllerDataRepository0, Object object0) {
    }

    public static void lambda$sXPHckxyIpfTKX_7xYw7_Kc6KxU(RemoteControllerDataRepository remoteControllerDataRepository0, DJIKey dJIKey0, Object object0) {
    }

    public static Boolean lambda$sySPOJIaYhMzyBlIfJt98uN2QC0(Object object0) {
    }

    public static void lambda$t2raTQbLUZXwmdaEmwbhz7Pv4-I(ObservableEmitter observableEmitter0, RemoteController remoteController0, MasterSlaveState masterSlaveState0) {
    }

    public static void lambda$t2rujIKa8pSCfYFNveFr4clvazY(RemoteControllerDataRepository remoteControllerDataRepository0, CommonPosition commonPosition0, int v, ObservableEmitter observableEmitter0) {
        remoteControllerDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonPosition0, v, observableEmitter0);
    }

    public static void lambda$t4kfr4PtPdrmyfsPVUwSAzp3o2o(RemoteControllerDataRepository remoteControllerDataRepository0, Object object0) {
    }

    public static Event lambda$taMb2kCbnuBrT-JFCkXOvlrwx50(Object object0) {
    }

    public static void lambda$uLx42j09PfR5R3T_MzWf-DZCHdc(Object object0) {
        RemoteControllerDataRepository.t(object0);
    }

    public static void lambda$uVsw7unJ5ZdVhnetMhuLiyfN8Sc(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
        remoteControllerDataRepository0.Kkkkkkkkkkkkkkkk(observableEmitter0);
    }

    public static void lambda$wQ2ekjU0FJrFyw-MNfBYrjY4g9Y(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$xC3cOKtlCJtlcq9zd7ngUd65mBM(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0, byte[] arr_b, RCType rCType0, RCType[] arr_rCType) {
    }

    public static void lambda$xd1LLamCWwdtOo53dTNjKo-DjBE(RemoteControllerDataRepository remoteControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$z_GfhyS7I8692otxa152UhaZ72w(RemoteController remoteController0) {
        RemoteControllerDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteController0);
    }

    private static ObservableSource m(Object object0) throws Exception {
        return Observable.just(MultiRcHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((MultiRcLostNotice)object0)));
    }

    private static Integer n(Object object0) throws Exception {
        return (Integer)object0;
    }

    private void o(Object object0) throws Exception {
    }

    private void p(Object object0) throws Exception {
    }

    private static void q(Object object0) throws Exception {
        MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean[])object0));
    }

    private static void r(Object object0) throws Exception {
    }

    private static void s(Object object0) throws Exception {
        MultiRcAuthority.getInstance().mn(((Integer)object0).intValue());
    }

    private static Boolean sometimesNaive(Object object0) throws Exception {
    }

    private static void t(Object object0) throws Exception {
    }

    private static String tooSimple(Object object0) throws Exception {
    }

    private static Boolean tooYoung(Object object0) throws Exception {
    }

    private void u(Object object0) throws Exception {
    }

    private void v(Object object0) throws Exception {
    }

    private static void w(Object object0) throws Exception {
        MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean[])object0));
    }

    private static void x(Object object0) throws Exception {
        MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean[])object0));
    }

    private static void y(Object object0) throws Exception {
    }

    private static void z(Object object0) throws Exception {
    }

    class com.dji.industry.pilot.data.repository.RemoteControllerDataRepository.10 {
        static final int[] cQd;
        static final int[] cQe;
        static final int[] cQf;
        static final int[] cQg;

        static {
        }
    }

}

