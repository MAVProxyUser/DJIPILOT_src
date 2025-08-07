package dji.common.mission.activetrack;

import android.graphics.RectF;

public class ActiveTrackTrackingState {
    public static final class Builder {
        private SubjectSensingState[] autoSensedSubjects;
        private int completionPercentage;
        private ActiveTrackCannotConfirmReason reason;
        private ActiveTrackTargetState state;
        private int targetIndex;
        private RectF targetRect;
        private ActiveTrackTargetType type;

        static ActiveTrackTargetState access$000(Builder activeTrackTrackingState$Builder0) {
        }

        static ActiveTrackTargetType access$100(Builder activeTrackTrackingState$Builder0) {
            return activeTrackTrackingState$Builder0.type;
        }

        static RectF access$200(Builder activeTrackTrackingState$Builder0) {
        }

        static int access$300(Builder activeTrackTrackingState$Builder0) {
        }

        static int access$400(Builder activeTrackTrackingState$Builder0) {
        }

        static ActiveTrackCannotConfirmReason access$500(Builder activeTrackTrackingState$Builder0) {
        }

        static SubjectSensingState[] access$600(Builder activeTrackTrackingState$Builder0) {
        }

        public Builder autoSensedSubjects(SubjectSensingState[] arr_subjectSensingState) {
            this.autoSensedSubjects = arr_subjectSensingState;
            return this;
        }

        public ActiveTrackTrackingState build() {
        }

        public Builder completionPercentage(int v) {
        }

        public Builder index(int v) {
        }

        public Builder reason(ActiveTrackCannotConfirmReason activeTrackCannotConfirmReason0) {
        }

        public Builder state(ActiveTrackTargetState activeTrackTargetState0) {
        }

        public Builder targetRect(RectF rectF0) {
        }

        public Builder targetType(ActiveTrackTargetType activeTrackTargetType0) {
            this.type = activeTrackTargetType0;
            return this;
        }
    }

    private final SubjectSensingState[] autoSensedSubjects;
    private final int completionPercentage;
    private final ActiveTrackCannotConfirmReason reason;
    private final ActiveTrackTargetState state;
    private final int targetIndex;
    private final RectF targetRect;
    private final ActiveTrackTargetType type;

    private ActiveTrackTrackingState(Builder activeTrackTrackingState$Builder0) {
    }

    ActiveTrackTrackingState(Builder activeTrackTrackingState$Builder0, dji.common.mission.activetrack.ActiveTrackTrackingState.1 activeTrackTrackingState$10) {
    }

    private boolean arrayEquals(Object object0, Object object1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public SubjectSensingState[] getAutoSensedSubjects() {
        return this.autoSensedSubjects;
    }

    public int getCompletionPercentage() {
    }

    public ActiveTrackCannotConfirmReason getReason() {
    }

    public ActiveTrackTargetState getState() {
    }

    public int getTargetIndex() {
    }

    public RectF getTargetRect() {
        return this.targetRect;
    }

    public ActiveTrackTargetType getType() {
    }

    @Override
    public int hashCode() {
    }

    private boolean isAutoSensedSubjectsEquals(Object object0) {
        if(this.autoSensedSubjects == null && object0 == null) {
            return true;
        }
        SubjectSensingState[] arr_subjectSensingState = this.autoSensedSubjects;
        if(arr_subjectSensingState != null && object0 != null) {
            return !arr_subjectSensingState.getClass().isArray() || !object0.getClass().isArray() ? this.autoSensedSubjects.equals(object0) : this.arrayEquals(this.autoSensedSubjects, object0);
        }
        return false;
    }

    @Override
    public String toString() {
        return "{state=" + this.state + ", type=" + this.type + ", targetRect=" + this.targetRect + ", targetIndex=" + this.targetIndex + ", completionPercentage=" + this.completionPercentage + ", reason=" + this.reason + '}';
    }

    class dji.common.mission.activetrack.ActiveTrackTrackingState.1 {
    }

}

