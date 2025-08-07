package dji.sdk.mission.timeline.actions;

import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.camera.SystemState;
import dji.common.error.DJIError;
import dji.common.error.DJISDKError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.keysdk.callback.KeyListener;
import dji.sdk.camera.Camera;
import dji.sdk.mission.MissionControl;
import dji.sdk.mission.timeline.utils.RetryExecutor.BaseRetryCommand;
import dji.sdk.mission.timeline.utils.RetryExecutor;
import dji.thirdparty.rx.functions.Action1;
import java.util.concurrent.atomic.AtomicBoolean;

public class ShootPhotoAction extends MissionAction {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class ShootPhotoActionType extends Enum {
        private static final ShootPhotoActionType[] $VALUES;
        public static final enum ShootPhotoActionType CONTINUOUS;
        public static final enum ShootPhotoActionType SINGLE;
        public static final enum ShootPhotoActionType STOP;

        static {
        }

        private ShootPhotoActionType(String s, int v) {
        }

        public static ShootPhotoActionType valueOf(String s) {
        }

        public static ShootPhotoActionType[] values() {
        }
    }

    class StopShootPhotoCmd extends BaseRetryCommand {
        private StopShootPhotoCmd(ShootPhotoAction shootPhotoAction0) {
        }

        StopShootPhotoCmd(ShootPhotoAction shootPhotoAction0, dji.sdk.mission.timeline.actions.ShootPhotoAction.1 shootPhotoAction$10) {
        }

        @Override  // dji.sdk.mission.timeline.utils.RetryExecutor$BaseRetryCommand
        public void onExecute(CompletionCallback commonCallbacks$CompletionCallback0) {

            class dji.sdk.mission.timeline.actions.ShootPhotoAction.StopShootPhotoCmd.1 implements CompletionCallback {
                final CompletionCallback val$callback;

                dji.sdk.mission.timeline.actions.ShootPhotoAction.StopShootPhotoCmd.1(StopShootPhotoCmd shootPhotoAction$StopShootPhotoCmd0, CompletionCallback commonCallbacks$CompletionCallback0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                    CompletionCallback commonCallbacks$CompletionCallback0 = this.val$callback;
                    if(commonCallbacks$CompletionCallback0 != null) {
                        commonCallbacks$CompletionCallback0.onResult(dJIError0);
                    }
                }
            }

        }
    }

    private ShootPhotoActionType actionType;
    private Camera camera;
    private int cameraIndex;
    private long currentAvailablePhotoCount;
    private AtomicBoolean isActionStarted;
    private KeyListener modeListener;
    private int photoCount;
    private KeyListener photoCountListener;
    private KeyListener recordingListener;
    private KeyListener shootIntervalPhotoListener;
    private KeyListener shootSinglePhotoListener;
    private long startAvailablePhotoCount;
    private KeyListener storingListener;
    private int timeInterval;

    static Camera access$000(ShootPhotoAction shootPhotoAction0) {
    }

    static AtomicBoolean access$100(ShootPhotoAction shootPhotoAction0) {
    }

    static void access$200(ShootPhotoAction shootPhotoAction0) {
    }

