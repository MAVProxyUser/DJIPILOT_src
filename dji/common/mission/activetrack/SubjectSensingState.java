package dji.common.mission.activetrack;

import android.graphics.RectF;

public class SubjectSensingState {
    private final int index;
    private final ActiveTrackTargetState state;
    private final RectF targetRect;
    private final ActiveTrackTargetType targetType;

    public SubjectSensingState(ActiveTrackTargetState activeTrackTargetState0, ActiveTrackTargetType activeTrackTargetType0, RectF rectF0, int v) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getIndex() {
    }

    public ActiveTrackTargetState getState() {
        return this.state;
    }

    public RectF getTargetRect() {
        return this.targetRect;
    }

    public ActiveTrackTargetType getTargetType() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getState() == null ? 0 : this.getState().hashCode();
        int v2 = this.getTargetType() == null ? 0 : this.getTargetType().hashCode();
        if(this.getTargetRect() != null) {
            v = this.getTargetRect().hashCode();
        }
        return ((v1 * 0x1F + v2) * 0x1F + v) * 0x1F + this.getIndex();
    }
}

