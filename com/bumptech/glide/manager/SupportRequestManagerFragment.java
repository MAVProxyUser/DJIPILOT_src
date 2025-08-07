package com.bumptech.glide.manager;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.RequestManager;
import java.util.HashSet;
import java.util.Set;

public class SupportRequestManagerFragment extends Fragment {
    class SupportFragmentRequestManagerTreeNode implements RequestManagerTreeNode {
        final SupportRequestManagerFragment bAs;

        private SupportFragmentRequestManagerTreeNode(SupportRequestManagerFragment supportRequestManagerFragment0) {
        }

        SupportFragmentRequestManagerTreeNode(SupportRequestManagerFragment supportRequestManagerFragment0, com.bumptech.glide.manager.SupportRequestManagerFragment.1 supportRequestManagerFragment$10) {
        }

        @Override  // com.bumptech.glide.manager.RequestManagerTreeNode
        public Set De() {
        }
    }

    private final ActivityFragmentLifecycle bAc;
    private final RequestManagerTreeNode bAd;
    private RequestManager bAe;
    private final HashSet bAf;
    private SupportRequestManagerFragment bAr;

    public SupportRequestManagerFragment() {
    }

    public SupportRequestManagerFragment(ActivityFragmentLifecycle activityFragmentLifecycle0) {
    }

    ActivityFragmentLifecycle Df() {
    }

    public RequestManager Dg() {
    }

    public RequestManagerTreeNode Dh() {
    }

    public Set Di() {
    }

    private boolean Wwww(Fragment fragment0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestManager requestManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SupportRequestManagerFragment supportRequestManagerFragment0) {
        this.bAf.remove(supportRequestManagerFragment0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SupportRequestManagerFragment supportRequestManagerFragment0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onAttach(Activity activity0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDetach() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onLowMemory() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStart() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStop() {
    }

    class com.bumptech.glide.manager.SupportRequestManagerFragment.1 {
    }

}

