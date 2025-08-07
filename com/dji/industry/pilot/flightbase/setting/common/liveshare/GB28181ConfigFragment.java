package com.dji.industry.pilot.flightbase.setting.common.liveshare;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.dji.industry.pandora.uikit.widget.cell.EditorTextCell;
import com.dji.industry.pilot.data.entity.GBLiveConfig;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;

public class GB28181ConfigFragment extends MenuFragment {
    private GBLiveConfig dRP;
    EditorTextCell mClientChannel1;
    EditorTextCell mClientChannel2;
    EditorTextCell mClientId;
    EditorTextCell mClientPassword;
    EditorTextCell mClientPort;
    EditorTextCell mServerAddress;
    EditorTextCell mServerId;
    EditorTextCell mServerPort;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(EditorTextCell editorTextCell0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(EditorTextCell editorTextCell0, String s) {
        if(!this.dRP.getServerId().equals(s)) {
            this.dRP.setServerId(s);
            SharedPreferencesUtil.putString("pref_key_gb28181_config_server_id", s, true);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorTextCell editorTextCell0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorTextCell editorTextCell0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorTextCell editorTextCell0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorTextCell editorTextCell0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorTextCell editorTextCell0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorTextCell editorTextCell0, String s) {
        if(!this.dRP.getIpAddress().equals(s)) {
            this.dRP.setIpAddress(s);
            SharedPreferencesUtil.putString("pref_key_gb28181_config_ip", s, true);
        }
    }

    private GBLiveConfig aCt() {
    }

    private void aCu() {
    }

    private void amQ() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$5db9XhzKe2D4I_ygu5RB-49u7oQ(GB28181ConfigFragment gB28181ConfigFragment0, EditorTextCell editorTextCell0, String s) {
    }

    public static void lambda$5lG1sqVeerA57zkYtcrUWZ6y8dU(GB28181ConfigFragment gB28181ConfigFragment0, EditorTextCell editorTextCell0, String s) {
        gB28181ConfigFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(editorTextCell0, s);
    }

    public static void lambda$8WGqSah4OD68qlYMuJmN4xAJsLE(GB28181ConfigFragment gB28181ConfigFragment0, EditorTextCell editorTextCell0, String s) {
    }

    public static void lambda$Ac7GnUrf5HvKIj0QL_YMFb07J8U(GB28181ConfigFragment gB28181ConfigFragment0, EditorTextCell editorTextCell0, String s) {
    }

    public static void lambda$CIvEG60gSNCZ5Anxn-ZSMaushZ4(GB28181ConfigFragment gB28181ConfigFragment0, EditorTextCell editorTextCell0, String s) {
    }

    public static void lambda$CWXc3FH19-Jm1rW_0OQrnUYrtlM(GB28181ConfigFragment gB28181ConfigFragment0, EditorTextCell editorTextCell0, String s) {
        gB28181ConfigFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwww(editorTextCell0, s);
    }

    public static void lambda$SSqzQJm03m7YDMN7B06EiWADiQ4(GB28181ConfigFragment gB28181ConfigFragment0) {
        gB28181ConfigFragment0.aCu();
    }

    public static void lambda$fHpPAiPgKnDrGsSdbkaDD71JbE4(GB28181ConfigFragment gB28181ConfigFragment0, EditorTextCell editorTextCell0, String s) {
    }

    public static void lambda$fqpR8sst7cGWftegtGwPMdKgtmU(GB28181ConfigFragment gB28181ConfigFragment0, EditorTextCell editorTextCell0, String s) {
        gB28181ConfigFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(editorTextCell0, s);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }
}

