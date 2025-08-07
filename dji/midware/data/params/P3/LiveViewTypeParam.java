package dji.midware.data.params.P3;

import dji.midware.data.model.common.OperationType;

public class LiveViewTypeParam {
    public static final class LiveViewTypeParamBuilder {
        private OperationType kIB;
        private int kIC;

        public LiveViewTypeParamBuilder QH(int v) {
            this.kIC = v;
            return this;
        }

        public LiveViewTypeParamBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OperationType operationType0) {
        }

        public static LiveViewTypeParamBuilder create() {
        }

        public LiveViewTypeParam dyu() {
            LiveViewTypeParam liveViewTypeParam0 = new LiveViewTypeParam();
            LiveViewTypeParam.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveViewTypeParam0, this.kIC);
            LiveViewTypeParam.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveViewTypeParam0, this.kIB);
            return liveViewTypeParam0;
        }
    }

    private OperationType kIB;
    private int kIC;

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveViewTypeParam liveViewTypeParam0, int v) {
    }

    static OperationType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveViewTypeParam liveViewTypeParam0, OperationType operationType0) {
    }

    public OperationType dyt() {
        return this.kIB;
    }

    public int getCameraLiveViewType() {
    }
}