    static void access$300(ShootPhotoAction shootPhotoAction0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public DJIError checkValidity() {
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void getCacheKeyValue() {
    }

    private Camera getCamera() {
    }

    private void handleShootIntervalPhoto() {
    }

    private void handleShootSinglePhoto() {
        this.startShootPhoto();
    }

    private void handleStopShootingPhoto() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public boolean isPausable() {
        return false;
    }

    public static ShootPhotoAction newShootIntervalPhotoAction(int v, int v1) {
    }

    public static ShootPhotoAction newShootSinglePhotoAction() {
    }

    public static ShootPhotoAction newStopIntervalPhotoAction() {
    }

    private void onReceivedCameraStatus(SystemState systemState0) {
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void resetStateBeforeStartRun() {
        super.resetStateBeforeStartRun();
        this.isActionStarted.set(false);
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void run() {
    }

    private DJIError sdcardValidationCheck() {
    }

    public void setCameraIndex(int v) {
    }

    private void setCameraPhotoMode(SystemState systemState0) {

        class dji.sdk.mission.timeline.actions.ShootPhotoAction.1 implements Action1 {
            dji.sdk.mission.timeline.actions.ShootPhotoAction.1(ShootPhotoAction shootPhotoAction0) {
            }

            public void call(Boolean boolean0) {

                class dji.sdk.mission.timeline.actions.ShootPhotoAction.1.1 implements CompletionCallback {
                    dji.sdk.mission.timeline.actions.ShootPhotoAction.1.1(dji.sdk.mission.timeline.actions.ShootPhotoAction.1 shootPhotoAction$10) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                    public void onResult(DJIError dJIError0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private void shootPhoto() {

        class dji.sdk.mission.timeline.actions.ShootPhotoAction.3 implements Action1 {
            dji.sdk.mission.timeline.actions.ShootPhotoAction.3(ShootPhotoAction shootPhotoAction0) {
            }

            public void call(Boolean boolean0) {
                ShootPhotoAction.access$000(ShootPhotoAction.this).startShootPhoto(new CompletionCallback() {
                    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                    public void onResult(DJIError dJIError0) {
                    }
                });
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private boolean shootPreconditionCheck(SystemState systemState0) {
    }

    private void startExecution() {
        this.camera = this.getCamera();
        if(this.camera != null) {
            this.startRun();
            return;
        }
        MissionControl.getInstance().onStartWithError(this, DJISDKError.DEVICE_NOT_FOUND);
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void startListen() {

        class dji.sdk.mission.timeline.actions.ShootPhotoAction.10 implements KeyListener {
            dji.sdk.mission.timeline.actions.ShootPhotoAction.10(ShootPhotoAction shootPhotoAction0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }


        class dji.sdk.mission.timeline.actions.ShootPhotoAction.11 implements KeyListener {
            dji.sdk.mission.timeline.actions.ShootPhotoAction.11(ShootPhotoAction shootPhotoAction0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
                ShootPhotoAction.this.getCacheKeyValue();
            }
        }


        class dji.sdk.mission.timeline.actions.ShootPhotoAction.6 implements KeyListener {
            dji.sdk.mission.timeline.actions.ShootPhotoAction.6(ShootPhotoAction shootPhotoAction0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
                ShootPhotoAction.this.canSendCommand.set(true);
                ShootPhotoAction.this.getCacheKeyValue();
            }
        }


        class dji.sdk.mission.timeline.actions.ShootPhotoAction.7 implements KeyListener {
            dji.sdk.mission.timeline.actions.ShootPhotoAction.7(ShootPhotoAction shootPhotoAction0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }


        class dji.sdk.mission.timeline.actions.ShootPhotoAction.8 implements KeyListener {
            dji.sdk.mission.timeline.actions.ShootPhotoAction.8(ShootPhotoAction shootPhotoAction0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }


        class dji.sdk.mission.timeline.actions.ShootPhotoAction.9 implements KeyListener {
            dji.sdk.mission.timeline.actions.ShootPhotoAction.9(ShootPhotoAction shootPhotoAction0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
                ShootPhotoAction.this.getCacheKeyValue();
            }
        }

    }

    private void startShootIntervalPhoto() {
        PhotoTimeIntervalSettings settingsDefinitions$PhotoTimeIntervalSettings0 = new PhotoTimeIntervalSettings(this.photoCount, this.timeInterval);
        if(this.canSendCommand.compareAndSet(true, false)) {
            this.camera.setPhotoTimeIntervalSettings(settingsDefinitions$PhotoTimeIntervalSettings0, new CompletionCallback() {
                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            });
        }
    }

    private void startShootPhoto() {

        class dji.sdk.mission.timeline.actions.ShootPhotoAction.2 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.ShootPhotoAction.2(ShootPhotoAction shootPhotoAction0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void stop() {
        RetryExecutor.getInstance().run(new StopShootPhotoCmd(this, null), new CompletionCallback() {
            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        });
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void stopListen() {
    }

    private void stopShootPhoto() {

        class dji.sdk.mission.timeline.actions.ShootPhotoAction.4 implements CompletionCallback {
            dji.sdk.mission.timeline.actions.ShootPhotoAction.4() {
                ShootPhotoAction.this = shootPhotoAction0;
                super();
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    private DJIError timeIntervalValidationCheck() {
    }
}

