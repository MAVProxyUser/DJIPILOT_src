package dji.common.error;

import dji.midware.data.config.P3.Ccode;

public class DJIAccessoryAggregationError extends DJIError {
    public static final DJIAccessoryAggregationError ACCESSORY_NOT_CONNECTED_ERROR;
    public static final DJIAccessoryAggregationError CANCELED_BY_USER;
    public static final DJIAccessoryAggregationError DATA_CORRUPTION_ERROR;
    public static final DJIAccessoryAggregationError DATA_TRANSMISSION_DISCONNECTION_ERROR;
    public static final DJIAccessoryAggregationError DUPLICATION_OF_FILE_NAME;
    public static final DJIAccessoryAggregationError FILE_CREATED_ERROR;
    public static final DJIAccessoryAggregationError FILE_INDEX_UNAVAIABLE_ERROR;
    public static final DJIAccessoryAggregationError FILE_NAME_EMPTY_ERROR;
    public static final DJIAccessoryAggregationError FILE_NAME_LENGTH_INVALID;
    public static final DJIAccessoryAggregationError FILE_NOT_EXIST_ERROR;
    public static final DJIAccessoryAggregationError INTERRUPTED_BY_TIMEOUT_ERROR;
    public static final DJIAccessoryAggregationError REJECTED_BY_FIRMWARE;
    public static final DJIAccessoryAggregationError RENAME_FILE_ERROR;
    public static final DJIAccessoryAggregationError STORAGE_FULL;
    public static final DJIAccessoryAggregationError WRONG_DATA_TRANSIMISSION_STATE;

    static {
    }

    private DJIAccessoryAggregationError(String s) {
    }

    @Override  // dji.common.error.DJIError
    public static DJIError getDJIError(Ccode ccode0) {
    }

    class dji.common.error.DJIAccessoryAggregationError.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;

        static {
        }
    }

}

