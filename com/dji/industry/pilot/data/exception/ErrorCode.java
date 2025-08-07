package com.dji.industry.pilot.data.exception;

import android.text.TextUtils;
import com.dji.industry.pandora.utils.AndUtil;
import dji.common.error.DJIError;
import dji.common.error.DJIMissionError;
import dji.common.error.DJIWaypointV2Error;
import dji.midware.data.config.P3.NavigationErrCode;

public class ErrorCode {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AccountError extends Enum implements Error {
        public static final enum AccountError ACCOUNT_AUTO_FROZEN;
        public static final enum AccountError ACCOUNT_MANUAL_FROZEN;
        public static final enum AccountError ACTIVE_CODE_NOT_FOUND;
        public static final enum AccountError BAD_PARAM;
        public static final enum AccountError DELETE_FAIL;
        public static final enum AccountError EMAIL_BOUND_MOBILE;
        public static final enum AccountError EMAIL_EXIST;
        public static final enum AccountError EMAIL_NOT_EXIST;
        public static final enum AccountError EMAIL_REGISTERED;
        public static final enum AccountError EMAIL_SEND_FAIL;
        public static final enum AccountError FILGHTHUB_AIRCRAFT_NOT_IN_TEAM;
        public static final enum AccountError FLIGHTHUB_ACCESS_FOLDER_FAIL;
        public static final enum AccountError FLIGHTHUB_ACCOUNT_ERROR;
        public static final enum AccountError FLIGHTHUB_ACCOUNT_HAS_DELETE;
        public static final enum AccountError FLIGHTHUB_ACCOUNT_HAS_JOINED;
        public static final enum AccountError FLIGHTHUB_ACCOUNT_INCORRECT;
        public static final enum AccountError FLIGHTHUB_ACCOUNT_NOT_EXIST;
        public static final enum AccountError FLIGHTHUB_AIRCRAFT_LIMIT;
        public static final enum AccountError FLIGHTHUB_AUTH_FAIL;
        public static final enum AccountError FLIGHTHUB_AUTH_LIMIT;
        public static final enum AccountError FLIGHTHUB_BOUND_STATION;
        public static final enum AccountError FLIGHTHUB_DEVICE_NOT_EXISTED;
        public static final enum AccountError FLIGHTHUB_EMAIL_HAVE_SENT;
        public static final enum AccountError FLIGHTHUB_FILE_NOT_FOUND;
        public static final enum AccountError FLIGHTHUB_FLIGHTHUB_NOT_FOUND;
        public static final enum AccountError FLIGHTHUB_FLIGHTHUB_SERVER_ERROR_500;
        public static final enum AccountError FLIGHTHUB_FLIGHTHUB_SERVER_ERROR_503;
        public static final enum AccountError FLIGHTHUB_FLIGHTHUB_UNAUTH;
        public static final enum AccountError FLIGHTHUB_INTERFACE_CALL_FAILED;
        public static final enum AccountError FLIGHTHUB_INVALID_PARAMS;
        public static final enum AccountError FLIGHTHUB_INVALID_TYPE;
        public static final enum AccountError FLIGHTHUB_INVITED_SUCCESS;
        public static final enum AccountError FLIGHTHUB_IS_ABANDON;
        public static final enum AccountError FLIGHTHUB_IS_ACTIVE;
        public static final enum AccountError FLIGHTHUB_LOGGED_AGAIN;
        public static final enum AccountError FLIGHTHUB_LOGOUT_ERROR;
        public static final enum AccountError FLIGHTHUB_MEMBER_LIMIT;
        public static final enum AccountError FLIGHTHUB_MESSAGE_NOT_EXISTED;
        public static final enum AccountError FLIGHTHUB_MODIFY_TITLE_FAIL;
        public static final enum AccountError FLIGHTHUB_NAME_EXISTED;
        public static final enum AccountError FLIGHTHUB_NOT_COMPANY_MEMBER;
        public static final enum AccountError FLIGHTHUB_NO_BINDING_STATION;
        public static final enum AccountError FLIGHTHUB_NO_PERMISSION;
        public static final enum AccountError FLIGHTHUB_NO_RECORD;
        public static final enum AccountError FLIGHTHUB_NO_USER_RECORD;
        public static final enum AccountError FLIGHTHUB_NUMBER_EXCHANGED_ERROR;
        public static final enum AccountError FLIGHTHUB_OLD_PASSWORD_ERROR;
        public static final enum AccountError FLIGHTHUB_PASSWORD_REGEX;
        public static final enum AccountError FLIGHTHUB_RENAME_INCORRECT;
        public static final enum AccountError FLIGHTHUB_REPEAT_RECORD;
        public static final enum AccountError FLIGHTHUB_REST_WITHIN_PERMISSION;
        public static final enum AccountError FLIGHTHUB_SESSION_EXPIRED;
        public static final enum AccountError FLIGHTHUB_SN_REBOUND;
        public static final enum AccountError FLIGHTHUB_SUPPLIER_EMAIL_ERROR;
        public static final enum AccountError FLIGHTHUB_TEAM_NOT_EXISTED;
        public static final enum AccountError FLIGHTHUB_USERNAME_ERROR;
        public static final enum AccountError FLIGHTHUB_USER_EMAIL_ERROR;
        public static final enum AccountError FLIGHTHUB_VIDEO_RECORD_ERROR;
        public static final enum AccountError FLIGHTHUB_VIDEO_RECORD_EXIST;
        public static final enum AccountError FORCE_USE_VERIFY_CODE;
        public static final enum AccountError INSERT_FAIL;
        public static final enum AccountError INVALID_ACCOUNT_FORMAT;
        public static final enum AccountError INVALID_EMAIL;
        public static final enum AccountError INVALID_ID;
        public static final enum AccountError INVALID_META_KEY;
        public static final enum AccountError INVALID_MOBILE;
        public static final enum AccountError INVALID_PARAM;
        public static final enum AccountError INVALID_PASSWORD;
        public static final enum AccountError INVALID_PRESET_ID;
        public static final enum AccountError INVALID_SIGN;
        public static final enum AccountError INVALID_SMS_CODE;
        public static final enum AccountError INVALID_TICKET;
        public static final enum AccountError INVALID_TOKEN;
        public static final enum AccountError LINK_FAIL;
        public static final enum AccountError MOBILE_BOUND_EMAIL;
        public static final enum AccountError MOBILE_REGISTERED;
        public static final enum AccountError NEED_ACTIVE_CODE;
        public static final enum AccountError NICK_EXIST;
        public static final enum AccountError NOT_LOGIN;
        public static final enum AccountError NOT_SUPPORTED;
        public static final enum AccountError NO_ID_NICK;
        public static final enum AccountError ONLY_GET;
        public static final enum AccountError ONLY_POST;
        public static final enum AccountError PASSWORD_ERR;
        public static final enum AccountError PASSWORD_INCONSISTENT;
        public static final enum AccountError PROD_ID_BOUND;
        public static final enum AccountError SMS_INTERVAL_LIMITED;
        public static final enum AccountError SMS_MAX_LIMITED;
        public static final enum AccountError SUCCESS;
        public static final enum AccountError SYSTEM_ERR;
        public static final enum AccountError UNKNOWN;
        public static final enum AccountError UPDATE_FAIL;
        public static final enum AccountError USER_ACTIVATED;
        public static final enum AccountError USER_ALREADY_EXIST;
        public static final enum AccountError USER_EMAIL_NOT_EXIST;
        public static final enum AccountError USER_NOT_ACTIVE;
        public static final enum AccountError USER_NOT_EXIST;
        public static final enum AccountError USER_NOT_FOUND;
        public static final enum AccountError VERIFY_CODE_ERROR;
        private static final AccountError[] cKy;
        private int code;
        private String message;

