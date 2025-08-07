package dji.common.mission.activetrack;

import android.graphics.RectF;

public class ActiveTrackMission {
    private ActiveTrackMode mode;
    private QuickShotMode quickShotMode;
    private static int s_index;
    private int targetIndex;
    private RectF targetRect;

    public ActiveTrackMission() {
    }

    public ActiveTrackMission(RectF rectF0, ActiveTrackMode activeTrackMode0) {
        this.targetRect = rectF0;
        this.mode = activeTrackMode0;
        int v = ActiveTrackMission.s_index;
        ActiveTrackMission.s_index = v + 1;
        this.targetIndex = v;
        if(ActiveTrackMission.s_index > 1000) {
            ActiveTrackMission.s_index = 0;
        }
    }

    @Override
    public boolean equals(Object object0) {
    }

    public ActiveTrackMode getMode() {
    }

    public QuickShotMode getQuickShotMode() {
    }

    public int getTargetIndex() {
    }

    public RectF getTargetRect() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = ((this.targetRect == null ? 0 : this.targetRect.hashCode()) * 0x1F + this.targetIndex) * 0x1F;
        int v2 = this.mode == null ? 0 : this.mode.hashCode();
        QuickShotMode quickShotMode0 = this.quickShotMode;
        if(quickShotMode0 != null) {
            v = quickShotMode0.hashCode();
        }
        return (v1 + v2) * 0x1F + v;
    }

    private boolean isNormalized(double f) {
        return 0L <= ((long)f) && ((long)f) <= 0x3FF0000000000000L;
    }

    public boolean isValid() {
        return (this.isNormalized(((double)this.targetRect.centerX()))) && (this.isNormalized(((double)this.targetRect.centerY()))) && (this.targetIndex >= 0 && this.targetIndex <= 1000 && this.mode != ActiveTrackMode.UNKNOWN);
    }

    public void setMode(ActiveTrackMode activeTrackMode0) {
    }

    public void setQuickShotMode(QuickShotMode quickShotMode0) {
    }

    public void setTargetIndex(int v) {
    }

    public void setTargetRect(RectF rectF0) {
    }
}

