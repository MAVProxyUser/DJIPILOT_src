package com.amap.api.services.core;

public class AMapException extends Exception {
    public static final String AMAP_ACCESS_TOO_FREQUENT;
    public static final String AMAP_CLIENT_ERRORCODE_MISSSING;
    public static final String AMAP_CLIENT_ERRORCODE_MISSSING_TPPE;
    public static final String AMAP_CLIENT_ERROR_PROTOCOL;
    public static final String AMAP_CLIENT_INVALID_PARAMETER;
    public static final String AMAP_CLIENT_IO_EXCEPTION;
    public static final String AMAP_CLIENT_NEARBY_NULL_RESULT;
    public static final String AMAP_CLIENT_NETWORK_EXCEPTION;
    public static final String AMAP_CLIENT_NULLPOINT_EXCEPTION;
    public static final String AMAP_CLIENT_SOCKET_TIMEOUT_EXCEPTION;
    public static final String AMAP_CLIENT_UNKNOWHOST_EXCEPTION;
    public static final String AMAP_CLIENT_UNKNOWN_ERROR;
    public static final String AMAP_CLIENT_UNKNOWN_ERROR_TYPE;
    public static final String AMAP_CLIENT_UPLOADAUTO_STARTED_ERROR;
    public static final String AMAP_CLIENT_UPLOAD_LOCATION_ERROR;
    public static final String AMAP_CLIENT_UPLOAD_TOO_FREQUENT;
    public static final String AMAP_CLIENT_URL_EXCEPTION;
    public static final String AMAP_CLIENT_USERID_ILLEGAL;
    public static final String AMAP_DAILY_QUERY_OVER_LIMIT;
    public static final String AMAP_ENGINE_CONNECT_TIMEOUT;
    public static final String AMAP_ENGINE_RESPONSE_DATA_ERROR;
    public static final String AMAP_ENGINE_RESPONSE_ERROR;
    public static final String AMAP_ENGINE_RETURN_TIMEOUT;
    public static final String AMAP_ENGINE_TABLEID_NOT_EXIST;
    public static final int AMAP_ERROR_CORE;
    public static final int AMAP_ERROR_LOCAL;
    public static final int AMAP_ERROR_LOCAL_STANDARDIZED;
    public static final int AMAP_ERROR_REST;
    public static final String AMAP_ID_NOT_EXIST;
    public static final String AMAP_INSUFFICIENT_PRIVILEGES;
    public static final String AMAP_INVALID_USER_DOMAIN;
    public static final String AMAP_INVALID_USER_IP;
    public static final String AMAP_INVALID_USER_KEY;
    public static final String AMAP_INVALID_USER_SCODE;
    public static final String AMAP_IP_QUERY_OVER_LIMIT;
    public static final String AMAP_NEARBY_INVALID_USERID;
    public static final String AMAP_NEARBY_KEY_NOT_BIND;
    public static final String AMAP_NOT_SUPPORT_HTTPS;
    public static final String AMAP_OVER_DIRECTION_RANGE;
    public static final String AMAP_ROUTE_FAIL;
    public static final String AMAP_ROUTE_NO_ROADS_NEARBY;
    public static final String AMAP_ROUTE_OUT_OF_SERVICE;
    public static final String AMAP_SERVICE_ILLEGAL_REQUEST;
    public static final String AMAP_SERVICE_INVALID_PARAMS;
    public static final String AMAP_SERVICE_MAINTENANCE;
    public static final String AMAP_SERVICE_MISSING_REQUIRED_PARAMS;
    public static final String AMAP_SERVICE_NOT_AVAILBALE;
    public static final String AMAP_SERVICE_TABLEID_NOT_EXIST;
    public static final String AMAP_SERVICE_UNKNOWN_ERROR;
    public static final String AMAP_SHARE_FAILURE;
    public static final String AMAP_SHARE_LICENSE_IS_EXPIRED;
    public static final String AMAP_SHARE_SIGNATURE_FAILURE;
    public static final String AMAP_SIGNATURE_ERROR;
    public static final String AMAP_USERKEY_PLAT_NOMATCH;
    public static final String AMAP_USER_KEY_RECYCLED;
    public static final int CODE_AMAP_ACCESS_TOO_FREQUENT;
    public static final int CODE_AMAP_CLIENT_ERRORCODE_MISSSING;
    public static final int CODE_AMAP_CLIENT_ERROR_PROTOCOL;
    public static final int CODE_AMAP_CLIENT_INVALID_PARAMETER;
    public static final int CODE_AMAP_CLIENT_IO_EXCEPTION;
    public static final int CODE_AMAP_CLIENT_NEARBY_NULL_RESULT;
    public static final int CODE_AMAP_CLIENT_NETWORK_EXCEPTION;
    public static final int CODE_AMAP_CLIENT_NULLPOINT_EXCEPTION;
    public static final int CODE_AMAP_CLIENT_SOCKET_TIMEOUT_EXCEPTION;
    public static final int CODE_AMAP_CLIENT_UNKNOWHOST_EXCEPTION;
    public static final int CODE_AMAP_CLIENT_UNKNOWN_ERROR;
    public static final int CODE_AMAP_CLIENT_UPLOADAUTO_STARTED_ERROR;
    public static final int CODE_AMAP_CLIENT_UPLOAD_LOCATION_ERROR;
    public static final int CODE_AMAP_CLIENT_UPLOAD_TOO_FREQUENT;
    public static final int CODE_AMAP_CLIENT_URL_EXCEPTION;
    public static final int CODE_AMAP_CLIENT_USERID_ILLEGAL;
    public static final int CODE_AMAP_DAILY_QUERY_OVER_LIMIT;
    public static final int CODE_AMAP_ENGINE_CONNECT_TIMEOUT;
    public static final int CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR;
    public static final int CODE_AMAP_ENGINE_RESPONSE_ERROR;
    public static final int CODE_AMAP_ENGINE_RETURN_TIMEOUT;
    public static final int CODE_AMAP_ENGINE_TABLEID_NOT_EXIST;
    public static final int CODE_AMAP_ID_NOT_EXIST;
    public static final int CODE_AMAP_INSUFFICIENT_PRIVILEGES;
    public static final int CODE_AMAP_INVALID_USER_DOMAIN;
    public static final int CODE_AMAP_INVALID_USER_IP;
    public static final int CODE_AMAP_INVALID_USER_KEY;
    public static final int CODE_AMAP_INVALID_USER_SCODE;
    public static final int CODE_AMAP_IP_QUERY_OVER_LIMIT;
    public static final int CODE_AMAP_NEARBY_INVALID_USERID;
    public static final int CODE_AMAP_NEARBY_KEY_NOT_BIND;
    public static final int CODE_AMAP_NOT_SUPPORT_HTTPS;
    public static final int CODE_AMAP_OVER_DIRECTION_RANGE;
    public static final int CODE_AMAP_ROUTE_FAIL;
    public static final int CODE_AMAP_ROUTE_NO_ROADS_NEARBY;
    public static final int CODE_AMAP_ROUTE_OUT_OF_SERVICE;
    public static final int CODE_AMAP_SERVICE_ILLEGAL_REQUEST;
    public static final int CODE_AMAP_SERVICE_INVALID_PARAMS;
    public static final int CODE_AMAP_SERVICE_MAINTENANCE;
    public static final int CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS;
    public static final int CODE_AMAP_SERVICE_NOT_AVAILBALE;
    public static final int CODE_AMAP_SERVICE_TABLEID_NOT_EXIST;
    public static final int CODE_AMAP_SERVICE_UNKNOWN_ERROR;
    public static final int CODE_AMAP_SHARE_FAILURE;
    public static final int CODE_AMAP_SHARE_LICENSE_IS_EXPIRED;
    public static final int CODE_AMAP_SHARE_SIGNATURE_FAILURE;
    public static final int CODE_AMAP_SIGNATURE_ERROR;
    public static final int CODE_AMAP_SUCCESS;
    public static final int CODE_AMAP_USERKEY_PLAT_NOMATCH;
    public static final int CODE_AMAP_USER_KEY_RECYCLED;
    private int a;
    private String b;
    private String c;
    private int d;

    public AMapException() {
    }

    public AMapException(String s) {
    }

    public AMapException(String s, int v, String s1) {
    }

    private void a(String s) {
    }

    public int getErrorCode() {
    }

    public int getErrorLevel() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public String getErrorMessage() {
    }

    public String getErrorType() {
    }
}