        static {
            AccountError.SUCCESS = new AccountError("SUCCESS", 0, 0, null);
            AccountError.ONLY_POST = new AccountError("ONLY_POST", 1, 100, "error_account_only_post_100");
            AccountError.ONLY_GET = new AccountError("ONLY_GET", 2, 101, "error_account_only_get_101");
            AccountError.BAD_PARAM = new AccountError("BAD_PARAM", 3, 200, "error_account_bad_param_200");
            AccountError.INVALID_PARAM = new AccountError("INVALID_PARAM", 4, 201, "error_account_invalid_param_201");
            AccountError.SYSTEM_ERR = new AccountError("SYSTEM_ERR", 5, 301, "error_account_system_error_301");
            AccountError.UPDATE_FAIL = new AccountError("UPDATE_FAIL", 6, 302, "error_account_update_error_302");
            AccountError.INSERT_FAIL = new AccountError("INSERT_FAIL", 7, 303, "error_account_insert_error_303");
            AccountError.DELETE_FAIL = new AccountError("DELETE_FAIL", 8, 304, "error_account_delete_error_304");
            AccountError.PASSWORD_ERR = new AccountError("PASSWORD_ERR", 9, 305, "error_account_password_error_305");
            AccountError.EMAIL_EXIST = new AccountError("EMAIL_EXIST", 10, 306, "error_account_email_exist_306");
            AccountError.NICK_EXIST = new AccountError("NICK_EXIST", 11, 307, "error_account_nick_exist_307");
            AccountError.EMAIL_NOT_EXIST = new AccountError("EMAIL_NOT_EXIST", 12, 308, "error_account_email_exist_306");
            AccountError.NEED_ACTIVE_CODE = new AccountError("NEED_ACTIVE_CODE", 13, 309, "error_account_need_active_code_309");
            AccountError.ACTIVE_CODE_NOT_FOUND = new AccountError("ACTIVE_CODE_NOT_FOUND", 14, 310, "error_account_active_code_not_found_310");
            AccountError.USER_NOT_FOUND = new AccountError("USER_NOT_FOUND", 15, 311, "error_account_user_not_found_311");
            AccountError.USER_ACTIVATED = new AccountError("USER_ACTIVATED", 16, 312, "error_account_user_has_activated_312");
            AccountError.USER_NOT_ACTIVE = new AccountError("USER_NOT_ACTIVE", 17, 313, "error_account_user_not_activated_313");
            AccountError.USER_EMAIL_NOT_EXIST = new AccountError("USER_EMAIL_NOT_EXIST", 18, 314, "error_account_email_not_exist_314");
            AccountError.NO_ID_NICK = new AccountError("NO_ID_NICK", 19, 315, "error_account_3th_missing_id_315");
            AccountError.LINK_FAIL = new AccountError("LINK_FAIL", 20, 316, "error_account_link_error_316");
            AccountError.INVALID_EMAIL = new AccountError("INVALID_EMAIL", 21, 400, "error_account_invalid_email_400");
            AccountError.PROD_ID_BOUND = new AccountError("PROD_ID_BOUND", 22, 401, "error_account_sn_has_bound_401");
            AccountError.USER_ALREADY_EXIST = new AccountError("USER_ALREADY_EXIST", 23, 501, "error_account_user_already_exist_501");
            AccountError.USER_NOT_EXIST = new AccountError("USER_NOT_EXIST", 24, 502, "error_account_user_not_exist_502");
            AccountError.NOT_LOGIN = new AccountError("NOT_LOGIN", 25, 503, "error_account_user_not_login_503");
            AccountError.INVALID_TOKEN = new AccountError("INVALID_TOKEN", 26, 504, "error_account_invalid_token_504");
            AccountError.INVALID_META_KEY = new AccountError("INVALID_META_KEY", 27, 505, "error_account_invalid_meta_key_505");
            AccountError.INVALID_PRESET_ID = new AccountError("INVALID_PRESET_ID", 28, 506, "error_account_invalid_preset_id_506");
            AccountError.SMS_INTERVAL_LIMITED = new AccountError("SMS_INTERVAL_LIMITED", 29, 507, "error_account_sms_interval_limited_507");
            AccountError.SMS_MAX_LIMITED = new AccountError("SMS_MAX_LIMITED", 30, 508, "error_account_sms_max_limited_508");
            AccountError.EMAIL_REGISTERED = new AccountError("EMAIL_REGISTERED", 0x1F, 509, "error_account_email_registered_509");
            AccountError.MOBILE_REGISTERED = new AccountError("MOBILE_REGISTERED", 0x20, 510, "error_account_mobile_registered_510");
            AccountError.EMAIL_SEND_FAIL = new AccountError("EMAIL_SEND_FAIL", 33, 0x1FF, "error_account_email_send_fail_511");
            AccountError.INVALID_MOBILE = new AccountError("INVALID_MOBILE", 34, 0x200, "error_account_mobile_invalid_512");
            AccountError.INVALID_SMS_CODE = new AccountError("INVALID_SMS_CODE", 35, 0x201, "error_account_invalid_sms_code_513");
            AccountError.INVALID_TICKET = new AccountError("INVALID_TICKET", 36, 0x202, "error_account_invalid_ticket_514");
            AccountError.INVALID_ACCOUNT_FORMAT = new AccountError("INVALID_ACCOUNT_FORMAT", 37, 0x203, "error_account_invalid_account_515");
            AccountError.INVALID_ID = new AccountError("INVALID_ID", 38, 0x204, "error_account_invalid_id_516");
            AccountError.INVALID_SIGN = new AccountError("INVALID_SIGN", 39, 0x205, "error_account_invalid_sign_517");
            AccountError.MOBILE_BOUND_EMAIL = new AccountError("MOBILE_BOUND_EMAIL", 40, 0x206, "error_account_mobile_bound_email_518");
            AccountError.EMAIL_BOUND_MOBILE = new AccountError("EMAIL_BOUND_MOBILE", 41, 0x207, "error_account_email_bound_mobile_519");
            AccountError.NOT_SUPPORTED = new AccountError("NOT_SUPPORTED", 42, 520, "error_account_not_support_520");
            AccountError.ACCOUNT_AUTO_FROZEN = new AccountError("ACCOUNT_AUTO_FROZEN", 43, 0x209, "error_account_account_auto_frozen_521");
            AccountError.INVALID_PASSWORD = new AccountError("INVALID_PASSWORD", 44, 0x20A, "error_account_invalid_password_522");
            AccountError.ACCOUNT_MANUAL_FROZEN = new AccountError("ACCOUNT_MANUAL_FROZEN", 45, 0x20B, "error_account_account_manual_frozen_523");
            AccountError.VERIFY_CODE_ERROR = new AccountError("VERIFY_CODE_ERROR", 46, 0x20C, "error_account_verify_code_error_524");
            AccountError.PASSWORD_INCONSISTENT = new AccountError("PASSWORD_INCONSISTENT", 0x2F, 0x20D, "error_account_password_inconsistent_525");
            AccountError.FORCE_USE_VERIFY_CODE = new AccountError("FORCE_USE_VERIFY_CODE", 0x30, 0x20E, "error_account_force_use_captcha_565");
            AccountError.UNKNOWN = new AccountError("UNKNOWN", 49, 0xFFFFFF01, "error_unknown_error_255");
            AccountError.FLIGHTHUB_INTERFACE_CALL_FAILED = new AccountError("FLIGHTHUB_INTERFACE_CALL_FAILED", 50, -1, "error_flighthub_authentication_fail_1001");
            AccountError.FLIGHTHUB_FLIGHTHUB_UNAUTH = new AccountError("FLIGHTHUB_FLIGHTHUB_UNAUTH", 51, 401, "error_flighthub_unauth_401");
            AccountError.FLIGHTHUB_FLIGHTHUB_NOT_FOUND = new AccountError("FLIGHTHUB_FLIGHTHUB_NOT_FOUND", 52, 404, "error_flighthub_not_found_404");
            AccountError.FLIGHTHUB_FLIGHTHUB_SERVER_ERROR_500 = new AccountError("FLIGHTHUB_FLIGHTHUB_SERVER_ERROR_500", 53, 500, "error_flighthub_server_fail_500");
            AccountError.FLIGHTHUB_FLIGHTHUB_SERVER_ERROR_503 = new AccountError("FLIGHTHUB_FLIGHTHUB_SERVER_ERROR_503", 54, 503, "error_flighthub_server_fail_503");
            AccountError.FILGHTHUB_AIRCRAFT_NOT_IN_TEAM = new AccountError("FILGHTHUB_AIRCRAFT_NOT_IN_TEAM", 55, 601, "error_flighthub_aircraft_not_in_team_601");
            AccountError.FLIGHTHUB_AUTH_FAIL = new AccountError("FLIGHTHUB_AUTH_FAIL", 56, 1001, "error_flighthub_authentication_fail_1001");
            AccountError.FLIGHTHUB_ACCOUNT_ERROR = new AccountError("FLIGHTHUB_ACCOUNT_ERROR", 57, 1002, "error_flighthub_account_error_1002");
            AccountError.FLIGHTHUB_SESSION_EXPIRED = new AccountError("FLIGHTHUB_SESSION_EXPIRED", 58, 1003, "error_flighthub_session_expired_1003");
            AccountError.FLIGHTHUB_NO_USER_RECORD = new AccountError("FLIGHTHUB_NO_USER_RECORD", 59, 1004, "error_flighthub_no_record_1004");
            AccountError.FLIGHTHUB_INVITED_SUCCESS = new AccountError("FLIGHTHUB_INVITED_SUCCESS", 60, 1005, "error_flighthub_invited_success_1005");
            AccountError.FLIGHTHUB_LOGGED_AGAIN = new AccountError("FLIGHTHUB_LOGGED_AGAIN", 61, 1006, "error_flighthub_logged_again_1006");
            AccountError.FLIGHTHUB_ACCOUNT_NOT_EXIST = new AccountError("FLIGHTHUB_ACCOUNT_NOT_EXIST", 62, 1007, "error_flighthub_account_not_exist_1007");
            AccountError.FLIGHTHUB_PASSWORD_REGEX = new AccountError("FLIGHTHUB_PASSWORD_REGEX", 0x3F, 0x3F0, "error_flighthub_password_regex_1008");
            AccountError.FLIGHTHUB_ACCOUNT_INCORRECT = new AccountError("FLIGHTHUB_ACCOUNT_INCORRECT", 0x40, 1009, "error_flighthub_account_incorrect_1009");
            AccountError.FLIGHTHUB_OLD_PASSWORD_ERROR = new AccountError("FLIGHTHUB_OLD_PASSWORD_ERROR", 65, 1010, "error_flighthub_old_password_error_1010");
            AccountError.FLIGHTHUB_MODIFY_TITLE_FAIL = new AccountError("FLIGHTHUB_MODIFY_TITLE_FAIL", 66, 0x3F3, "error_flighthub_modify_title_fail_1011");
            AccountError.FLIGHTHUB_EMAIL_HAVE_SENT = new AccountError("FLIGHTHUB_EMAIL_HAVE_SENT", 67, 0x3F4, "error_flighthub_email_have_sent_1012");
            AccountError.FLIGHTHUB_ACCOUNT_HAS_JOINED = new AccountError("FLIGHTHUB_ACCOUNT_HAS_JOINED", 68, 0x3F5, "error_flighthub_account_has_joined_1013");
            AccountError.FLIGHTHUB_ACCOUNT_HAS_DELETE = new AccountError("FLIGHTHUB_ACCOUNT_HAS_DELETE", 69, 0x3F6, "error_flighthub_account_has_delete_1014");
            AccountError.FLIGHTHUB_NO_PERMISSION = new AccountError("FLIGHTHUB_NO_PERMISSION", 70, 2001, "error_flighthub_no_permission_2001");
            AccountError.FLIGHTHUB_REST_WITHIN_PERMISSION = new AccountError("FLIGHTHUB_REST_WITHIN_PERMISSION", 71, 2002, "error_flighthub_rest_within_permission_2002");
            AccountError.FLIGHTHUB_LOGOUT_ERROR = new AccountError("FLIGHTHUB_LOGOUT_ERROR", 72, 2004, "error_flighthub_logout_2004");
            AccountError.FLIGHTHUB_SN_REBOUND = new AccountError("FLIGHTHUB_SN_REBOUND", 73, 3001, "error_flighthub_sn_rebound_3001");
            AccountError.FLIGHTHUB_NO_BINDING_STATION = new AccountError("FLIGHTHUB_NO_BINDING_STATION", 74, 3002, "error_flighthub_no_binding_station_3002");
            AccountError.FLIGHTHUB_BOUND_STATION = new AccountError("FLIGHTHUB_BOUND_STATION", 75, 3003, "error_flighthub_bound_station_3003");
            AccountError.FLIGHTHUB_INVALID_TYPE = new AccountError("FLIGHTHUB_INVALID_TYPE", 76, 3004, "error_flighthub_invalid_type_3004");
            AccountError.FLIGHTHUB_REPEAT_RECORD = new AccountError("FLIGHTHUB_REPEAT_RECORD", 77, 3005, "error_flighthub_repeat_record_3005");
            AccountError.FLIGHTHUB_NO_RECORD = new AccountError("FLIGHTHUB_NO_RECORD", 78, 3006, "error_flighthub_no_record_3006");
            AccountError.FLIGHTHUB_MEMBER_LIMIT = new AccountError("FLIGHTHUB_MEMBER_LIMIT", 0x4F, 3007, "error_flighthub_member_limit_3007");
            AccountError.FLIGHTHUB_AIRCRAFT_LIMIT = new AccountError("FLIGHTHUB_AIRCRAFT_LIMIT", 80, 3009, "error_flighthub_aircraft_limit_3009");
            AccountError.FLIGHTHUB_NOT_COMPANY_MEMBER = new AccountError("FLIGHTHUB_NOT_COMPANY_MEMBER", 81, 3010, "error_flighthub_not_company_member_3010");
            AccountError.FLIGHTHUB_IS_ACTIVE = new AccountError("FLIGHTHUB_IS_ACTIVE", 82, 3011, "error_flighthub_is_atived_3011");
            AccountError.FLIGHTHUB_IS_ABANDON = new AccountError("FLIGHTHUB_IS_ABANDON", 83, 3012, "error_flighthub_is_abandon_3012");
            AccountError.FLIGHTHUB_USERNAME_ERROR = new AccountError("FLIGHTHUB_USERNAME_ERROR", 84, 3013, "error_flighthub_user_name_error_3013");
            AccountError.FLIGHTHUB_AUTH_LIMIT = new AccountError("FLIGHTHUB_AUTH_LIMIT", 85, 3014, "error_flighthub_auth_limit_3014");
            AccountError.FLIGHTHUB_SUPPLIER_EMAIL_ERROR = new AccountError("FLIGHTHUB_SUPPLIER_EMAIL_ERROR", 86, 3017, "error_flighthub_supplier_email_error_3017");
            AccountError.FLIGHTHUB_NUMBER_EXCHANGED_ERROR = new AccountError("FLIGHTHUB_NUMBER_EXCHANGED_ERROR", 87, 3018, "error_flighthub_number_exchanged_3018");
            AccountError.FLIGHTHUB_USER_EMAIL_ERROR = new AccountError("FLIGHTHUB_USER_EMAIL_ERROR", 88, 3019, "error_flighthub_user_email_error_3019");
            AccountError.FLIGHTHUB_VIDEO_RECORD_ERROR = new AccountError("FLIGHTHUB_VIDEO_RECORD_ERROR", 89, 3021, "error_flighthub_video_record_error_3021");
            AccountError.FLIGHTHUB_VIDEO_RECORD_EXIST = new AccountError("FLIGHTHUB_VIDEO_RECORD_EXIST", 90, 3022, "error_flighthub_video_record_exist_3022");
            AccountError.FLIGHTHUB_INVALID_PARAMS = new AccountError("FLIGHTHUB_INVALID_PARAMS", 91, 4001, "error_flighthub_invalid_params_4001");
            AccountError.FLIGHTHUB_FILE_NOT_FOUND = new AccountError("FLIGHTHUB_FILE_NOT_FOUND", 92, 4002, "error_flighthub_file_not_found_4002");
            AccountError.FLIGHTHUB_RENAME_INCORRECT = new AccountError("FLIGHTHUB_RENAME_INCORRECT", 93, 4003, "error_flighthub_rename_incorrect_4003");
            AccountError.FLIGHTHUB_NAME_EXISTED = new AccountError("FLIGHTHUB_NAME_EXISTED", 94, 4004, "error_flighthub_name_existed_4004");
            AccountError.FLIGHTHUB_TEAM_NOT_EXISTED = new AccountError("FLIGHTHUB_TEAM_NOT_EXISTED", 0x5F, 0xFC9, "error_flighthub_team_not_exist_4041");
            AccountError.FLIGHTHUB_DEVICE_NOT_EXISTED = new AccountError("FLIGHTHUB_DEVICE_NOT_EXISTED", 0x60, 0xFCA, "error_flighthub_device_not_exist_4042");
            AccountError.FLIGHTHUB_MESSAGE_NOT_EXISTED = new AccountError("FLIGHTHUB_MESSAGE_NOT_EXISTED", 97, 0xFCB, "error_flighthub_message_not_exist_4043");
            AccountError.FLIGHTHUB_ACCESS_FOLDER_FAIL = new AccountError("FLIGHTHUB_ACCESS_FOLDER_FAIL", 98, 5000, "error_flighthub_access_folder_fail_5000");
            AccountError.cKy = new AccountError[]{AccountError.SUCCESS, AccountError.ONLY_POST, AccountError.ONLY_GET, AccountError.BAD_PARAM, AccountError.INVALID_PARAM, AccountError.SYSTEM_ERR, AccountError.UPDATE_FAIL, AccountError.INSERT_FAIL, AccountError.DELETE_FAIL, AccountError.PASSWORD_ERR, AccountError.EMAIL_EXIST, AccountError.NICK_EXIST, AccountError.EMAIL_NOT_EXIST, AccountError.NEED_ACTIVE_CODE, AccountError.ACTIVE_CODE_NOT_FOUND, AccountError.USER_NOT_FOUND, AccountError.USER_ACTIVATED, AccountError.USER_NOT_ACTIVE, AccountError.USER_EMAIL_NOT_EXIST, AccountError.NO_ID_NICK, AccountError.LINK_FAIL, AccountError.INVALID_EMAIL, AccountError.PROD_ID_BOUND, AccountError.USER_ALREADY_EXIST, AccountError.USER_NOT_EXIST, AccountError.NOT_LOGIN, AccountError.INVALID_TOKEN, AccountError.INVALID_META_KEY, AccountError.INVALID_PRESET_ID, AccountError.SMS_INTERVAL_LIMITED, AccountError.SMS_MAX_LIMITED, AccountError.EMAIL_REGISTERED, AccountError.MOBILE_REGISTERED, AccountError.EMAIL_SEND_FAIL, AccountError.INVALID_MOBILE, AccountError.INVALID_SMS_CODE, AccountError.INVALID_TICKET, AccountError.INVALID_ACCOUNT_FORMAT, AccountError.INVALID_ID, AccountError.INVALID_SIGN, AccountError.MOBILE_BOUND_EMAIL, AccountError.EMAIL_BOUND_MOBILE, AccountError.NOT_SUPPORTED, AccountError.ACCOUNT_AUTO_FROZEN, AccountError.INVALID_PASSWORD, AccountError.ACCOUNT_MANUAL_FROZEN, AccountError.VERIFY_CODE_ERROR, AccountError.PASSWORD_INCONSISTENT, AccountError.FORCE_USE_VERIFY_CODE, AccountError.UNKNOWN, AccountError.FLIGHTHUB_INTERFACE_CALL_FAILED, AccountError.FLIGHTHUB_FLIGHTHUB_UNAUTH, AccountError.FLIGHTHUB_FLIGHTHUB_NOT_FOUND, AccountError.FLIGHTHUB_FLIGHTHUB_SERVER_ERROR_500, AccountError.FLIGHTHUB_FLIGHTHUB_SERVER_ERROR_503, AccountError.FILGHTHUB_AIRCRAFT_NOT_IN_TEAM, AccountError.FLIGHTHUB_AUTH_FAIL, AccountError.FLIGHTHUB_ACCOUNT_ERROR, AccountError.FLIGHTHUB_SESSION_EXPIRED, AccountError.FLIGHTHUB_NO_USER_RECORD, AccountError.FLIGHTHUB_INVITED_SUCCESS, AccountError.FLIGHTHUB_LOGGED_AGAIN, AccountError.FLIGHTHUB_ACCOUNT_NOT_EXIST, AccountError.FLIGHTHUB_PASSWORD_REGEX, AccountError.FLIGHTHUB_ACCOUNT_INCORRECT, AccountError.FLIGHTHUB_OLD_PASSWORD_ERROR, AccountError.FLIGHTHUB_MODIFY_TITLE_FAIL, AccountError.FLIGHTHUB_EMAIL_HAVE_SENT, AccountError.FLIGHTHUB_ACCOUNT_HAS_JOINED, AccountError.FLIGHTHUB_ACCOUNT_HAS_DELETE, AccountError.FLIGHTHUB_NO_PERMISSION, AccountError.FLIGHTHUB_REST_WITHIN_PERMISSION, AccountError.FLIGHTHUB_LOGOUT_ERROR, AccountError.FLIGHTHUB_SN_REBOUND, AccountError.FLIGHTHUB_NO_BINDING_STATION, AccountError.FLIGHTHUB_BOUND_STATION, AccountError.FLIGHTHUB_INVALID_TYPE, AccountError.FLIGHTHUB_REPEAT_RECORD, AccountError.FLIGHTHUB_NO_RECORD, AccountError.FLIGHTHUB_MEMBER_LIMIT, AccountError.FLIGHTHUB_AIRCRAFT_LIMIT, AccountError.FLIGHTHUB_NOT_COMPANY_MEMBER, AccountError.FLIGHTHUB_IS_ACTIVE, AccountError.FLIGHTHUB_IS_ABANDON, AccountError.FLIGHTHUB_USERNAME_ERROR, AccountError.FLIGHTHUB_AUTH_LIMIT, AccountError.FLIGHTHUB_SUPPLIER_EMAIL_ERROR, AccountError.FLIGHTHUB_NUMBER_EXCHANGED_ERROR, AccountError.FLIGHTHUB_USER_EMAIL_ERROR, AccountError.FLIGHTHUB_VIDEO_RECORD_ERROR, AccountError.FLIGHTHUB_VIDEO_RECORD_EXIST, AccountError.FLIGHTHUB_INVALID_PARAMS, AccountError.FLIGHTHUB_FILE_NOT_FOUND, AccountError.FLIGHTHUB_RENAME_INCORRECT, AccountError.FLIGHTHUB_NAME_EXISTED, AccountError.FLIGHTHUB_TEAM_NOT_EXISTED, AccountError.FLIGHTHUB_DEVICE_NOT_EXISTED, AccountError.FLIGHTHUB_MESSAGE_NOT_EXISTED, AccountError.FLIGHTHUB_ACCESS_FOLDER_FAIL};
        }

