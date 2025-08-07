package com.dji.industry.pilot.filepicker;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class FilePickerActivity_ViewBinding implements Unbinder {
    private FilePickerActivity dqq;

    public FilePickerActivity_ViewBinding(FilePickerActivity filePickerActivity0) {
    }

    public FilePickerActivity_ViewBinding(FilePickerActivity filePickerActivity0, View view0) {
        this.dqq = filePickerActivity0;
        filePickerActivity0.mToolbar = (Toolbar)Utils.findRequiredViewAsType(view0, 0x7F0A0F91, "field \'mToolbar\'", Toolbar.class);  // id:toolbar
        filePickerActivity0.mContainer = (FrameLayout)Utils.findRequiredViewAsType(view0, 0x7F0A02D0, "field \'mContainer\'", FrameLayout.class);  // id:container
        filePickerActivity0.mToolbarTitleView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0F99, "field \'mToolbarTitleView\'", TextView.class);  // id:toolbar_title
        filePickerActivity0.mSelectBtn = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0C50, "field \'mSelectBtn\'", TextView.class);  // id:select_btn
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        FilePickerActivity filePickerActivity0 = this.dqq;
        if(filePickerActivity0 != null) {
            this.dqq = null;
            filePickerActivity0.mToolbar = null;
            filePickerActivity0.mContainer = null;
            filePickerActivity0.mToolbarTitleView = null;
            filePickerActivity0.mSelectBtn = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

