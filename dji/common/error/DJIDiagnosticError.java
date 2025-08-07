package dji.common.error;

public class DJIDiagnosticError extends DJIError {
    public static final DJIDiagnosticError COMPRESS_FILE_ERROR;
    public static final DJIDiagnosticError COMPRESS_TIMEOUT;
    public static final DJIDiagnosticError CONNECT_FTP_SERVER_FAILED;
    public static final DJIDiagnosticError EXPORT_ILLEGAL;
    public static final DJIDiagnosticError EXPORT_INPROCESS;
    public static final DJIDiagnosticError EXPORT_SELECT_FAILURE;
    public static final DJIDiagnosticError EXPORT_SELECT_INPROCESS;
    public static final DJIDiagnosticError EXPORT_SELECT_INVALID;
    public static final DJIDiagnosticError EXPORT_SELECT_NEEDSTART;
    public static final DJIDiagnosticError EXPORT_SELECT_NOMEM;
    public static final DJIDiagnosticError EXPORT_SELECT_OVERSIZE;
    public static final DJIDiagnosticError FTP_DOWNLOAD_FAILED;
    public static final DJIDiagnosticError FTP_FILE_NOT_FOUND;
    public static final DJIDiagnosticError GET_INFO_LIST_FAILED;
    public static final DJIDiagnosticError LOCAL_FILE_CREATE_FAILED;
    public static final DJIDiagnosticError LOCAL_FILE_NOT_FOUND;
    public static final DJIDiagnosticError REQUEST_DOWNLOAD_TIMEOUT;
    public static final DJIDiagnosticError REQUEST_UPLOAD_FAILED;
    public static final DJIDiagnosticError UPLOAD_FILE_CANCELED;
    public static final DJIDiagnosticError UPLOAD_FILE_FAILED;
    public static final DJIDiagnosticError UPLOAD_FILE_INVALID;
    public static final DJIDiagnosticError UPLOAD_FILE_NOT_EXISTS;
    public static final DJIDiagnosticError UPLOAD_PARAM_INVALID;
    public static final DJIDiagnosticError WRITE_DB_RECORD_ERROR;

    static {
    }

    private DJIDiagnosticError(String s) {
    }

    private DJIDiagnosticError(String s, int v) {
    }

    public static DJIDiagnosticError getError(int v) {
    }

    public static DJIDiagnosticError getError(Throwable throwable0) {
        try {
            int v = (int)Integer.valueOf(throwable0.getMessage());
            return v == 0 ? new DJIDiagnosticError(throwable0.getMessage()) : DJIDiagnosticError.getError(v);
        }
        catch(NumberFormatException unused_ex) {
            return new DJIDiagnosticError(throwable0.getMessage());
        }
    }

    public static DJIDiagnosticError getFTPPortError(int v) {
    }

    public static Throwable getThrowable(int v) {
    }

    class dji.common.error.DJIDiagnosticError.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;

        static {
        }
    }

}

