package dji.mop.common;

import dji.common.util.CommonCallbacks.CompletionCallback;
import java.util.Map;

public interface Pipelines {
    void connect(int arg1, TransmissionControlType arg2, CompletionCallback arg3);

    void disconnect(int arg1, CompletionCallback arg2);

    Pipeline getPipeline(int arg1);

    Map getPipelines();
}

