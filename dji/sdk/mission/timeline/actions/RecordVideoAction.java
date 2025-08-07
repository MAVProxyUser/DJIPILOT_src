package dji.sdk.mission.timeline.actions;

import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SystemState.Builder;
import dji.common.camera.SystemState;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.keysdk.CameraKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.KeyListener;
import dji.sdk.camera.Camera;
import dji.sdk.mission.timeline.utils.RetryExecutor.BaseRetryCommand;
import dji.sdksharedlib.extension.CacheHelper;
import dji.thirdparty.rx.functions.Action1;
import java.util.concurrent.atomic.AtomicBoolean;

public class RecordVideoAction extends MissionAction {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class ActionType extends Enum {
        private static final ActionType[] $VALUES;
        public static final enum ActionType START;
        public static final enum ActionType START_AND_STOP_WITH_DURATION;
        public static final enum ActionType STOP;

        static {
        }

        private ActionType(String s, int v) {
        }

        public static ActionType valueOf(String s) {
            return (ActionType)Enum.valueOf(ActionType.class, s);
        }

        public static ActionType[] values() {
            return (ActionType[])ActionType.$VALUES.clone();
        }
    }

    class StopRecordVideoCmd extends BaseRetryCommand {
        private StopRecordVideoCmd(RecordVideoAction recordVideoAction0) {
        }

        StopRecordVideoCmd(RecordVideoAction recordVideoAction0, dji.sdk.mission.timeline.actions.RecordVideoAction.1 recordVideoAction$10) {
        }

        @Override  // dji.sdk.mission.timeline.utils.RetryExecutor$BaseRetryCommand
        public void onExecute(CompletionCallback commonCallbacks$CompletionCallback0) {

            class dji.sdk.mission.timeline.actions.RecordVideoAction.StopRecordVideoCmd.1 implements CompletionCallback {
                final CompletionCallback val$callback;

                dji.sdk.mission.timeline.actions.RecordVideoAction.StopRecordVideoCmd.1(StopRecordVideoCmd recordVideoAction$StopRecordVideoCmd0, CompletionCallback commonCallbacks$CompletionCallback0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            }

        }
    }

    private static final float CUSTOM_START_RECORD_VIDEO_TIMEOUT;
    private ActionType actionType;
    private Camera camera;
    private int cameraIndex;
    private AtomicBoolean canSetCameraMode;
    private int duration;
    private KeyListener intervalListener;
    private boolean isRecordVideoStarted;
    private KeyListener modeListener;
    private KeyListener recordingListener;
    private long startTimeMills;
    private KeyListener storingListener;
    private KeyListener videoTimeListener;

    private RecordVideoAction() {
        this.canSetCameraMode = new AtomicBoolean(true);
        this.isRecordVideoStarted = false;
        this.cameraIndex = 0;
    }

    static ActionType access$100(RecordVideoAction recordVideoAction0) {
    }

    static Camera access$300(RecordVideoAction recordVideoAction0) {
    }

    static int access$400(RecordVideoAction recordVideoAction0) {
    }

    static int access$402(RecordVideoAction recordVideoAction0, int v) {
    }

    static long access$500(RecordVideoAction recordVideoAction0) {
    }

    private boolean checkPreconditionForStopAction(SystemState systemState0) {
    }

    private boolean checkPreconditionOfStartAction(SystemState systemState0) {
    }

