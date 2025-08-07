package com.dji.industry.pandora.uikit.materialdialogs.folderselector;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.webkit.MimeTypeMap;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.ListCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.SingleButtonCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.materialdialogs.util.DialogUtils;
import java.io.File;
import java.io.Serializable;
import java.util.Comparator;

public class FileChooserDialog extends DialogFragment implements ListCallback {
    public static class Builder implements Serializable {
        transient Fragment amS;
        int cancelButton;
        transient FragmentActivity clk;
        String[] extensions;
        String goUpLabel;
        String initialPath;
        String mediumFont;
        String mimeType;
        String regularFont;
        String tag;

        private Builder() {
        }

        public Builder(Fragment fragment0) {
        }

        public Builder(FragmentActivity fragmentActivity0) {
            this.clk = fragmentActivity0;
        }

        public FileChooserDialog build() {
        }

        public Builder cancelButton(int v) {
        }

        public Builder extensionsFilter(String[] arr_s) {
        }

        public Builder goUpLabel(String s) {
        }

        public Builder initialPath(String s) {
        }

        public Builder mimeType(String s) {
        }

        public FileChooserDialog show() {
        }

        public Builder tag(String s) {
        }

        public Builder typeface(String s, String s1) {
            this.mediumFont = s;
            this.regularFont = s1;
            return this;
        }
    }

    public interface FileCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileChooserDialog arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileChooserDialog arg1, File arg2);
    }

    static class FileSorter implements Comparator {
        private FileSorter() {
        }

        FileSorter(com.dji.industry.pandora.uikit.materialdialogs.folderselector.FileChooserDialog.1 fileChooserDialog$10) {
        }

        public int compare(File file0, File file1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    private static final String DEFAULT_TAG;
    private File clq;
    private File[] clr;
    private boolean clt;
    private FileCallback clu;

    CharSequence[] St() {
    }

    private void Su() {
        try {
            this.clt = this.clq.getPath().split("/").length > 1;
        }
        catch(IndexOutOfBoundsException unused_ex) {
            this.clt = false;
        }
    }

    public String Sv() {
    }

    private Builder Sw() {
    }

    File[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String[] arr_s) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s, MimeTypeMap mimeTypeMap0) {
    }

    @Override  // androidx.fragment.app.DialogFragment
    public void onAttach(Context context0) {
    }

    @Override  // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle0) {

        class com.dji.industry.pandora.uikit.materialdialogs.folderselector.FileChooserDialog.1 implements SingleButtonCallback {
            final FileChooserDialog clv;

            com.dji.industry.pandora.uikit.materialdialogs.folderselector.FileChooserDialog.1() {
                FileChooserDialog.this = fileChooserDialog0;
                super();
            }

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$SingleButtonCallback
            public void onClick(MaterialDialog materialDialog0, DialogAction dialogAction0) {
                materialDialog0.dismiss();
            }
        }

    }

    @Override  // androidx.fragment.app.DialogFragment
    public void onDismiss(DialogInterface dialogInterface0) {
        super.onDismiss(dialogInterface0);
        FileCallback fileChooserDialog$FileCallback0 = this.clu;
        if(fileChooserDialog$FileCallback0 != null) {
            fileChooserDialog$FileCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
    }

    @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$ListCallback
    public void onSelection(MaterialDialog materialDialog0, View view0, int v, CharSequence charSequence0) {
        boolean z = true;
        if((this.clt) && v == 0) {
            this.clq = this.clq.getParentFile();
            if(this.clq.getAbsolutePath().equals("/storage/emulated")) {
                this.clq = this.clq.getParentFile();
            }
            if(this.clq.getParent() == null) {
                z = false;
            }
            this.clt = z;
        }
        else {
            File[] arr_file = this.clr;
            if(this.clt) {
                --v;
            }
            this.clq = arr_file[v];
            this.clt = true;
            if(this.clq.getAbsolutePath().equals("/storage/emulated")) {
                this.clq = Environment.getExternalStorageDirectory();
            }
        }
        if(this.clq.isFile()) {
            this.clu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.clq);
            this.dismiss();
            return;
        }
        this.clr = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Sw().mimeType, this.Sw().extensions);
        MaterialDialog materialDialog1 = (MaterialDialog)this.getDialog();
        materialDialog1.setTitle(this.clq.getAbsolutePath());
        ((Bundle)DialogUtils.checkNotNull(this.getArguments(), "arguments")).putString("current_path", this.clq.getAbsolutePath());
        materialDialog1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.St());
    }

    public void show() {
    }
}

