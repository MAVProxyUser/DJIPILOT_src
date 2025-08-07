package com.dji.industry.pandora.uikit.toolbar;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;

public class ActionModeImpl extends ActionMode {
    private MenuInflater Xxxxxxx;
    private Menu cmQ;
    private CharSequence cmR;
    private ActionModeDelegate cmS;
    private Context mContext;
    private CharSequence mTitle;

    public ActionModeImpl(Context context0, ActionModeDelegate actionModeDelegate0) {
    }

    @Override  // android.view.ActionMode
    public void finish() {
    }

    @Override  // android.view.ActionMode
    public View getCustomView() {
        return null;
    }

    @Override  // android.view.ActionMode
    public Menu getMenu() {
        return this.cmQ;
    }

    @Override  // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        if(this.Xxxxxxx == null) {
            this.Xxxxxxx = new MenuInflater(this.mContext);
        }
        return this.Xxxxxxx;
    }

    @Override  // android.view.ActionMode
    public CharSequence getSubtitle() {
    }

    @Override  // android.view.ActionMode
    public CharSequence getTitle() {
    }

    @Override  // android.view.ActionMode
    public void invalidate() {
    }

    @Override  // android.view.ActionMode
    public void setCustomView(View view0) {
    }

    @Override  // android.view.ActionMode
    public void setSubtitle(int v) {
    }

    @Override  // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence0) {
    }

    @Override  // android.view.ActionMode
    public void setTitle(int v) {
        this.setTitle(this.mContext.getResources().getString(v));
    }

    @Override  // android.view.ActionMode
    public void setTitle(CharSequence charSequence0) {
    }
}

