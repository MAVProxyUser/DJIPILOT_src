package com.dji.utmisslib;

import com.dji.utmisslib.jni.JNIProguardKeepTag;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class UtmissUploadRecord implements JNIProguardKeepTag {
    List value;

    public UtmissUploadRecord() {
    }

    public UtmissUploadRecord(List list0) {
    }

    public static UtmissUploadRecord fromJson(String s) {
        int v;
        UtmissUploadRecord utmissUploadRecord0 = new UtmissUploadRecord();
        try {
            JSONArray jSONArray0 = new JSONObject(s).getJSONArray("value");
            v = 0;
            while(true) {
            label_3:
                if(v >= jSONArray0.length()) {
                    return utmissUploadRecord0;
                }
                utmissUploadRecord0.value.add(UtmissUploadRecordMsg.fromJson(jSONArray0.getString(v)));
                break;
            }
        }
        catch(Exception unused_ex) {
            return null;
        }
        ++v;
        goto label_3;
    }

    public List getValue() {
        return this.value;
    }

    public void setValue(List list0) {
        this.value = list0;
    }

    public JSONObject toJson() {
    }

    @Override
    public String toString() {
    }
}

