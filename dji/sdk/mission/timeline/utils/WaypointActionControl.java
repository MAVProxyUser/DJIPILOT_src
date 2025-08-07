package dji.sdk.mission.timeline.utils;

import dji.common.error.DJIError;
import dji.common.mission.waypoint.WaypointMission;
import dji.common.mission.waypoint.WaypointMissionDownloadEvent;
import dji.common.mission.waypoint.WaypointMissionExecutionEvent;
import dji.common.mission.waypoint.WaypointMissionUploadEvent;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.midware.data.config.P3.Ccode;
import dji.midware.link.DJILinkModeController.LinkModeSwitchCallBack;
import dji.sdk.mission.MissionControl;
import dji.sdk.mission.timeline.TimelineElement;
import dji.sdk.mission.timeline.TimelineMission;
import dji.sdk.mission.waypoint.WaypointMissionOperator;
import dji.sdk.mission.waypoint.WaypointMissionOperatorListener;
import dji.sdk.mission.waypoint.WaypointMissionV2OperatorImpl;
import dji.sdk.mission.waypoint.WaypointV2MissionOperator;

public class WaypointActionControl {
    static class LazyHolder {
        static WaypointActionControl INSTANCE;

        static {
        }
    }

    class LoadMissionCmd extends BaseRetryCommand {
        private WaypointMission waypointMission;

        public LoadMissionCmd(WaypointMission waypointMission0) {
            this.waypointMission = waypointMission0;
        }

        @Override  // dji.sdk.mission.timeline.utils.RetryExecutor$BaseRetryCommand
        public void onExecute(CompletionCallback commonCallbacks$CompletionCallback0) {
            WaypointMission waypointMission0 = this.waypointMission;
            DJIError dJIError0 = MissionControl.getInstance().getWaypointMissionOperator().loadMission(waypointMission0);
            if(commonCallbacks$CompletionCallback0 != null) {
                commonCallbacks$CompletionCallback0.onResult(dJIError0);
            }
        }
    }

    class UploadMissionCmd extends BaseRetryCommand {
        private UploadMissionCmd(WaypointActionControl waypointActionControl0) {
        }

        UploadMissionCmd(dji.sdk.mission.timeline.utils.WaypointActionControl.1 waypointActionControl$10) {
        }

        @Override  // dji.sdk.mission.timeline.utils.RetryExecutor$BaseRetryCommand
        public void onExecute(CompletionCallback commonCallbacks$CompletionCallback0) {

            class dji.sdk.mission.timeline.utils.WaypointActionControl.UploadMissionCmd.1 implements CompletionCallback {
                final CompletionCallback val$callback;

                dji.sdk.mission.timeline.utils.WaypointActionControl.UploadMissionCmd.1(UploadMissionCmd waypointActionControl$UploadMissionCmd0, CompletionCallback commonCallbacks$CompletionCallback0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                    CompletionCallback commonCallbacks$CompletionCallback0 = this.val$callback;
                    if(commonCallbacks$CompletionCallback0 != null) {
                        commonCallbacks$CompletionCallback0.onResult(dJIError0);
                    }
                }
            }


            class dji.sdk.mission.timeline.utils.WaypointActionControl.UploadMissionCmd.2 implements CompletionCallback {
                final CompletionCallback val$callback;

                dji.sdk.mission.timeline.utils.WaypointActionControl.UploadMissionCmd.2(CompletionCallback commonCallbacks$CompletionCallback0) {
                    UploadMissionCmd.this = waypointActionControl$UploadMissionCmd0;
                    this.val$callback = commonCallbacks$CompletionCallback0;
                    super();
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            }

        }
    }

    protected static final String TAG;
    private WaypointMissionOperatorListener waypointListener;
    private WaypointMissionOperator waypointMissionOperator;
    private WaypointMissionV2OperatorImpl waypointMissionV2Operator;

    private WaypointActionControl() {
    }

    WaypointActionControl(dji.sdk.mission.timeline.utils.WaypointActionControl.1 waypointActionControl$10) {
    }

    static WaypointMissionOperatorListener access$100(WaypointActionControl waypointActionControl0) {
        return waypointActionControl0.waypointListener;
    }

