package com.dji.industry.pandora.uikit;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import butterknife.Unbinder;
import com.dji.industry.pandora.utils.ConfigurationEvent;

public abstract class BaseActivity extends AppCompatActivity {
    protected boolean isNeedStop;
    protected boolean mStateSaved;
    protected Unbinder mUnbinder;

    protected void addFragment(int v, BaseFragment baseFragment0) {
    }

    protected void detectDroneConnected() {
    }

    protected void detectNetworkConnected() {
    }

    protected abstract int getLayoutId();

    @Override  // androidx.fragment.app.FragmentActivity
    public void onBackPressed() {
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public void onDestroy() {
    }

    public void onEvent3MainThread(ConfigurationEvent configurationEvent0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onResume() {
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public void onStart() {
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public void onStop() {
    }

    protected void onViewBinding() {
    }

    protected void removeFragment() {
    }
}

