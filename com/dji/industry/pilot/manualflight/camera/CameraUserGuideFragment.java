package com.dji.industry.pilot.manualflight.camera;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CameraUserGuideFragment extends Fragment implements OnUserGuideListener {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public static CameraUserGuideFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Companion cameraUserGuideFragment$Companion0, boolean z, int v, Object object0) {
            if((v & 1) != 0) {
                z = false;
            }
            return cameraUserGuideFragment$Companion0.hB(z);
        }

        public final void hA(boolean z) {
        }

        public final CameraUserGuideFragment hB(boolean z) {
        }

        public final boolean isShowing() {
        }
    }

    private HashMap dwb;
    private boolean eXh;
    private static boolean eXi;
    public static final String eXj;
    public static final Companion eXk;

    static {
        CameraUserGuideFragment.eXk = new Companion(null);
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUserGuideFragment cameraUserGuideFragment0, boolean z) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUserGuideFragment cameraUserGuideFragment0) {
    }

    public void asT() {
    }

    @Override  // com.dji.industry.pilot.manualflight.camera.CameraUserGuideView$OnUserGuideListener
    public void bcD() {
    }

    public static final boolean bcE() {
        return CameraUserGuideFragment.eXi;
    }

    public final void dismiss() {
    }

    public static final void hz(boolean z) {
    }

    public View nc(int v) {
        if(this.dwb == null) {
            this.dwb = new HashMap();
        }
        View view0 = (View)this.dwb.get(Integer.valueOf(v));
        if(view0 == null) {
            View view1 = this.getView();
            if(view1 == null) {
                return null;
            }
            view0 = view1.findViewById(v);
            this.dwb.put(Integer.valueOf(v), view0);
        }
        return view0;
    }

    @Override  // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(layoutInflater0, "inflater");
        return layoutInflater0.inflate(0x7F0D0123, null);  // layout:fragment_camera_user_guide
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroyView() {
    }

    @Override  // com.dji.industry.pilot.manualflight.camera.CameraUserGuideView$OnUserGuideListener
    public void onDismiss() {
    }

    @Override  // com.dji.industry.pilot.manualflight.camera.CameraUserGuideView$OnUserGuideListener
    public void onFinish() {
    }

    @Override  // com.dji.industry.pilot.manualflight.camera.CameraUserGuideView$OnUserGuideListener
    public boolean qG(int v) {
    }
}

