package com.dji.industry.pandora.uikit.materialdialogs.folderselector;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.dji.industry.pandora.R.string;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.InputCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.ListCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.SingleButtonCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.materialdialogs.util.DialogUtils;
import java.io.File;
import java.io.Serializable;
import java.util.Comparator;

public class FolderChooserDialog extends DialogFragment implements ListCallback {
    public static class Builder implements Serializable {
        boolean allowNewFolder;
        transient Fragment amS;
        int cancelButton;
        int chooseButton;
        transient FragmentActivity clk;
        String goUpLabel;
        String initialPath;
        String mediumFont;
        int newFolderButton;
        String regularFont;
        String tag;

        private Builder() {
            this.chooseButton = string.md_choose_label;
            this.cancelButton = 0x1040000;
            this.goUpLabel = "...";
            this.initialPath = Environment.getExternalStorageDirectory().getAbsolutePath();
        }

        public Builder(Fragment fragment0) {
        }

        public Builder(FragmentActivity fragmentActivity0) {
        }

        public Builder allowNewFolder(boolean z, int v) {
        }

        public FolderChooserDialog build() {
        }

        public Builder cancelButton(int v) {
        }

        public Builder chooseButton(int v) {
            this.chooseButton = v;
            return this;
        }

        public Builder goUpLabel(String s) {
        }

        public Builder initialPath(String s) {
        }

        public FolderChooserDialog show() {
            FolderChooserDialog folderChooserDialog0 = this.build();
            folderChooserDialog0.show();
            return folderChooserDialog0;
        }

        public Builder tag(String s) {
        }

        public Builder typeface(String s, String s1) {
            this.mediumFont = s;
            this.regularFont = s1;
            return this;
        }
    }

    public interface FolderCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FolderChooserDialog arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FolderChooserDialog arg1, File arg2);
    }

    static class FolderSorter implements Comparator {
        private FolderSorter() {
        }

        FolderSorter(com.dji.industry.pandora.uikit.materialdialogs.folderselector.FolderChooserDialog.1 folderChooserDialog$10) {
        }

        public int compare(File file0, File file1) {
            return file0.getName().compareTo(file1.getName());
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    private static final String DEFAULT_TAG;
    private File clq;
    private File[] clr;
    private boolean clt;
    private FolderCallback clw;

    private void Su() {
    }

    String[] Sx() {
    }

    private void Sy() {
        new com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder(((Context)DialogUtils.checkNotNull(this.getActivity(), "activity"))).hT(this.Sz().newFolderButton).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, 0, false, new InputCallback() {
            final FolderChooserDialog clx;

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$InputCallback
            public void onInput(MaterialDialog materialDialog0, CharSequence charSequence0) {
            }
        }).Ra();
    }

    private Builder Sz() {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FolderChooserDialog folderChooserDialog0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FolderChooserDialog folderChooserDialog0) {
    }

    static FolderCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FolderChooserDialog folderChooserDialog0) {
    }

    static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FolderChooserDialog folderChooserDialog0) {
    }

    File[] listFiles() {
    }

    @Override  // androidx.fragment.app.DialogFragment
    public void onAttach(Context context0) {
    }

    @Override  // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle0) {

        class com.dji.industry.pandora.uikit.materialdialogs.folderselector.FolderChooserDialog.1 implements SingleButtonCallback {
            final FolderChooserDialog clx;

            com.dji.industry.pandora.uikit.materialdialogs.folderselector.FolderChooserDialog.1(FolderChooserDialog folderChooserDialog0) {
            }

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$SingleButtonCallback
            public void onClick(MaterialDialog materialDialog0, DialogAction dialogAction0) {
                materialDialog0.dismiss();
            }
        }


        class com.dji.industry.pandora.uikit.materialdialogs.folderselector.FolderChooserDialog.2 implements SingleButtonCallback {
            final FolderChooserDialog clx;

            com.dji.industry.pandora.uikit.materialdialogs.folderselector.FolderChooserDialog.2(FolderChooserDialog folderChooserDialog0) {
            }

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$SingleButtonCallback
            public void onClick(MaterialDialog materialDialog0, DialogAction dialogAction0) {
            }
        }


        class com.dji.industry.pandora.uikit.materialdialogs.folderselector.FolderChooserDialog.3 implements SingleButtonCallback {
            final FolderChooserDialog clx;

            com.dji.industry.pandora.uikit.materialdialogs.folderselector.FolderChooserDialog.3(FolderChooserDialog folderChooserDialog0) {
            }

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$SingleButtonCallback
            public void onClick(MaterialDialog materialDialog0, DialogAction dialogAction0) {
            }
        }

    }

    @Override  // androidx.fragment.app.DialogFragment
    public void onDismiss(DialogInterface dialogInterface0) {
    }

    @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$ListCallback
    public void onSelection(MaterialDialog materialDialog0, View view0, int v, CharSequence charSequence0) {
    }

    private void reload() {
    }

    public void show() {
    }
}

