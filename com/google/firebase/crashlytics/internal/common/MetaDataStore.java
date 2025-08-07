package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.Logger;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

class MetaDataStore {
    private static final String KEYDATA_SUFFIX;
    private static final String KEY_USER_ID;
    private static final String METADATA_EXT;
    private static final String USERDATA_SUFFIX;
    private static final Charset UTF_8;
    private final File filesDir;

    static {
    }

    public MetaDataStore(File file0) {
        this.filesDir = file0;
    }

    public File getKeysFileForSession(String s) {
    }

    public File getUserDataFileForSession(String s) {
    }

    private static Map jsonToKeysData(String s) throws JSONException {
    }

    private static UserMetadata jsonToUserData(String s) throws JSONException {
    }

    private static String keysDataToJson(Map map0) throws JSONException {
    }

    public Map readKeyData(String s) {
    }

    public UserMetadata readUserData(String s) {
    }

    private static String userDataToJson(UserMetadata userMetadata0) throws JSONException {
        return new JSONObject(userMetadata0) {
            final UserMetadata val$userData;

        }.toString();
    }

    private static String valueOrNull(JSONObject jSONObject0, String s) {
    }

    public void writeKeyData(String s, Map map0) {
    }

    public void writeUserData(String s, UserMetadata userMetadata0) {
        BufferedWriter bufferedWriter1;
        String s1;
        File file0 = this.getUserDataFileForSession(s);
        BufferedWriter bufferedWriter0 = null;
        try {
            s1 = MetaDataStore.userDataToJson(userMetadata0);
            bufferedWriter1 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file0), MetaDataStore.UTF_8));
            goto label_7;
        }
        catch(Exception exception0) {
            goto label_13;
            try {
            label_7:
                bufferedWriter1.write(s1);
                bufferedWriter1.flush();
                goto label_24;
            }
            catch(Exception exception0) {
                bufferedWriter0 = bufferedWriter1;
                try {
                label_13:
                    Logger.getLogger().e("Error serializing user metadata.", exception0);
                }
                catch(Throwable throwable0) {
                    CommonUtils.closeOrLog(bufferedWriter0, "Failed to close user metadata file.");
                    throw throwable0;
                }
                CommonUtils.closeOrLog(bufferedWriter0, "Failed to close user metadata file.");
                return;
            }
            catch(Throwable throwable0) {
                bufferedWriter0 = bufferedWriter1;
            }
        }
        catch(Throwable throwable0) {
        }
        CommonUtils.closeOrLog(bufferedWriter0, "Failed to close user metadata file.");
        throw throwable0;
    label_24:
        CommonUtils.closeOrLog(bufferedWriter1, "Failed to close user metadata file.");
    }
}

