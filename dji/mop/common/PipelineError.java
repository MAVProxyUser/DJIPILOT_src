package dji.mop.common;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;

public class PipelineError extends DJIError {
    public static final PipelineError BUSY_OPERATION;
    public static final PipelineError CLOSED;
    public static final PipelineError CLOSING;
    public static final PipelineError CONNECTING;
    public static final PipelineError CONNECTION_REFUSED;
    public static final PipelineError CRC_CHECK_FAILED;
    public static final PipelineError ID_OCCUPIED;
    public static final PipelineError INTERNAL_STATUS_ERROR;
    public static final PipelineError INVALID_PARAMETERS;
    public static final PipelineError LINK_BREAK;
    public static final PipelineError NOT_CONNECTED;
    public static final PipelineError NOT_ENOUGH_MEMORY;
    public static final PipelineError NOT_READY;
    public static final PipelineError RECEIVE_FAILED;
    public static final PipelineError RESOURCES_NOT_AVAILABLE;
    public static final PipelineError SEND_FAILED;
    public static final PipelineError TIMEOUT;
    public static final PipelineError UNACCEPTABLE_OPERATIONS;
    public static final PipelineError UNKNOWN;

    static {
        PipelineError.UNKNOWN = new PipelineError("DJIPipelineError: Unknown.", -10001);
        PipelineError.CRC_CHECK_FAILED = new PipelineError("DJIPipelineError: CRC check failed.", -10002);
        PipelineError.INVALID_PARAMETERS = new PipelineError("DJIPipelineError: Invalid Parameters.", -10003);
        PipelineError.NOT_ENOUGH_MEMORY = new PipelineError("DJIPipelineError: Not enough memory.", -10004);
        PipelineError.NOT_READY = new PipelineError("DJIPipelineError: Usually occurs when allocating the local pipeline ID.", -10005);
        PipelineError.SEND_FAILED = new PipelineError("DJIPipelineError: Send data exception.", -10006);
        PipelineError.RECEIVE_FAILED = new PipelineError("DJIPipelineError: Receiving data exceptions.", -10007);
        PipelineError.TIMEOUT = new PipelineError("DJIPipelineError: Timeout error.", -10008);
        PipelineError.BUSY_OPERATION = new PipelineError("DJIPipelineError: Busy now, please try again later.", -10009);
        PipelineError.UNACCEPTABLE_OPERATIONS = new PipelineError("DJIPipelineError: TResource occupied, please select another ID connection.", -10010);
        PipelineError.CLOSED = new PipelineError("DJIPipelineError: Connection closed, no need to call again.", -10011);
        PipelineError.CONNECTING = new PipelineError("DJIPipelineError: Connecting, no need to call again.", -10012);
        PipelineError.RESOURCES_NOT_AVAILABLE = new PipelineError("DJIPipelineError: Local resources are ineffective and unavailable. Please recreate.", -10013);
        PipelineError.CLOSING = new PipelineError("DJIPipelineError: Connection closing, no need to call again.", -10014);
        PipelineError.NOT_CONNECTED = new PipelineError("DJIPipelineError: Connection has not established.", -10015);
        PipelineError.LINK_BREAK = new PipelineError("DJIPipelineError: Link broken, please check the connection with the aircraft.", -10016);
        PipelineError.CONNECTION_REFUSED = new PipelineError("DJIPipelineError: The target device refuses to connect.", -10017);
        PipelineError.ID_OCCUPIED = new PipelineError("DJIPipelineError: Duplicated binding is not allowed. Please try to bind with a new ID.", -10018);
        PipelineError.INTERNAL_STATUS_ERROR = new PipelineError("DJIPipelineError: Internal status error. Please recreate the Pipeline object.", -10019);
    }

    protected PipelineError(String s, int v) {
    }

    public static void callback(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public static PipelineError getDJIError(int v) {
    }

    @Override  // dji.common.error.DJIError
    public String toString() {
    }
}

