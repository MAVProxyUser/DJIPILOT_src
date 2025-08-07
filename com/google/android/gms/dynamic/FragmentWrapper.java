package com.google.android.gms.dynamic;

import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;

public final class FragmentWrapper extends Stub {
    private Fragment zzia;

    private FragmentWrapper(Fragment fragment0) {
        this.zzia = fragment0;
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final Bundle getArguments() {
        return this.zzia.getArguments();
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final int getId() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean getRetainInstance() {
        return this.zzia.getRetainInstance();
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final String getTag() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final int getTargetRequestCode() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean getUserVisibleHint() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean isAdded() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean isDetached() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean isHidden() {
        return this.zzia.isHidden();
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean isInLayout() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean isRemoving() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean isResumed() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean isVisible() {
        return this.zzia.isVisible();
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final void setHasOptionsMenu(boolean z) {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final void setMenuVisibility(boolean z) {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final void setRetainInstance(boolean z) {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final void setUserVisibleHint(boolean z) {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final void startActivity(Intent intent0) {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final void startActivityForResult(Intent intent0, int v) {
    }

    public static FragmentWrapper wrap(Fragment fragment0) {
        return fragment0 == null ? null : new FragmentWrapper(fragment0);
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final void zza(IObjectWrapper iObjectWrapper0) {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final IObjectWrapper zzae() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final IFragmentWrapper zzaf() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final IObjectWrapper zzag() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final IFragmentWrapper zzah() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final IObjectWrapper zzai() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final void zzb(IObjectWrapper iObjectWrapper0) {
    }
}

