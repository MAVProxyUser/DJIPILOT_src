package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;

public final class SupportFragmentWrapper extends Stub {
    private Fragment zzie;

    private SupportFragmentWrapper(Fragment fragment0) {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final Bundle getArguments() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final int getId() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean getRetainInstance() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final String getTag() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final int getTargetRequestCode() {
        return this.zzie.getTargetRequestCode();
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
        return this.zzie.isVisible();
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

    public static SupportFragmentWrapper wrap(Fragment fragment0) {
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
        return SupportFragmentWrapper.wrap(this.zzie.getTargetFragment());
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final IObjectWrapper zzai() {
    }

    @Override  // com.google.android.gms.dynamic.IFragmentWrapper
    public final void zzb(IObjectWrapper iObjectWrapper0) {
        View view0 = (View)ObjectWrapper.unwrap(iObjectWrapper0);
        this.zzie.unregisterForContextMenu(view0);
    }
}

