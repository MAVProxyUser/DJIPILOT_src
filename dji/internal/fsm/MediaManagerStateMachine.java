package dji.internal.fsm;

import com.dji.mapkit.core.models.DJILatLng;
import dji.internal.media.FileListHandlerBase;
import dji.tools.sm.IState;
import java.lang.ref.WeakReference;
import java.util.List;

public class MediaManagerStateMachine extends MediaManagerSMDecorator {
    public interface Callback {
        void onStateChange(IState arg1);
    }

    class StateDeleting extends MediaManagerBaseState {
        public StateDeleting(MediaManagerSMDecorator mediaManagerSMDecorator0) {
            super(mediaManagerSMDecorator0, MediaManagerStateMachine.access$000(mediaManagerStateMachine0));
        }
    }

    class StateIncomplete extends MediaManagerBaseState {
        public StateIncomplete(MediaManagerStateMachine mediaManagerStateMachine0, MediaManagerSMDecorator mediaManagerSMDecorator0) {
        }
    }

    class StateRenaming extends MediaManagerBaseState {
        public StateRenaming(MediaManagerStateMachine mediaManagerStateMachine0, MediaManagerSMDecorator mediaManagerSMDecorator0) {
        }
    }

    class StateReset extends MediaManagerBaseState {
        public StateReset(MediaManagerSMDecorator mediaManagerSMDecorator0) {
            super(mediaManagerSMDecorator0, MediaManagerStateMachine.access$000(mediaManagerStateMachine0));
        }
    }

    class StateSyncing extends MediaManagerBaseState {
        public StateSyncing(MediaManagerStateMachine mediaManagerStateMachine0, MediaManagerSMDecorator mediaManagerSMDecorator0) {
        }
    }

    class StateUnknown extends MediaManagerBaseState {
        public StateUnknown(MediaManagerSMDecorator mediaManagerSMDecorator0) {
            super(mediaManagerSMDecorator0, MediaManagerStateMachine.access$000(mediaManagerStateMachine0));
        }
    }

    class StateUpToDate extends MediaManagerBaseState {
        public StateUpToDate(MediaManagerStateMachine mediaManagerStateMachine0, MediaManagerSMDecorator mediaManagerSMDecorator0) {
        }
    }

    public static int MSG_DELETE_FILES_FAILED;
    public static int MSG_DELETING_FILES;
    public static int MSG_FETCHING_FILES_SUCCESSFULLY;
    public static int MSG_RENAMING_FILE;
    public static int MSG_RENAMING_FILE_FAILED;
    public static int MSG_REVERT_TO_RESET;
    public static int MSG_START_REFRESH_FILE_LIST;
    public static int MSG_UPDATE_TO_INCOMPLETE;
    public static int MSG_UPDATE_TO_UNKNOWN;
    public static int MSG_UPDATE_TO_UP_TO_DATE;
    private List callback;
    private DJILatLng mCurProcessPos;
    private MediaManagerBaseState stateDeleting;
    private MediaManagerBaseState stateIncomplete;
    private MediaManagerBaseState stateRenaming;
    private MediaManagerBaseState stateReset;
    private MediaManagerBaseState stateSyncing;
    private MediaManagerBaseState stateUnknown;
    private MediaManagerBaseState stateUpToDate;
    private WeakReference weMediaFileListHandler;

    static {
    }

    public MediaManagerStateMachine(String s, FileListHandlerBase fileListHandlerBase0) {
    }

    static List access$000(MediaManagerStateMachine mediaManagerStateMachine0) {
    }

    public void addCallback(Callback mediaManagerStateMachine$Callback0) {
    }

    public void removeCallback(Callback mediaManagerStateMachine$Callback0) {
    }

    private boolean showOperationContinue() {
        return (this.mCurProcessPos.isAvailable()) && this.weMediaFileListHandler.get() != null;
    }
}