        private AccountError(String s, int v, int v1, String s1) {
            super(s, v);
            this.code = v1;
            this.message = s1;
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public boolean equals(int v) {
        }

        public static AccountError find(int v) {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public int getCode() {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public String getMessage() {
        }

        public static AccountError valueOf(String s) {
        }

        public static AccountError[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class BindError extends Enum implements Error {
        public static final enum BindError ACCOUNT_HAS_NO_EMAIL;
        public static final enum BindError ACCOUNT_HAS_NO_MOBILE;
        public static final enum BindError FAIL;
        public static final enum BindError INVALID_TOKEN;
        public static final enum BindError UNKNOWN;
        private static final BindError[] cKz;
        private int code;
        private String message;

        static {
        }

        private BindError(String s, int v, int v1, String s1) {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public boolean equals(int v) {
            return this.code == v;
        }

        public static BindError find(int v) {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public int getCode() {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public String getMessage() {
        }

        public static BindError valueOf(String s) {
        }

        public static BindError[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CommonError extends Enum implements Error {
        public static final enum CommonError FAIL;
        public static final enum CommonError SILENT_MODE;
        public static final enum CommonError UNKNOWN;
        private static final CommonError[] cKA;
        private int code;
        private String message;

        static {
        }

        private CommonError(String s, int v, int v1, String s1) {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public boolean equals(int v) {
            return this.code == v;
        }

        public static CommonError find(int v) {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public int getCode() {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public String getMessage() {
        }

        public static CommonError valueOf(String s) {
            return (CommonError)Enum.valueOf(CommonError.class, s);
        }

        public static CommonError[] values() {
        }
    }

    public interface Error {
        boolean equals(int arg1);

        int getCode();

        String getMessage();
    }

    public static class Gateway {
        public static int TIME_OUT;
        public static int cKB;
        public static int cKC;
        public static int cKD;

        static {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MasterSlaverError extends Enum implements Error {
        public static final enum MasterSlaverError GETTED;
        public static final enum MasterSlaverError REJECTED;
        public static final enum MasterSlaverError TIMEOUT;
        public static final enum MasterSlaverError UNKNOWN;
        private static final MasterSlaverError[] cKE;
        private int code;
        private String message;

        static {
            MasterSlaverError.REJECTED = new MasterSlaverError("REJECTED", 0, -1, "rejected");
            MasterSlaverError.TIMEOUT = new MasterSlaverError("TIMEOUT", 1, -2, "timeout");
            MasterSlaverError.GETTED = new MasterSlaverError("GETTED", 2, -3, "getted");
            MasterSlaverError.UNKNOWN = new MasterSlaverError("UNKNOWN", 3, -4, "unknown");
            MasterSlaverError.cKE = new MasterSlaverError[]{MasterSlaverError.REJECTED, MasterSlaverError.TIMEOUT, MasterSlaverError.GETTED, MasterSlaverError.UNKNOWN};
        }

        private MasterSlaverError(String s, int v, int v1, String s1) {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public boolean equals(int v) {
        }

        public static MasterSlaverError find(int v) {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public int getCode() {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public String getMessage() {
        }

        public static MasterSlaverError valueOf(String s) {
        }

        public static MasterSlaverError[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MissionV2Error extends Enum implements Error {
        public static final enum MissionV2Error ActionActuatorFlightCurAndTargetStateEqual;
        public static final enum MissionV2Error ActionActuatorFlightYawAngleInvalid;
        public static final enum MissionV2Error ActionActuatorFlightYawOccupied;
        public static final enum MissionV2Error ActionActuatorFlightYawToTargetTimeout;
        public static final enum MissionV2Error ActionActuatorGimbalAngleInvalid;
        public static final enum MissionV2Error ActionActuatorGimbalArriveTagAngleFailed;
        public static final enum MissionV2Error ActionActuatorGimbalDurationInvalid;
        public static final enum MissionV2Error ActionActuatorGimbalSendCommandToGimbalFailed;
        public static final enum MissionV2Error ActionActuatorPayloadExecFailed;
        public static final enum MissionV2Error ActionActuatorPayloadFailToSnedCmdToPayload;
        public static final enum MissionV2Error CheckPhotosStoragePackError;
        public static final enum MissionV2Error CommandCanNotExecute;
        public static final enum MissionV2Error CommandExecutionFailed;
        public static final enum MissionV2Error DownloadActionIDNotFound;
        public static final enum MissionV2Error DownloadActionIDOverRange;
        public static final enum MissionV2Error DownloadActionNoActionStored;
        public static final enum MissionV2Error DownloadMissionNotInitialized;
        public static final enum MissionV2Error DownloadMissionNotUploaded;
        public static final enum MissionV2Error DownloadMissionRangeOverStorageCount;
        public static final enum MissionV2Error FirstWaypointTypeInvalid;
        public static final enum MissionV2Error InitMissionCountOverRange;
        public static final enum MissionV2Error InitMissionCountTooLess;
        public static final enum MissionV2Error InitMissionCruiseSpeedInvalid;
        public static final enum MissionV2Error InitMissionEndIndexInvalid;
        public static final enum MissionV2Error InitMissionExistRunning;
        public static final enum MissionV2Error InitMissionFinishedActionInvalid;
        public static final enum MissionV2Error InitMissionGlobalMaxSpeedInvalid;
        public static final enum MissionV2Error InitMissionGotoFirstWaypointInvalid;
        public static final enum MissionV2Error InitMissionRCLostControlActionInvalid;
        public static final enum MissionV2Error InitMissionReferenceLocationInvalid;
        public static final enum MissionV2Error InvalidInputDataFCLength;
        public static final enum MissionV2Error InvalidInputDataFloatNumber;
        public static final enum MissionV2Error InvalidParameters;
        public static final enum MissionV2Error MissionControlAlreadyInterrupt;
        public static final enum MissionV2Error MissionControlAlreadyStarted;
        public static final enum MissionV2Error MissionControlAlreadyStopped;
        public static final enum MissionV2Error MissionControlBreakPointNotRecord;
        public static final enum MissionV2Error MissionControlInterruptRecoverInvalid;
        public static final enum MissionV2Error MissionControlMissionAlreadyPaused;
        public static final enum MissionV2Error MissionControlNoRunningMissionForRecover;
        public static final enum MissionV2Error MissionControlNoRunningMissionForResume;
        public static final enum MissionV2Error MissionControlNotSupportInterruptResume;
        public static final enum MissionV2Error MissionControlNotSupportPauseResume;
        public static final enum MissionV2Error MissionControlPauseResumeInvalid;
        public static final enum MissionV2Error MissionControlProjectionPointNotInCurrentWaypointLine;
        public static final enum MissionV2Error MissionControlProjectionPointNotNextNextWaypointLine;
        public static final enum MissionV2Error MissionControlProjectionPointNotNextWaypointLine;
        public static final enum MissionV2Error MissionControlStartCurrentPointToFirstPointTooFar;
        public static final enum MissionV2Error MissionControlStartStopInvalid;
        public static final enum MissionV2Error MissionControlStartedNoInRunning;
        public static final enum MissionV2Error MissionControlUploadedPointTooLess;
        public static final enum MissionV2Error MissionFlyingHeightLimit;
        public static final enum MissionV2Error MissionFlyingRadiusLimit;
        public static final enum MissionV2Error MissionSecureStateAircraftLowBattery;
        public static final enum MissionV2Error MissionSecureStateNFZZoneCross;
        public static final enum MissionV2Error MissionStateAircraftFlyingStatusBad;
        public static final enum MissionV2Error MissionStateGPSSignalWeak;
        public static final enum MissionV2Error MissionStateHomePointNotRecord;
        public static final enum MissionV2Error MissionStateRTKNotReady;
        public static final enum MissionV2Error MissionVersionNotMatched;
        public static final enum MissionV2Error OperationCancelByUser;
        public static final enum MissionV2Error ProductConnectFailed;
        public static final enum MissionV2Error SDRLinkReserveFailed;
        public static final enum MissionV2Error SDRLinkReserveFailedCauseMotorOn;
        public static final enum MissionV2Error SystemBusy;
        public static final enum MissionV2Error Timeout;
        public static final enum MissionV2Error TrajectoryReplayInvalidLocation;
        public static final enum MissionV2Error TrajectoryReplayNoWaypointToRemove;
        public static final enum MissionV2Error UNKNOWN;
        public static final enum MissionV2Error UploadActionActuatorExecuteNotSupport;
        public static final enum MissionV2Error UploadActionActuatorFunctionInvalid;
        public static final enum MissionV2Error UploadActionActuatorSprayExternalSprayModeInvalid;
        public static final enum MissionV2Error UploadActionActuatorSprayFlowSpeedInvalid;
        public static final enum MissionV2Error UploadActionActuatorSprayFlowSpeedPreMuInvalid;
        public static final enum MissionV2Error UploadActionActuatorTypeInvalid;
        public static final enum MissionV2Error UploadActionBufferNotEnough;
        public static final enum MissionV2Error UploadActionIDDuplicated;
        public static final enum MissionV2Error UploadActionItemsSpaceNotEnough;
        public static final enum MissionV2Error UploadActionTriggerAssociateTypeInvalid;
        public static final enum MissionV2Error UploadActionTriggerReachAutoTerminateInvalid;
        public static final enum MissionV2Error UploadActionTriggerReachEndIndexLessStartIndex;
        public static final enum MissionV2Error UploadActionTriggerReachIntervalCountInvalid;
        public static final enum MissionV2Error UploadActionTriggerSimpleIntervalTypeInvalid;
        public static final enum MissionV2Error UploadActionTriggerTypeInvalid;
        public static final enum MissionV2Error UploadMediaFileFailed;
        public static final enum MissionV2Error UploadMissionCannotSetExitLineType;
        public static final enum MissionV2Error UploadMissionCoordinateInvalid;
        public static final enum MissionV2Error UploadMissionCountOverInitTotalCount;
        public static final enum MissionV2Error UploadMissionCruiseSpeedOverGlobalMaxSpeed;
        public static final enum MissionV2Error UploadMissionCruiseSpeedOverLocalMaxSpeed;
        public static final enum MissionV2Error UploadMissionDampingDistanceInvalid;
        public static final enum MissionV2Error UploadMissionDampingInvalid;
        public static final enum MissionV2Error UploadMissionDistanceToFar;
        public static final enum MissionV2Error UploadMissionDistanceTooClose;
        public static final enum MissionV2Error UploadMissionEnterLineTypeSetToStartPointInvalid;
        public static final enum MissionV2Error UploadMissionIndexInvalid;
        public static final enum MissionV2Error UploadMissionIndexNotContinue;
        public static final enum MissionV2Error UploadMissionMaxCruiseSpeedOverGlobalMaxSpeed;
        public static final enum MissionV2Error UploadMissionStartIndexNotInEndOfLastUpload;
        public static final enum MissionV2Error UploadMissionWaypointTypeInvalid;
        public static final enum MissionV2Error UploadMissionYawControlDegreeInvalid;
        public static final enum MissionV2Error UploadMissionYawControlDirectionInvalid;
        public static final enum MissionV2Error UploadMissionYawModeInvalid;
        private static final MissionV2Error[] cKF;
        private final int code;
        private final String messageRes;

        static {
        }

        private MissionV2Error(String s, int v, int v1, String s1) {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public boolean equals(int v) {
        }

        public static MissionV2Error find(int v) {
            MissionV2Error[] arr_errorCode$MissionV2Error = MissionV2Error.values();
            for(int v1 = 0; v1 < arr_errorCode$MissionV2Error.length; ++v1) {
                MissionV2Error errorCode$MissionV2Error0 = arr_errorCode$MissionV2Error[v1];
                if(errorCode$MissionV2Error0.equals(v)) {
                    return errorCode$MissionV2Error0;
                }
            }
            return MissionV2Error.UNKNOWN;
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public int getCode() {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public String getMessage() {
            String s = AndUtil.dA(this.messageRes);
            return TextUtils.isEmpty(s) ? String.valueOf(this.code) : s;
        }

        public static MissionV2Error valueOf(String s) {
            return (MissionV2Error)Enum.valueOf(MissionV2Error.class, s);
        }

        public static MissionV2Error[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class StartMassCaliError extends Enum implements Error {
        public static final enum StartMassCaliError CMD_IS_RUNNING;
        public static final enum StartMassCaliError IN_SIMULATION;
        public static final enum StartMassCaliError NOT_IN_AIR;
        public static final enum StartMassCaliError NOT_IN_HOVER;
        public static final enum StartMassCaliError OTHER;
        public static final enum StartMassCaliError UNKNOWN;
        private static final StartMassCaliError[] cKG;
        private String mDescRes;
        private int mErrCode;
        private int relValue;

        static {
        }

        private StartMassCaliError(String s, int v, int v1, String s1) {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public boolean equals(int v) {
        }

        public static StartMassCaliError find(int v) {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public int getCode() {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public String getMessage() {
        }

        public static StartMassCaliError valueOf(String s) {
        }

        public static StartMassCaliError[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VerifyError extends Enum implements Error {
        public static final enum VerifyError DISCONNECT;
        public static final enum VerifyError ERR_NETWORK;
        public static final enum VerifyError INVALID_CODE;
        public static final enum VerifyError INVALID_TOKEN;
        public static final enum VerifyError NOT_SEND_CODE;
        public static final enum VerifyError UNKNOWN;
        private static final VerifyError[] cKH;
        private int code;
        private String message;

        static {
        }

        private VerifyError(String s, int v, int v1, String s1) {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public boolean equals(int v) {
        }

        public static VerifyError find(int v) {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public int getCode() {
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public String getMessage() {
        }

        public static VerifyError valueOf(String s) {
            return (VerifyError)Enum.valueOf(VerifyError.class, s);
        }

        public static VerifyError[] values() {
            return (VerifyError[])VerifyError.cKH.clone();
        }
    }

    public static enum WaypointError implements Error {
        UNKNOWN(10001, "pilot_error_unknown"),
        NAME_IS_EMPTY(10100, "mission_name_empty"),
        NAME_IS_TOO_LONG(10101, "mission_name_too_long"),
        NAME_EXISTS(10102, "mission_name_exist"),
        AIRCRAFT_NOT_CONNECTED(10103, "mission_execution_aircraft_not_connected"),
        WPM_ALREADY_EXECUTING(10104, "mission_execution_wrong_state_executing"),
        WRONG_WAYPOINT_MISSION_STATE(10105, "mission_execution_wrong_state_executing"),
        MISSION_PARAM_NOT_VALID(10106, "mission_param_not_valid"),
        NO_WAYPOINT(10107, "mission_execution_no_waypoint"),
        WAYPOINT_TOO_FEW(10108, "mission_execution_need_at_least_waypoint"),
        WAYPOINT_TOO_MANY(10109, "mission_execution_over_max_point_count"),
        ADJACENT_WAYPOINT_TOO_FAR(10110, "adjacent_two_points_so_far"),
        ADJACENT_WAYPOINT_TOO_CLOSE(0x277F, "adjacent_two_points_so_close"),
        MAX_FLIGHT_SPEED_NOT_VALID(0x2780, "max_fly_speed_not_valid"),
        AUTO_FLIGHT_SPEED_NOT_VALID(10113, "auto_fly_speed_not_valid"),
        REPEAT_TIME_NOT_VALID(10114, "repeat_time_not_valid"),
        WAYPOINT_COUNT_NOT_VALID(10115, "waypoint_count_not_valid"),
        WAYPOINT_LIST_SIZE_NOT_VALID(10116, "waypoint_list_size_not_valid"),
        WAYPOINT_COORDINATE_NOT_VALID(10117, "waypoint_coordinate_not_valid"),
        ALTITUDE_NOT_VALID(10118, "altitude_not_valid"),
        HEADING_NOT_VALID(10119, "heading_not_valid"),
        ACTION_REPEAT_TIME_NOT_VALID(10120, "action_repeat_time_not_valid"),
        ACTION_TIMEOUT_NOT_VALID(10121, "action_timeout_not_valid"),
        CORNER_RADIUS_NOT_VALID(10122, "corner_radius_not_valid"),
        GIMBAL_PITCH_NOT_VALID(10123, "gimbal_pitch_not_valid"),
        WAYPOINT_SPEED_NOT_VALID(10124, "waypoint_speed_not_valid"),
        SHOOT_PHOTO_NOT_VALID(10125, "shoot_photo_not_valid"),
        STAY_ACTION_NOT_VALID(10126, "stay_action_not_valid"),
        ROTATE_AIRCRAFT_ACTION_NOT_VALID(0x278F, "rotate_aircraft_action_not_valid"),
        WAYPOINT_TRACE_TOO_LONG(0x2790, "mission_error_waypoint_trace_too_long"),
        WAYPOINT_TOTAL_TRACE_TOO_LONG(10129, "mission_error_total_trace_too_long"),
        WAYPOINT_TOO_HIGH(10130, "waypoint_is_too_high"),
        WAYPOINT_MISSION_LOAD_FAILED(10200, "mission_execution_load_failed"),
        WAYPOINT_MISSION_UPLOAD_FAILED(10201, "mission_execution_upload_failed"),
        WAYPOINT_MISSION_RETRY_UPLOAD_FAILED(10202, "mission_execution_upload_failed"),
        WAYPOINT_MISSION_CANCEL_UPLOAD_FAILED(10203, "mission_execution_cancel_failed"),
        WAYPOINT_MISSION_START_FAILED(10204, "mission_execution_start_failed"),
        WAYPOINT_MISSION_PAUSE_FAILED(10205, "mission_execution_pause_failed"),
        WAYPOINT_MISSION_RESUME_FAILED(10206, "mission_execution_resume_failed"),
        WAYPOINT_MISSION_STOP_FAILED(10207, "mission_execution_stop_failed"),
        START_ERROR_AIRCRAFT_NOT_CONNECTED(10208, "mission_execution_aircraft_not_connected"),
        START_ERROR_WRONG_STATE(10209, "mission_execution_wrong_state"),
        START_ERROR_TAKING_OFF(10210, "mission_error_taking_off"),
        START_ERROR_GOING_HOME(10211, "mission_error_going_home"),
        MAPPING_CAMERA_INVALID_NULL(10212, "mapping_camera_invalid_null"),
        NAME_INVALID(10213, "mission_name_invalid"),
        MISSION_CONTROL_NOT_INIT(10214, "mission_control_not_init"),
        MISSION_CONTROL_NOT_SUPPORT(10215, "mission_control_not_support"),
        MISSION_MOTORS_ON_CHECK(10216, "mission_error_aircraft_motors_on"),
        MAPPING_ELEVATION_OPTIMIZE_NOT_SUPPORT(10217, "mission_error_elevation_optimize_not_support");

        private final int code;
        private final String messageRes;

        private WaypointError(int v1, String s1) {
            this.code = v1;
            this.messageRes = s1;
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public boolean equals(int v) {
            return this.code == v;
        }

        public static WaypointError find(int v) {
            WaypointError[] arr_errorCode$WaypointError = WaypointError.values();
            for(int v1 = 0; v1 < arr_errorCode$WaypointError.length; ++v1) {
                WaypointError errorCode$WaypointError0 = arr_errorCode$WaypointError[v1];
                if(errorCode$WaypointError0.equals(v)) {
                    return errorCode$WaypointError0;
                }
            }
            return WaypointError.UNKNOWN;
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public int getCode() {
            return this.code;
        }

        public static String getErrorDesc(DJIError dJIError0) {
            if(dJIError0 == null) {
                return "";
            }
            if((dJIError0 instanceof DJIMissionError)) {
                switch(NavigationErrCode.find(((DJIMissionError)dJIError0).getErrorCode())) {
                    case ERR_AircraftInNoFlyZone: {
                        return "";
                    }
                    case ERR_AircraftNotInTheAir: {
                        return "";
                    }
                    case ERR_AltitudeTooHigh: {
                        return "";
                    }
                    case ERR_AltitudeTooLow: {
                        return "";
                    }
                    case ERR_GpsSignalWeak: {
                        return "";
                    }
                    case ERR_HighPriorityMissionExecuting: {
                        return "";
                    }
                    case ERR_HomePointNotRecorded: {
                        return "";
                    }
                    case ERR_IOCWorking: {
                        return "";
                    }
                    case ERR_LowBattery: {
                        return "";
                    }
                    case ERR_MCModeError: {
                        return "";
                    }
                    case ERR_MissionAcrossNoFlyZone: {
                        return "";
                    }
                    case ERR_MissionConditionNotSatisfied: {
                        return "";
                    }
                    case ERR_MissionConflict: {
                        return "";
                    }
                    case ERR_MissionEntryPointInvalid: {
                        return "";
                    }
                    case ERR_MissionEstimateTimeTooLong: {
                        return "";
                    }
                    case ERR_MissionHeadingModeInvalid: {
                        return "";
                    }
                    case ERR_MissionNotExist: {
                        return "";
                    }
                    case ERR_MissionNotInit: {
                        return "";
                    }
                    case ERR_MissionParamInvalid: {
                        return "";
                    }
                    case ERR_MissionRadiusInvalid: {
                        return "";
                    }
                    case ERR_MissionRadiusOverLimited: {
                        return "";
                    }
                    case ERR_MissionResumeFailed: {
                        return "";
                    }
                    case ERR_MissionSpeedTooLarge: {
                        return "";
                    }
                    case ERR_RCModeError: {
                        return "";
                    }
                    case ERR_TooCloseToHomePoint: {
                        return "";
                    }
                    case ERR_DISTANCE_TOO_LONG: {
                        return "";
                    }
                    case ERR_FM_ERROR_GIMBAL_PITCH: {
                        return "";
                    }
                    case ERR_FM_DIST_TOO_LARGE: {
                        return "";
                    }
                    case ERR_FM_UL_DISCONNECT: {
                        return "";
                    }
                    case ERR_INVALID_PRODUCT: {
                        return "";
                    }
                    case ERR_WP_DATA_INVALID: {
                        return "";
                    }
                    case ERR_WP_INFO_INVALID: {
                        return "";
                    }
                    case ERR_WP_TOTAL_TOO_LONG: {
                        return "";
                    }
                    case ERR_WP_TRACE_TOO_LONG: {
                        return "";
                    }
                    case ERR_FOR_IN_NOVICE_MODE: {
                        return "";
                    }
                    case ERR_BAD_RTK_SIGNAL: {
                        return "";
                    }
                    case ERR_FOR_ENGINE_STARTING: {
                        return "";
                    }
                    case ERR_FOR_GOING_HOME: {
                        return "";
                    }
                    case ERR_FOR_LANDING: {
                        return "";
                    }
                    case ERR_FOR_TAKING_OFF: {
                        return "";
                    }
                    case ERR_FOR_WRONG_CMD: {
                        return "";
                    }
                    case ERR_HP_INVALID_FLOAT_VALUE: {
                        return "";
                    }
                    case ERR_HP_INVALID_LAT_LONTI: {
                        return "";
                    }
                    case ERR_HP_IS_PAUSED: {
                        return "";
                    }
                    case ERR_HP_NOT_PAUSED: {
                        return "";
                    }
                    case ERR_HP_UNKNOW_DIRECTION: {
                        return "";
                    }
                    case ERR_IOC_UNKNOW_TYPE: {
                        return "";
                    }
                    case ERR_WP_ACTION_DATA_INVALID: {
                        return "";
                    }
                    case ERR_WP_DATA_DAMPING_CHECK_FAILED: {
                        return "";
                    }
                    case ERR_WP_DATA_INDEX_OVER_RANGE: {
                        return "";
                    }
                    case ERR_WP_DATA_NOT_UPLOADED: {
                        return "";
                    }
                    case ERR_WP_DIST_TOO_CLOSE: {
                        return "";
                    }
                    case ERR_WP_DIST_TOO_FAR: {
                        return "";
                    }
                    case ERR_WP_HAVING_REMAINING_WP: {
                        return "";
                    }
                    case ERR_WP_IDLE_VAL_INVALID: {
                        return "";
                    }
                    case ERR_WP_INFO_NOT_UPLOADED: {
                        return "";
                    }
                    case ERR_WP_NOT_RUNNING_WP_FUNC: {
                        return "";
                    }
                    case ERR_WP_REQUEST_IS_RUNNING: {
                        return "";
                    }
                    default: {
                        return dJIError0.getDescription();
                    }
                }
                return "";
            }
            if((dJIError0 instanceof DJIWaypointV2Error)) {
                return MissionV2Error.find(dJIError0.getErrorCode()).getMessage();
            }
            return dJIError0 == DJIError.COMMON_TIMEOUT ? "" : dJIError0.getDescription();
        }

        @Override  // com.dji.industry.pilot.data.exception.ErrorCode$Error
        public String getMessage() {
            return AndUtil.dA(this.messageRes);
        }

        public String getMessage(Object[] arr_object) {
            return AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.messageRes, arr_object);
        }

        public static WaypointError getWaypointMissionParamsError(DJIError dJIError0) {
            if(dJIError0 == null) {
                return WaypointError.UNKNOWN;
            }
            if(dJIError0.equals(DJIMissionError.MAX_FLIGHT_SPEED_NOT_VALID)) {
                return WaypointError.MAX_FLIGHT_SPEED_NOT_VALID;
            }
            if(dJIError0.equals(DJIMissionError.AUTO_FLIGHT_SPEED_NOT_VALID)) {
                return WaypointError.AUTO_FLIGHT_SPEED_NOT_VALID;
            }
            if(dJIError0.equals(DJIMissionError.REPEAT_TIME_NOT_VALID)) {
                return WaypointError.REPEAT_TIME_NOT_VALID;
            }
            if(dJIError0.equals(DJIMissionError.WAYPOINT_COUNT_NOT_VALID)) {
                return WaypointError.WAYPOINT_COUNT_NOT_VALID;
            }
            if(dJIError0.equals(DJIMissionError.WAYPOINT_LIST_SIZE_NOT_VALID)) {
                return WaypointError.WAYPOINT_LIST_SIZE_NOT_VALID;
            }
            if(dJIError0.equals(DJIMissionError.WAYPOINT_COORDINATE_NOT_VALID)) {
                return WaypointError.WAYPOINT_COORDINATE_NOT_VALID;
            }
            if(dJIError0.equals(DJIMissionError.ALTITUDE_NOT_VALID)) {
                return WaypointError.ALTITUDE_NOT_VALID;
            }
            if(dJIError0.equals(DJIMissionError.HEADING_NOT_VALID)) {
                return WaypointError.HEADING_NOT_VALID;
            }
            if(dJIError0.equals(DJIMissionError.ACTION_REPEAT_TIME_NOT_VALID)) {
                return WaypointError.ACTION_REPEAT_TIME_NOT_VALID;
            }
            if(dJIError0.equals(DJIMissionError.ACTION_TIMEOUT_NOT_VALID)) {
                return WaypointError.ACTION_TIMEOUT_NOT_VALID;
            }
            if(dJIError0.equals(DJIMissionError.CORNER_RADIUS_NOT_VALID)) {
                return WaypointError.CORNER_RADIUS_NOT_VALID;
            }
            if(dJIError0.equals(DJIMissionError.GIMBAL_PITCH_NOT_VALID)) {
                return WaypointError.GIMBAL_PITCH_NOT_VALID;
            }
            if(dJIError0.equals(DJIMissionError.WAYPOINT_SPEED_NOT_VALID)) {
                return WaypointError.WAYPOINT_SPEED_NOT_VALID;
            }
            if(dJIError0.equals(DJIMissionError.SHOOT_PHOTO_NOT_VALID)) {
                return WaypointError.SHOOT_PHOTO_NOT_VALID;
            }
            if(dJIError0.equals(DJIMissionError.STAY_ACTION_NOT_VALID)) {
                return WaypointError.STAY_ACTION_NOT_VALID;
            }
            return dJIError0.equals(DJIMissionError.ROTATE_AIRCRAFT_ACTION_NOT_VALID) ? WaypointError.ROTATE_AIRCRAFT_ACTION_NOT_VALID : WaypointError.MISSION_PARAM_NOT_VALID;
        }

        @Override
        public String toString() {
            return "WaypointError{code=" + this.code + ", message=\'" + this.getMessage() + '\'' + '}';
        }
    }

}

