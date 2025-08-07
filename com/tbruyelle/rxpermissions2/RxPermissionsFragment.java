package com.tbruyelle.rxpermissions2;

import android.app.Fragment;
import android.os.Bundle;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;

public class RxPermissionsFragment extends Fragment {
    private boolean ceJ;
    private static final int iBb;
    private Map iBc;

    public RxPermissionsFragment() {
        this.iBc = new HashMap();
    }

    void Kkkkkkkkkkkkkk(String[] arr_s) {
    }

    public PublishSubject Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, PublishSubject publishSubject0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s, int[] arr_v, boolean[] arr_z) {
    }

    void log(String s) {
    }

    public void oQ(boolean z) {
        this.ceJ = z;
    }

    @Override  // android.app.Fragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Fragment
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        super.onRequestPermissionsResult(v, arr_s, arr_v);
        if(v != 42) {
            return;
        }
        boolean[] arr_z = new boolean[arr_s.length];
        for(int v1 = 0; v1 < arr_s.length; ++v1) {
            arr_z[v1] = this.shouldShowRequestPermissionRationale(arr_s[v1]);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_s, arr_v, arr_z);
    }

    boolean sN(String s) {
    }

    boolean sO(String s) {
        return this.getActivity().getPackageManager().isPermissionRevokedByPolicy(s, "com.dji.industry.pilot");
    }

    public PublishSubject sP(String s) {
    }

    public boolean sQ(String s) {
        return this.iBc.containsKey(s);
    }
}

