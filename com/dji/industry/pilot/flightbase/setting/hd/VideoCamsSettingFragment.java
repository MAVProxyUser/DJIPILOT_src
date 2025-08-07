package com.dji.industry.pilot.flightbase.setting.hd;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.flightbase.livevideo.LiveVideoDisplay;
import com.dji.industry.pilot.flightbase.livevideo.LiveVideoStream;
import com.dji.industry.pilot.flightbase.livevideo.VideoCameraManager;
import com.dji.industry.pilot.flightbase.livevideo.VideoCameraParam;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import java.util.ArrayList;
import java.util.List;

public class VideoCamsSettingFragment extends MenuFragment implements AdapterView.OnItemSelectedListener, LiveVideoDisplay {
    public static class CameraInfo {
        public CameraIndex dZc;
        public String name;

        public CameraInfo(CameraIndex cameraIndex0, String s) {
        }

        @Override
        public String toString() {
        }
    }

    private Presenter dXV;
    private String dYU;
    private String dYV;
    private List dYW;
    private List dYX;
    private CameraIndex dYY;
    private CameraIndex dYZ;
    Spinner mSdrMainCamSpinner;
    View mSdrMainCameraRl;
    Spinner mSdrSecondaryCamSpinner;
    View mSdrSecondaryCameraRl;

    public VideoCamsSettingFragment() {
        this.dYU = "FPV";
        this.dYV = "";
        this.dYW = new ArrayList();
        this.dYX = new ArrayList();
    }

    private void IN() {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CameraIndex cameraIndex0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Spinner spinner0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CameraIndex cameraIndex0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, CameraIndex cameraIndex1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Spinner spinner0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Spinner spinner0, List list0) {

        class com.dji.industry.pilot.flightbase.setting.hd.VideoCamsSettingFragment.1 extends ArrayAdapter {
            final Spinner dZa;
            final VideoCamsSettingFragment dZb;

            com.dji.industry.pilot.flightbase.setting.hd.VideoCamsSettingFragment.1(Context context0, int v, Spinner spinner0) {
                VideoCamsSettingFragment.this = videoCamsSettingFragment0;
                this.dZa = spinner0;
                super(context0, v);
            }

            private boolean Wwwwwwwwwwwwwwwwww(TextView textView0) {
            }

            @Override  // android.widget.ArrayAdapter
            public View getDropDownView(int v, View view0, ViewGroup viewGroup0) {
            }
        }

    }

    private List Xxxxxxx(List list0) {
    }

    private List Xxxxxxxx(List list0) {
    }

    private void aGq() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$cbzQ1ULbzp_krUUefWnhMFgzi6E(VideoCamsSettingFragment videoCamsSettingFragment0, Spinner spinner0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView0, View view0, int v, long v1) {
        int v3;
        CameraIndex cameraIndex0 = null;
        switch(adapterView0.getId()) {
            case 0x7F0A0D22: {  // id:setting_menu_main_video_cameras_spinner
                if(this.dYW != null && this.dYW.get(v) != null) {
                    cameraIndex0 = ((CameraInfo)this.dYW.get(v)).dZc;
                }
                CameraIndex cameraIndex1 = this.dYZ;
                if(cameraIndex0 == cameraIndex1 && cameraIndex0 != CameraIndex.UNKNOWN) {
                    cameraIndex1 = this.dYY;
                    int v2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dYX, cameraIndex1);
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mSdrSecondaryCamSpinner, v2);
                }
                VideoCameraManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new VideoCameraParam().c(cameraIndex0).c(cameraIndex1));
                return;
            }
            case 0x7F0A0D6E: {  // id:setting_menu_secondary_video_cameras_spinner
                break;
            }
            default: {
                return;
            }
        }
        CameraIndex cameraIndex2 = this.dYY;
        if(this.dYX != null && this.dYX.get(v) != null) {
            cameraIndex0 = ((CameraInfo)this.dYX.get(v)).dZc;
        }
        if(cameraIndex0 == this.dYY) {
            cameraIndex2 = this.dYZ;
            if(cameraIndex2 == CameraIndex.FPV) {
                v3 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dYW, this.dYY);
                if(v3 >= 0) {
                    cameraIndex2 = ((CameraInfo)this.dYW.get(v3)).dZc;
                }
            }
            else {
                v3 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dYW, cameraIndex2);
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mSdrMainCamSpinner, v3);
        }
        VideoCameraManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new VideoCameraParam().c(cameraIndex2).c(cameraIndex0));
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView0) {
    }

    public void setPresenter(Presenter hDMenuContract$Presenter0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoDisplay
    public void showLiveVideo(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
    }
}

