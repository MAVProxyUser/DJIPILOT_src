package com.bumptech.glide.manager;

import android.app.Activity;
import android.app.Fragment;
import com.bumptech.glide.RequestManager;
import java.util.HashSet;
import java.util.Set;

public class RequestManagerFragment extends Fragment {
    class FragmentRequestManagerTreeNode implements RequestManagerTreeNode {
        final RequestManagerFragment bAh;

        private FragmentRequestManagerTreeNode(RequestManagerFragment requestManagerFragment0) {
        }

        FragmentRequestManagerTreeNode(RequestManagerFragment requestManagerFragment0, com.bumptech.glide.manager.RequestManagerFragment.1 requestManagerFragment$10) {
        }

        @Override  // com.bumptech.glide.manager.RequestManagerTreeNode
        public Set De() {
        }
    }

    private final ActivityFragmentLifecycle bAc;
    private final RequestManagerTreeNode bAd;
    private RequestManager bAe;
    private final HashSet bAf;
    private RequestManagerFragment bAg;

    public RequestManagerFragment() {
    }

    RequestManagerFragment(ActivityFragmentLifecycle activityFragmentLifecycle0) {
    }

    ActivityFragmentLifecycle Df() {
        return this.bAc;
    }

    public RequestManager Dg() {
    }

    public RequestManagerTreeNode Dh() {
    }

    public Set Di() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestManager requestManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestManagerFragment requestManagerFragment0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestManagerFragment requestManagerFragment0) {
    }

    @Override  // android.app.Fragment
    public void onAttach(Activity activity0) {
    }

    @Override  // android.app.Fragment
    public void onDestroy() {
    }

    @Override  // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        RequestManagerFragment requestManagerFragment0 = this.bAg;
        if(requestManagerFragment0 != null) {
            requestManagerFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            this.bAg = null;
        }
    }

    @Override  // android.app.Fragment
    public void onLowMemory() {
    }

    @Override  // android.app.Fragment
    public void onStart() {
    }

    @Override  // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.bAc.onStop();
    }

    @Override  // android.app.Fragment
    public void onTrimMemory(int v) {
    }

    class com.bumptech.glide.manager.RequestManagerFragment.1 {
    }

}