    private void checkStartedSucceful(SystemState systemState0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public DJIError checkValidity() {
    }

    private Camera fetchCamera() {
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void getCacheKeyValue() {
        CameraMode settingsDefinitions$CameraMode0 = (CameraMode)KeyManager.getInstance().getValue(CameraKey.create("Mode", this.cameraIndex));
        Boolean boolean0 = (Boolean)KeyManager.getInstance().getValue(CameraKey.create("IsRecording", this.cameraIndex));
        int v = CacheHelper.toInt(KeyManager.getInstance().getValue(CameraKey.create("CurrentVideoRecordingTimeInSeconds", this.cameraIndex)));
        if(settingsDefinitions$CameraMode0 != null && boolean0 != null) {
            boolean z = CacheHelper.toBool(KeyManager.getInstance().getValue(CameraKey.create("IsShootingIntervalPhoto", this.cameraIndex)));
            boolean z1 = CacheHelper.toBool(KeyManager.getInstance().getValue(CameraKey.create("IsStoringPhoto", this.cameraIndex)));
            boolean z2 = CacheHelper.toBool(KeyManager.getInstance().getValue(CameraKey.create("HasError", this.cameraIndex)));
            this.onReceivedSystemState(new Builder().mode(settingsDefinitions$CameraMode0).currentVideoRecordingTimeInSeconds(v).isRecording(boolean0.booleanValue()).isPhotoStoring(z1).hasError(z2).isShootingIntervalPhoto(z).build());
        }
    }

    private void handleStartAndStopAction(SystemState systemState0) {
    }

    private void handleStartRecordAction(SystemState systemState0) {
    }

    private void handleStopRecordAction(SystemState systemState0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public boolean isPausable() {
    }

    public static RecordVideoAction newRecordVideoActionWithDuration(int v) {
    }

    public static RecordVideoAction newStartRecordVideoAction() {
    }

    public static RecordVideoAction newStopRecordVideoAction() {
        RecordVideoAction recordVideoAction0 = new RecordVideoAction();
        recordVideoAction0.actionType = ActionType.STOP;
        return recordVideoAction0;
    }

    private void onReceivedSystemState(SystemState systemState0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void pause() {

        class dji.sdk.mission.timeline.actions.RecordVideoAction.10 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.RecordVideoAction.10(RecordVideoAction recordVideoAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void resetStateBeforeResumeRun() {
        super.resetStateBeforeResumeRun();
        this.startTimeMills = System.currentTimeMillis();
        this.isRecordVideoStarted = false;
        this.canSetCameraMode.set(true);
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void resetStateBeforeStartRun() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void resume() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void run() {
    }

    private DJIError sdcardValidationCheck() {
    }

    public void setCameraIndex(int v) {
    }

    private void setCameraMode() {

        class dji.sdk.mission.timeline.actions.RecordVideoAction.3 implements Action1 {
            dji.sdk.mission.timeline.actions.RecordVideoAction.3(RecordVideoAction recordVideoAction0) {
            }

            public void call(Boolean boolean0) {
                Camera camera0 = RecordVideoAction.access$300(RecordVideoAction.this);
                dji.sdk.mission.timeline.actions.RecordVideoAction.3.1 recordVideoAction$3$10 = new CompletionCallback() {
                    {
                        dji.sdk.mission.timeline.actions.RecordVideoAction.3.this = recordVideoAction$30;
                        super();
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                    public void onResult(DJIError dJIError0) {
                        RecordVideoAction.this.canSetCameraMode.set(true);
                        RecordVideoAction.this.getCacheKeyValue();
                    }
                };
                camera0.setMode(CameraMode.RECORD_VIDEO, recordVideoAction$3$10);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void startListen() {

        class dji.sdk.mission.timeline.actions.RecordVideoAction.5 implements KeyListener {
            dji.sdk.mission.timeline.actions.RecordVideoAction.5(RecordVideoAction recordVideoAction0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }


        class dji.sdk.mission.timeline.actions.RecordVideoAction.6 implements KeyListener {
            dji.sdk.mission.timeline.actions.RecordVideoAction.6(RecordVideoAction recordVideoAction0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }


        class dji.sdk.mission.timeline.actions.RecordVideoAction.7 implements KeyListener {
            dji.sdk.mission.timeline.actions.RecordVideoAction.7(RecordVideoAction recordVideoAction0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
                RecordVideoAction.this.getCacheKeyValue();
            }
        }


        class dji.sdk.mission.timeline.actions.RecordVideoAction.8 implements KeyListener {
            dji.sdk.mission.timeline.actions.RecordVideoAction.8(RecordVideoAction recordVideoAction0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }


        class dji.sdk.mission.timeline.actions.RecordVideoAction.9 implements KeyListener {
            dji.sdk.mission.timeline.actions.RecordVideoAction.9() {
                RecordVideoAction.this = recordVideoAction0;
                super();
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }

    }

    private void startRecordVideo(SystemState systemState0) {

        class dji.sdk.mission.timeline.actions.RecordVideoAction.1 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.RecordVideoAction.1() {
                RecordVideoAction.this = recordVideoAction0;
                super();
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                if(dJIError0 != null) {
                    RecordVideoAction.this.retryCommand(dJIError0);
                    return;
                }
                RecordVideoAction.this.canSendCommand.set(true);
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void stop() {

        class dji.sdk.mission.timeline.actions.RecordVideoAction.11 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.RecordVideoAction.11(RecordVideoAction recordVideoAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void stopListen() {
        KeyManager.getInstance().removeListener(this.modeListener);
        KeyManager.getInstance().removeListener(this.videoTimeListener);
        KeyManager.getInstance().removeListener(this.recordingListener);
        KeyManager.getInstance().removeListener(this.intervalListener);
        KeyManager.getInstance().removeListener(this.storingListener);
    }

    private void stopRecordVideo() {

        class dji.sdk.mission.timeline.actions.RecordVideoAction.2 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.RecordVideoAction.2(RecordVideoAction recordVideoAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    private void stopShootingIntervalPhoto() {

        class dji.sdk.mission.timeline.actions.RecordVideoAction.4 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.RecordVideoAction.4(RecordVideoAction recordVideoAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                if(dJIError0 != null) {
                    RecordVideoAction.this.retryCommand(dJIError0);
                    return;
                }
                RecordVideoAction.this.canSendCommand.set(true);
            }
        }

    }

    class dji.sdk.mission.timeline.actions.RecordVideoAction.12 {
        static final int[] $SwitchMap$dji$sdk$mission$timeline$actions$RecordVideoAction$ActionType;

        static {
            dji.sdk.mission.timeline.actions.RecordVideoAction.12.$SwitchMap$dji$sdk$mission$timeline$actions$RecordVideoAction$ActionType = new int[ActionType.values().length];
            try {
                dji.sdk.mission.timeline.actions.RecordVideoAction.12.$SwitchMap$dji$sdk$mission$timeline$actions$RecordVideoAction$ActionType[ActionType.START.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.sdk.mission.timeline.actions.RecordVideoAction.12.$SwitchMap$dji$sdk$mission$timeline$actions$RecordVideoAction$ActionType[ActionType.STOP.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.sdk.mission.timeline.actions.RecordVideoAction.12.$SwitchMap$dji$sdk$mission$timeline$actions$RecordVideoAction$ActionType[ActionType.START_AND_STOP_WITH_DURATION.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