    public void destroyWaypointMissionOperator() {
    }

    public void destroyWaypointMissionV1Operator() {
    }

    public void destroyWaypointMissionV2Operator() {
    }

    public static WaypointActionControl getInstance() {
    }

    private LinkModeSwitchCallBack getLinkModeSwitchCallBack(long v) {

        class dji.sdk.mission.timeline.utils.WaypointActionControl.5 extends LinkModeSwitchCallBack {
            final long val$callbackPtr;

            dji.sdk.mission.timeline.utils.WaypointActionControl.5(WaypointActionControl waypointActionControl0, long v) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public WaypointMissionOperator getWaypointMissionOperator() {
    }

    public WaypointV2MissionOperator getWaypointMissionV2Operator() {
    }

    public void lambda$getWaypointMissionV2Operator$0$WaypointActionControl(boolean z, long v) {
    }

    public void loadMissionCmdWithRetry(WaypointMission waypointMission0, TimelineElement timelineElement0) {
        RetryExecutor.getInstance().run(new LoadMissionCmd(this, waypointMission0), new CompletionCallback(timelineElement0) {
            final TimelineElement val$element;

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {

                class dji.sdk.mission.timeline.utils.WaypointActionControl.6.1 implements CompletionCallback {
                    dji.sdk.mission.timeline.utils.WaypointActionControl.6.1(dji.sdk.mission.timeline.utils.WaypointActionControl.6 waypointActionControl$60) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                    public void onResult(DJIError dJIError0) {
                        if(dJIError0 != null) {
                            dji.sdk.mission.timeline.utils.WaypointActionControl.6.this.val$element.finishRun(dJIError0);
                        }
                    }
                }

            }
        });
    }

    public void pause(TimelineElement timelineElement0) {

        class dji.sdk.mission.timeline.utils.WaypointActionControl.3 implements CompletionCallback {
            final TimelineElement val$element;

            dji.sdk.mission.timeline.utils.WaypointActionControl.3(WaypointActionControl waypointActionControl0, TimelineElement timelineElement0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    public void resume(TimelineElement timelineElement0) {
        this.getWaypointMissionOperator().resumeMission(new CompletionCallback(timelineElement0) {
            final TimelineElement val$element;

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                if(dJIError0 != null) {
                    MissionControl.getInstance().onResumeWithError(this.val$element, dJIError0);
                    return;
                }
                MissionControl.getInstance().onResume(this.val$element);
            }
        });
    }

    public void start(WaypointMission waypointMission0, TimelineElement timelineElement0) {
        this.waypointListener = new WaypointMissionOperatorListener(timelineElement0) {
            final TimelineElement val$element;

            {
                WaypointActionControl.this = waypointActionControl0;
                this.val$element = timelineElement0;
                super();
            }

            @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
            public void onDownloadUpdate(WaypointMissionDownloadEvent waypointMissionDownloadEvent0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
            public void onExecutionFinish(DJIError dJIError0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
            public void onExecutionStart() {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
            public void onExecutionUpdate(WaypointMissionExecutionEvent waypointMissionExecutionEvent0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
            public void onUploadUpdate(WaypointMissionUploadEvent waypointMissionUploadEvent0) {

                class dji.sdk.mission.timeline.utils.WaypointActionControl.1.1 implements CompletionCallback {
                    dji.sdk.mission.timeline.utils.WaypointActionControl.1.1() {
                        dji.sdk.mission.timeline.utils.WaypointActionControl.1.this = waypointActionControl$10;
                        super();
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                    public void onResult(DJIError dJIError0) {
                    }
                }

            }
        };
        this.getWaypointMissionOperator().addListener(this.waypointListener);
        WaypointActionControl.getInstance().loadMissionCmdWithRetry(waypointMission0, timelineElement0);
    }

    public void startMission(TimelineMission timelineMission0) {
    }

    public void stopMission(TimelineElement timelineElement0) {

        class dji.sdk.mission.timeline.utils.WaypointActionControl.2 implements CompletionCallback {
            final TimelineElement val$element;

            dji.sdk.mission.timeline.utils.WaypointActionControl.2(WaypointActionControl waypointActionControl0, TimelineElement timelineElement0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }
}

