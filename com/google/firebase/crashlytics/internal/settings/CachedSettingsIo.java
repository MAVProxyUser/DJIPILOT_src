package com.google.firebase.crashlytics.internal.settings;

import android.content.Context;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import org.json.JSONObject;

public class CachedSettingsIo {
    private static final String SETTINGS_CACHE_FILENAME;
    private final Context context;

    public CachedSettingsIo(Context context0) {
        this.context = context0;
    }

    private File getSettingsFile() {
    }

    public JSONObject readCachedSettings() {
        JSONObject jSONObject1;
        FileInputStream fileInputStream0;
        Logger.getLogger().d("Reading cached settings...");
        JSONObject jSONObject0 = null;
        try {
            File file0 = this.getSettingsFile();
            if(file0.exists()) {
                fileInputStream0 = new FileInputStream(file0);
                jSONObject1 = new JSONObject(CommonUtils.streamToString(fileInputStream0));
                jSONObject0 = fileInputStream0;
            }
            else {
                goto label_11;
            }
            goto label_28;
        }
        catch(Exception exception0) {
            goto label_14;
        }
        catch(Throwable throwable0) {
            CommonUtils.closeOrLog(((Closeable)jSONObject0), "Error while closing settings cache file.");
            throw throwable0;
        }
        try {
            jSONObject1 = new JSONObject(CommonUtils.streamToString(fileInputStream0));
            jSONObject0 = fileInputStream0;
            goto label_28;
        }
        catch(Exception exception0) {
        }
        catch(Throwable throwable1) {
            throwable0 = throwable1;
            jSONObject0 = fileInputStream0;
            CommonUtils.closeOrLog(((Closeable)jSONObject0), "Error while closing settings cache file.");
            throw throwable0;
        }
        goto label_15;
        try {
        label_11:
            Logger.getLogger().d("No cached settings found.");
            goto label_27;
        }
        catch(Exception exception0) {
        }
        catch(Throwable throwable0) {
            CommonUtils.closeOrLog(((Closeable)jSONObject0), "Error while closing settings cache file.");
            throw throwable0;
        }
    label_14:
        fileInputStream0 = null;
        try {
        label_15:
            Logger.getLogger().e("Failed to fetch cached settings", exception0);
        }
        catch(Throwable throwable1) {
            throwable0 = throwable1;
            jSONObject0 = fileInputStream0;
            CommonUtils.closeOrLog(((Closeable)jSONObject0), "Error while closing settings cache file.");
            throw throwable0;
        }
        CommonUtils.closeOrLog(fileInputStream0, "Error while closing settings cache file.");
        return null;
    label_27:
        jSONObject1 = null;
    label_28:
        CommonUtils.closeOrLog(((Closeable)jSONObject0), "Error while closing settings cache file.");
        return jSONObject1;
    }

    public void writeCachedSettings(long v, JSONObject jSONObject0) {
        FileWriter fileWriter1;
        Logger.getLogger().d("Writing settings to cache file...");
        if(jSONObject0 != null) {
            FileWriter fileWriter0 = null;
            try {
                jSONObject0.put("expires_at", v);
                fileWriter1 = new FileWriter(this.getSettingsFile());
                goto label_8;
            }
            catch(Exception exception0) {
                goto label_14;
                try {
                label_8:
                    fileWriter1.write(jSONObject0.toString());
                    fileWriter1.flush();
                    goto label_25;
                }
                catch(Exception exception0) {
                    fileWriter0 = fileWriter1;
                    try {
                    label_14:
                        Logger.getLogger().e("Failed to cache settings", exception0);
                    }
                    catch(Throwable throwable0) {
                        CommonUtils.closeOrLog(fileWriter0, "Failed to close settings writer.");
                        throw throwable0;
                    }
                    CommonUtils.closeOrLog(fileWriter0, "Failed to close settings writer.");
                    return;
                }
                catch(Throwable throwable0) {
                    fileWriter0 = fileWriter1;
                }
            }
            catch(Throwable throwable0) {
            }
            CommonUtils.closeOrLog(fileWriter0, "Failed to close settings writer.");
            throw throwable0;
        label_25:
            CommonUtils.closeOrLog(fileWriter1, "Failed to close settings writer.");
            return;
        }
    }
}

