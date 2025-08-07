package dji.sdk.mission.timeline;

import dji.common.error.DJIError;

public interface TimelineElementFeedback {
    void onFinishWithError(TimelineElement arg1, DJIError arg2);

    void onPause(TimelineElement arg1);

    void onPauseWithError(TimelineElement arg1, DJIError arg2);

    void onProgressWithError(TimelineElement arg1, DJIError arg2);

    void onResume(TimelineElement arg1);

    void onResumeWithError(TimelineElement arg1, DJIError arg2);

    void onStart(TimelineElement arg1);

    void onStartWithError(TimelineElement arg1, DJIError arg2);

    void onStopWithError(TimelineElement arg1, DJIError arg2);
}

