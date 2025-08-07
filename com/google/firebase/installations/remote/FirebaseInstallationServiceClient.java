package com.google.firebase.installations.remote;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseException;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

public class FirebaseInstallationServiceClient {
    private static final String ACCEPT_HEADER_KEY;
    private static final String API_KEY_HEADER;
    private static final String CONTENT_ENCODING_HEADER_KEY;
    private static final String CONTENT_TYPE_HEADER_KEY;
    private static final String CREATE_REQUEST_RESOURCE_NAME_FORMAT;
    private static final String DELETE_REQUEST_RESOURCE_NAME_FORMAT;
    private static final Pattern EXPIRATION_TIMESTAMP_PATTERN;
    private static final String FIREBASE_INSTALLATIONS_API_DOMAIN;
    private static final String FIREBASE_INSTALLATIONS_API_VERSION;
    private static final String FIREBASE_INSTALLATIONS_ID_HEARTBEAT_TAG;
    private static final String FIREBASE_INSTALLATION_AUTH_VERSION;
    private static final String GENERATE_AUTH_TOKEN_REQUEST_RESOURCE_NAME_FORMAT;
    private static final String GZIP_CONTENT_ENCODING;
    private static final String HEART_BEAT_HEADER;
    private static final String JSON_CONTENT_TYPE;
    private static final int MAX_RETRIES;
    private static final int NETWORK_TIMEOUT_MILLIS;
    static final String PARSING_EXPIRATION_TIME_ERROR_MESSAGE;
    private static final String SDK_VERSION_PREFIX;
    private static final String USER_AGENT_HEADER;
    private static final Charset UTF_8;
    private static final String X_ANDROID_CERT_HEADER_KEY;
    private static final String X_ANDROID_IID_MIGRATION_KEY;
    private static final String X_ANDROID_PACKAGE_HEADER_KEY;
    private final Context context;
    private final HeartBeatInfo heartbeatInfo;
    private final UserAgentPublisher userAgentPublisher;

    static {
    }

    public FirebaseInstallationServiceClient(Context context0, UserAgentPublisher userAgentPublisher0, HeartBeatInfo heartBeatInfo0) {
    }

    private static JSONObject buildCreateFirebaseInstallationRequestBody(String s, String s1) throws JSONException {
    }

    private static JSONObject buildGenerateAuthTokenRequestBody() throws JSONException {
    }

    public InstallationResponse createFirebaseInstallation(String s, String s1, String s2, String s3, String s4) throws IOException {
    }

    public void deleteFirebaseInstallation(String s, String s1, String s2, String s3) throws FirebaseException, IOException {
    }

    public TokenResult generateAuthToken(String s, String s1, String s2, String s3) throws IOException {
    }

    private String getFingerprintHashForPackage() {
    }

    private HttpURLConnection openHttpURLConnection(URL uRL0, String s) throws IOException {
    }

    static long parseTokenExpirationTimestamp(String s) {
        Preconditions.checkArgument(FirebaseInstallationServiceClient.EXPIRATION_TIMESTAMP_PATTERN.matcher(s).matches(), "Invalid Expiration Timestamp.");
        return s == null || s.length() == 0 ? 0L : Long.parseLong(s.substring(0, s.length() - 1));
    }

    private InstallationResponse readCreateResponse(HttpURLConnection httpURLConnection0) throws IOException {
    }

    private TokenResult readGenerateAuthTokenResponse(HttpURLConnection httpURLConnection0) throws IOException {
    }

    private void writeFIDCreateRequestBodyToOutputStream(HttpURLConnection httpURLConnection0, String s, String s1) throws IOException {
    }

    private void writeGenerateAuthTokenRequestBodyToOutputStream(HttpURLConnection httpURLConnection0) throws IOException {
    }
}

