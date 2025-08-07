package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender.SendIntentException;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public abstract class FragmentHostCallback extends FragmentContainer {
    private final int anx;
    private final Activity mActivity;
    private final Context mContext;
    final FragmentManagerImpl mFragmentManager;
    private final Handler mHandler;

    FragmentHostCallback(Activity activity0, Context context0, Handler handler0, int v) {
    }

    public FragmentHostCallback(Context context0, Handler handler0, int v) {
        this(((context0 instanceof Activity) ? ((Activity)context0) : null), context0, handler0, v);
    }

    FragmentHostCallback(FragmentActivity fragmentActivity0) {
    }

    public boolean Kk(String s) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, Intent intent0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, Intent intent0, int v, Bundle bundle0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, IntentSender intentSender0, int v, Intent intent0, int v1, int v2, int v3, Bundle bundle0) throws IntentSender.SendIntentException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, String[] arr_s, int v) {
    }

    Activity getActivity() {
    }

    Context getContext() {
    }

    Handler getHandler() {
    }

    public void jR() {
    }

    FragmentManagerImpl jX() {
        return this.mFragmentManager;
    }

    void onAttachFragment(Fragment fragment0) {
    }

    public void onDump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    @Override  // androidx.fragment.app.FragmentContainer
    public View onFindViewById(int v) {
    }

    public abstract Object onGetHost();

    public LayoutInflater onGetLayoutInflater() {
    }

    public int onGetWindowAnimations() {
        return this.anx;
    }

    @Override  // androidx.fragment.app.FragmentContainer
    public boolean onHasView() {
    }

    public boolean onHasWindowAnimations() {
    }
}

