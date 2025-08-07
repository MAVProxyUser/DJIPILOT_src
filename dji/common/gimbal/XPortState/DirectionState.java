package dji.common.gimbal.XPortState;

public class DirectionState {
    public static final class Builder {
        private DirectionAdjustmentResult adjustmentResultFB;
        private DirectionAdjustmentResult adjustmentResultLR;
        private DirectionAdjustmentResult adjustmentResultUD;
        private SuggestedDirectionAdjustment adjustmentSuggestionFB;
        private SuggestedDirectionAdjustment adjustmentSuggestionLR;
        private SuggestedDirectionAdjustment adjustmentSuggestionUD;

        public static Builder aDirectionState() {
        }

        public Builder adjustmentResultFB(DirectionAdjustmentResult directionAdjustmentResult0) {
        }

        public Builder adjustmentResultLR(DirectionAdjustmentResult directionAdjustmentResult0) {
        }

        public Builder adjustmentResultUD(DirectionAdjustmentResult directionAdjustmentResult0) {
        }

        public Builder adjustmentSuggestionFB(SuggestedDirectionAdjustment suggestedDirectionAdjustment0) {
            this.adjustmentSuggestionFB = suggestedDirectionAdjustment0;
            return this;
        }

        public Builder adjustmentSuggestionLR(SuggestedDirectionAdjustment suggestedDirectionAdjustment0) {
        }

        public Builder adjustmentSuggestionUD(SuggestedDirectionAdjustment suggestedDirectionAdjustment0) {
            this.adjustmentSuggestionUD = suggestedDirectionAdjustment0;
            return this;
        }

        public DirectionState build() {
        }
    }

    private DirectionAdjustmentResult adjustmentResultFB;
    private DirectionAdjustmentResult adjustmentResultLR;
    private DirectionAdjustmentResult adjustmentResultUD;
    private SuggestedDirectionAdjustment adjustmentSuggestionFB;
    private SuggestedDirectionAdjustment adjustmentSuggestionLR;
    private SuggestedDirectionAdjustment adjustmentSuggestionUD;

    private DirectionState() {
    }

    DirectionState(dji.common.gimbal.XPortState.DirectionState.1 directionState$10) {
    }

    static DirectionAdjustmentResult access$102(DirectionState directionState0, DirectionAdjustmentResult directionAdjustmentResult0) {
    }

    static DirectionAdjustmentResult access$202(DirectionState directionState0, DirectionAdjustmentResult directionAdjustmentResult0) {
    }

    static DirectionAdjustmentResult access$302(DirectionState directionState0, DirectionAdjustmentResult directionAdjustmentResult0) {
    }

    static SuggestedDirectionAdjustment access$402(DirectionState directionState0, SuggestedDirectionAdjustment suggestedDirectionAdjustment0) {
    }

    static SuggestedDirectionAdjustment access$502(DirectionState directionState0, SuggestedDirectionAdjustment suggestedDirectionAdjustment0) {
    }

    static SuggestedDirectionAdjustment access$602(DirectionState directionState0, SuggestedDirectionAdjustment suggestedDirectionAdjustment0) {
    }

    public DirectionAdjustmentResult getAdjustmentResultFB() {
    }

    public DirectionAdjustmentResult getAdjustmentResultLR() {
    }

    public DirectionAdjustmentResult getAdjustmentResultUD() {
    }

    public SuggestedDirectionAdjustment getAdjustmentSuggestionFB() {
    }

    public SuggestedDirectionAdjustment getAdjustmentSuggestionLR() {
        return this.adjustmentSuggestionLR;
    }

    public SuggestedDirectionAdjustment getAdjustmentSuggestionUD() {
    }

    class dji.common.gimbal.XPortState.DirectionState.1 {
    }

}

