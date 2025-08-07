package com.dji.industry.pilot.homepage.flightacademy;

import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import org.json.JSONException;
import org.json.JSONObject;

public class FlightAcademyViewModel extends AndroidViewModel {
    static class JumpParamWrapper {
        private String mTitle;
        private String mUri;

        JumpParamWrapper(String s, String s1) {
        }

        public String getTitle() {
        }

        public String getUri() {
        }
    }

    private static final String TAG;
    private static final String eGE;
    private static final String eGF;
    private static final String eGG;
    private static final String eGH;
    private static final String eGI;
    private static final String eGJ;
    private static final String eGK;
    private static final String eGL;
    private MutableLiveData eGM;
    private MutableLiveData eGN;
    private MutableLiveData eGO;
    private String eGP;

    static {
    }

    public FlightAcademyViewModel(Application application0) {
        super(application0);
        this.eGM = new MutableLiveData();
        this.eGN = new MutableLiveData();
        this.eGO = new MutableLiveData();
    }

    private void Wwwww(Uri uri0) {
        try {
            new JSONObject().put("isShapedScreen", 0);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(uri0, "{\"code\":0,\"message\":\"\",\"data\":{\"isShapedScreen\":0}}");
        }
        catch(JSONException jSONException0) {
            jSONException0.printStackTrace();
        }
    }

    private void Wwwwww(Uri uri0) {
    }

    private void Wwwwwww(Uri uri0) {
    }

    boolean Wwwwwwww(Uri uri0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, String s) {
        if(uri0.getQueryParameterNames().contains("cb")) {
            String s1 = uri0.getQueryParameter("cb");
            this.eGM.setValue("javascript:jsbridge." + s1 + "(\'" + s + "\')");
        }
    }

    private void aSP() {
        this.eGN.Kkkkkkkkkkkkkkkkkkkk(null);
    }

    MutableLiveData aSQ() {
    }

    MutableLiveData aSR() {
    }

    MutableLiveData aSS() {
    }

    public String aST() {
    }

    public void iN(String s) {
    }
}

