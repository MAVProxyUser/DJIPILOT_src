package com.google.firebase.crashlytics.internal.ndk;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class BinaryImagesConverter {
    interface FileIdStrategy {
        String createId(File arg1) throws IOException;
    }

    private static final String DATA_DIR;
    private final Context context;
    private final FileIdStrategy fileIdStrategy;

    BinaryImagesConverter(Context context0, FileIdStrategy binaryImagesConverter$FileIdStrategy0) {
        this.context = context0;
        this.fileIdStrategy = binaryImagesConverter$FileIdStrategy0;
    }

    byte[] convert(BufferedReader bufferedReader0) throws IOException {
    }

    byte[] convert(String s) throws IOException {
    }

    private File correctDataPath(File file0) {
    }

    private static JSONObject createBinaryImageJson(String s, ProcMapEntry procMapEntry0) throws JSONException {
    }

    private static byte[] generateBinaryImagesJsonString(JSONArray jSONArray0) {
    }

    private File getLibraryFile(String s) {
    }

    private static boolean isRelevant(ProcMapEntry procMapEntry0) {
        return procMapEntry0.perms.indexOf(120) != -1 && procMapEntry0.path.indexOf(0x2F) != -1;
    }

    private static String joinMapsEntries(JSONArray jSONArray0) throws JSONException {
    }

    private JSONObject jsonFromMapEntryString(String s) {
    }

    private JSONArray parseProcMapsJsonFromStream(BufferedReader bufferedReader0) throws IOException {
    }

    private JSONArray parseProcMapsJsonFromString(String s) {
    }
}

