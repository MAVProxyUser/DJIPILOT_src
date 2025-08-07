package dji.sdk.mission;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import dji.common.error.DJIError;
import dji.liveviewar.PinAr;
import dji.sdk.mission.activetrack.ActiveTrackOperator;
import dji.sdk.mission.error.MissionControlError;
import dji.sdk.mission.followme.FollowMeMissionOperator;
import dji.sdk.mission.hotpoint.HotpointMissionOperator;
import dji.sdk.mission.intelligenthotpoint.IntelligentHotpointMissionOperator;
import dji.sdk.mission.panorama.PanoramaMissionOperator;
import dji.sdk.mission.smarttrack.SmartTrackOperator;
import dji.sdk.mission.tapfly.TapFlyMissionOperator;
import dji.sdk.mission.timeline.TimelineElement;
import dji.sdk.mission.timeline.TimelineElementFeedback;
import dji.sdk.mission.timeline.TimelineEvent;
import dji.sdk.mission.timeline.TimelineMission;
import dji.sdk.mission.timeline.utils.WaypointActionControl;
import dji.sdk.mission.waypoint.WaypointMissionOperator;
import dji.sdk.mission.waypoint.WaypointV2MissionOperator;
import dji.thirdparty.rx.functions.Action1;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MissionControl implements Triggerable, TimelineElementFeedback {
    public interface Listener {
        void onEvent(TimelineElement arg1, TimelineEvent arg2, DJIError arg3);
    }

    static class SingletonHolder {
        private static final MissionControl instance;

        static {
        }

        static MissionControl access$100() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class TimelineState extends Enum {
        private static final TimelineState[] $VALUES;
        public static final enum TimelineState FINISH;
        public static final enum TimelineState PAUSE;
        public static final enum TimelineState RESUME;
        public static final enum TimelineState START;
        public static final enum TimelineState START_NEXT;
        public static final enum TimelineState STOP;

        static {
        }

        private TimelineState(String s, int v) {
        }

        public static TimelineState valueOf(String s) {
        }

        public static TimelineState[] values() {
        }
    }

    private ActiveTrackOperator activeTrackOperator;
    private int currentTimelineMarker;
    private FollowMeMissionOperator followMeMissionOperator;
    private HotpointMissionOperator hotpointMissionOperator;
    private IntelligentHotpointMissionOperator intelligentHotpointMissionOperator;
    private boolean isTimelinePaused;
    private boolean isTimelineRunning;
    private CopyOnWriteArrayList listeners;
    private PanoramaMissionOperator panoramaMissionOperator;
    private PinAr pinArOperator;
    private TimelineElement runningElement;
    private SmartTrackOperator smartTrackOperator;
    private TapFlyMissionOperator tapflyMissionOperator;
    private CopyOnWriteArrayList timeline;
    private Handler timelineHandler;
    private HandlerThread timelineThread;
    private List triggers;

    private MissionControl() {
    }

    MissionControl(dji.sdk.mission.MissionControl.1 missionControl$10) {
    }

    static void access$200(MissionControl missionControl0) {
        missionControl0.handleStartTimeline();
    }

    static void access$300(MissionControl missionControl0) {
        missionControl0.handleStartNext();
    }

    static void access$400(MissionControl missionControl0) {
    }

    static void access$500(MissionControl missionControl0) {
    }

    static void access$700(MissionControl missionControl0) {
    }

    static TimelineElement access$802(MissionControl missionControl0, TimelineElement timelineElement0) {
    }

    static void access$900(MissionControl missionControl0, TimelineMission timelineMission0) {
    }

    public void addListener(Listener missionControl$Listener0) {
    }

    private void cleanAllStates() {
    }

    private void cleanAllStates(boolean z) {
    }

    public void destroy() {
    }

    public void destroyHotpointMissionOperator() {
    }

    public void destroyIntelligentHotpointMissionOperator() {
        IntelligentHotpointMissionOperator intelligentHotpointMissionOperator0 = this.intelligentHotpointMissionOperator;
        if(intelligentHotpointMissionOperator0 != null) {
            intelligentHotpointMissionOperator0.destroy();
            this.intelligentHotpointMissionOperator = null;
        }
    }

    public void destroyWaypointMissionOperator() {
        WaypointActionControl.getInstance().destroyWaypointMissionOperator();
    }

    public ActiveTrackOperator getActiveTrackOperator() {
        if(this.activeTrackOperator == null) {
            this.activeTrackOperator = new ActiveTrackOperator();
        }
        return this.activeTrackOperator;
    }

    public int getCurrentTimelineMarker() {
    }

    public FollowMeMissionOperator getFollowMeMissionOperator() {
        if(this.followMeMissionOperator == null) {
            this.followMeMissionOperator = new FollowMeMissionOperator();
        }
        return this.followMeMissionOperator;
    }

    public HotpointMissionOperator getHotpointMissionOperator() {
    }

    public static MissionControl getInstance() {
    }

    public IntelligentHotpointMissionOperator getIntelligentHotpointMissionOperator() {
        if(this.intelligentHotpointMissionOperator == null) {
            this.intelligentHotpointMissionOperator = new IntelligentHotpointMissionOperator();
        }
        return this.intelligentHotpointMissionOperator;
    }

    public PanoramaMissionOperator getPanoramaMissionOperator() {
        if(this.panoramaMissionOperator == null) {
            this.panoramaMissionOperator = new PanoramaMissionOperator();
        }
        return this.panoramaMissionOperator;
    }

    public PinAr getPinArOperator() {
    }

    public TimelineElement getRunningElement() {
    }

    public SmartTrackOperator getSmartTrackOperator() {
    }

    public TapFlyMissionOperator getTapFlyMissionOperator() {
    }

    @Override  // dji.sdk.mission.Triggerable
    public List getTriggers() {
    }

    public WaypointMissionOperator getWaypointMissionOperator() {
    }

    public WaypointV2MissionOperator getWaypointMissionV2Operator() {
    }

    private void handleFinishTimeline() {
    }

    private void handlePauseTimeline() {
    }

    private void handleResumeTimeline() {
    }

    private void handleStartNext() {
    }

    private void handleStartTimeline() {
    }

    private void handleStopTimeline() {
    }

    private DJIError isElementAtIndexValid(int v) {
    }

    private DJIError isElementValid(TimelineElement timelineElement0) {
    }

    public boolean isTimelinePaused() {
        return this.isTimelinePaused;
    }

    public boolean isTimelineRunning() {
    }

    private void notifyListenersOfTimelineEvent(TimelineElement timelineElement0, TimelineEvent timelineEvent0, DJIError dJIError0) {
        if(this.listeners.size() > 0) {
            for(Object object0: this.listeners) {
                ((Listener)object0).onEvent(timelineElement0, timelineEvent0, dJIError0);
            }
        }
    }

    private void onCompletion(TimelineElement timelineElement0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElementFeedback
    public void onFinishWithError(TimelineElement timelineElement0, DJIError dJIError0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElementFeedback
    public void onPause(TimelineElement timelineElement0) {
        if(!timelineElement0.equals(this.runningElement)) {
            return;
        }
        this.isTimelinePaused = true;
        this.notifyListenersOfTimelineEvent(timelineElement0, TimelineEvent.PAUSED, null);
    }

    @Override  // dji.sdk.mission.timeline.TimelineElementFeedback
    public void onPauseWithError(TimelineElement timelineElement0, DJIError dJIError0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElementFeedback
    public void onProgressWithError(TimelineElement timelineElement0, DJIError dJIError0) {
        if(!timelineElement0.equals(this.runningElement)) {
            return;
        }
        this.notifyListenersOfTimelineEvent(timelineElement0, TimelineEvent.PROGRESSED, dJIError0);
    }

    @Override  // dji.sdk.mission.timeline.TimelineElementFeedback
    public void onResume(TimelineElement timelineElement0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElementFeedback
    public void onResumeWithError(TimelineElement timelineElement0, DJIError dJIError0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElementFeedback
    public void onStart(TimelineElement timelineElement0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElementFeedback
    public void onStartWithError(TimelineElement timelineElement0, DJIError dJIError0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElementFeedback
    public void onStopWithError(TimelineElement timelineElement0, DJIError dJIError0) {
    }

    private void pauseElement(TimelineElement timelineElement0) {
    }

    private void pauseMission(TimelineMission timelineMission0) {
    }

    public void pauseTimeline() {
    }

    public void removeAllListeners() {
    }

    public void removeListener(Listener missionControl$Listener0) {
    }

    private void resumeElement(TimelineElement timelineElement0) {
    }

    private void resumeMission(TimelineMission timelineMission0) {
    }

    public void resumeTimeline() {
        if((this.isTimelineRunning) && (this.isTimelinePaused)) {
            this.resumeElement(this.runningElement);
        }
    }

    public DJIError scheduleElement(TimelineElement timelineElement0) {
        if(this.isTimelineRunning) {
            return MissionControlError.CANNOT_SCHEDULE_WHILE_RUNNING;
        }
        DJIError dJIError0 = this.isElementValid(timelineElement0);
        if(dJIError0 != null) {
            return dJIError0;
        }
        this.timeline.add(timelineElement0);
        return null;
    }

    public DJIError scheduleElementAtIndex(TimelineElement timelineElement0, int v) {
    }

    public DJIError scheduleElements(List list0) {
    }

    public int scheduledCount() {
        return this.timeline.size();
    }

    public TimelineElement scheduledElementAtIndex(int v) {
    }

    public void setCurrentTimelineMarker(int v) {
    }

    public void setRunningElement(TimelineElement timelineElement0) {
    }

    public void setTimelinePaused(boolean z) {
    }

    public void setTimelineRunning(boolean z) {
    }

    @Override  // dji.sdk.mission.Triggerable
    public void setTriggers(List list0) {
        this.triggers = list0;
    }

    private void startElement(TimelineElement timelineElement0) {

        class dji.sdk.mission.MissionControl.2 implements Action1 {
            final TimelineElement val$element;

            dji.sdk.mission.MissionControl.2(MissionControl missionControl0, TimelineElement timelineElement0) {
            }

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private void startHotpointMission(TimelineMission timelineMission0) {
    }

    private void startMission(TimelineMission timelineMission0) {
    }

    private void startNextElement() {
    }

    public void startTimeline() {
    }

    private void startTimelineMsgHandler() {

        class dji.sdk.mission.MissionControl.1 extends Handler {
            final TimelineState[] val$states;

            dji.sdk.mission.MissionControl.1(MissionControl missionControl0, Looper looper0, TimelineState[] arr_missionControl$TimelineState) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
                switch(dji.sdk.mission.MissionControl.3.$SwitchMap$dji$sdk$mission$MissionControl$TimelineState[this.val$states[message0.what].ordinal()]) {
                    case 1: {
                        MissionControl.access$200(MissionControl.this);
                        return;
                    }
                    case 2: {
                        MissionControl.access$300(MissionControl.this);
                        return;
                    }
                    case 3: {
                        MissionControl.access$400(MissionControl.this);
                        return;
                    }
                    case 4: {
                        MissionControl.access$500(MissionControl.this);
                        return;
                    }
                    case 5: {
                        MissionControl.this.handleStopTimeline();
                        return;
                    }
                    case 6: {
                        MissionControl.access$700(MissionControl.this);
                        return;
                    }
                    default: {
                        return;
                    }
                }
            }
        }

    }

    private void startTriggers() {
    }

    private void stopElement(TimelineElement timelineElement0) {
    }

    private void stopMission(TimelineMission timelineMission0) {
    }

    public void stopTimeline() {
    }

    private void stopTimelineMsgHandler() {
        Handler handler0 = this.timelineHandler;
        if(handler0 != null) {
            handler0.removeCallbacksAndMessages(null);
            this.timelineHandler = null;
        }
        HandlerThread handlerThread0 = this.timelineThread;
        if(handlerThread0 != null) {
            handlerThread0.quit();
            this.timelineThread = null;
        }
    }

    private void stopTriggers() {
    }

    public void unscheduleElement(TimelineElement timelineElement0) {
    }

    public void unscheduleElementAtIndex(int v) {
    }

    public void unscheduleEverything() {
    }

    class dji.sdk.mission.MissionControl.3 {
        static final int[] $SwitchMap$dji$sdk$mission$MissionControl$TimelineState;

        static {
        }
    }

}

