package com.dji.industry.pilot.data.exception;

import com.dji.industry.pilot.data.R.string;
import dji.common.error.DJIDiagnosticError;
import dji.common.error.DJIError;
import dji.midware.util.ContextUtil;

public class DiagnosticErrorException extends DjiSdkErrorException {
    private boolean mIsDownloadError;
    private boolean mIsUploadError;
    private Throwable mThrowable;

    public DiagnosticErrorException(DJIError dJIError0) {
    }

    private Throwable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
        if((dJIError0 instanceof DJIDiagnosticError)) {
            if(dJIError0 == DJIDiagnosticError.EXPORT_INPROCESS) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_export_inprocess));
            }
            if(dJIError0 == DJIDiagnosticError.EXPORT_ILLEGAL) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_export_illegal));
            }
            if(dJIError0 == DJIDiagnosticError.EXPORT_SELECT_INVALID) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_export_select_invalid));
            }
            if(dJIError0 == DJIDiagnosticError.EXPORT_SELECT_OVERSIZE) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_export_select_oversize));
            }
            if(dJIError0 == DJIDiagnosticError.EXPORT_SELECT_NOMEM) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_export_select_nomem));
            }
            if(dJIError0 == DJIDiagnosticError.EXPORT_SELECT_INPROCESS) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_export_select_inprocess));
            }
            if(dJIError0 == DJIDiagnosticError.EXPORT_SELECT_NEEDSTART) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_export_select_need_start));
            }
            if(dJIError0 == DJIDiagnosticError.EXPORT_SELECT_FAILURE) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_export_select_failure));
            }
            if(dJIError0 == DJIDiagnosticError.REQUEST_DOWNLOAD_TIMEOUT) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_request_download_timeout));
            }
            if(dJIError0 == DJIDiagnosticError.COMPRESS_TIMEOUT) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_compress_timeout));
            }
            if(dJIError0 == DJIDiagnosticError.GET_INFO_LIST_FAILED) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_get_info_list_failure));
            }
            if(dJIError0 == DJIDiagnosticError.CONNECT_FTP_SERVER_FAILED) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_connect_ftp_server_failed));
            }
            if(dJIError0 == DJIDiagnosticError.FTP_FILE_NOT_FOUND) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_ftp_file_not_found));
            }
            if(dJIError0 == DJIDiagnosticError.FTP_DOWNLOAD_FAILED) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_ftp_download_failed));
            }
            if(dJIError0 == DJIDiagnosticError.LOCAL_FILE_CREATE_FAILED) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_local_file_create_failed));
            }
            if(dJIError0 == DJIDiagnosticError.LOCAL_FILE_NOT_FOUND) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_local_file_not_found));
            }
            if(dJIError0 == DJIDiagnosticError.COMPRESS_FILE_ERROR) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_compress_file_error));
            }
            if(dJIError0 == DJIDiagnosticError.REQUEST_UPLOAD_FAILED) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_request_upload_failed));
            }
            if(dJIError0 == DJIDiagnosticError.UPLOAD_PARAM_INVALID) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_upload_param_invalid));
            }
            if(dJIError0 == DJIDiagnosticError.UPLOAD_FILE_NOT_EXISTS) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_upload_file_not_exists));
            }
            if(dJIError0 == DJIDiagnosticError.UPLOAD_FILE_FAILED) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_upload_file_failed));
            }
            if(dJIError0 == DJIDiagnosticError.UPLOAD_FILE_CANCELED) {
                return new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_upload_file_canceled));
            }
            return dJIError0 == DJIDiagnosticError.WRITE_DB_RECORD_ERROR ? new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_write_db_record_error)) : new Throwable(ContextUtil.getContext().getString(string.error_diagnostic_unknown));
        }
        return new Throwable(dJIError0.getDescription());
    }

    public String getErrorMsg() {
        return this.mThrowable.getMessage();
    }

    public boolean isDownloadError() {
        return this.mIsDownloadError;
    }

    public boolean isUploadError() {
    }
}

