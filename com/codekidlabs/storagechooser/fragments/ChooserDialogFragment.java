package com.codekidlabs.storagechooser.fragments;

import android.app.Dialog;
import android.app.DialogFragment;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager.LayoutParams;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import com.codekidlabs.storagechooser.Content;
import com.codekidlabs.storagechooser.StorageChooser;
import com.codekidlabs.storagechooser.models.Config;
import com.codekidlabs.storagechooser.utils.FileUtil;
import com.codekidlabs.storagechooser.utils.MemoryUtil;
import java.util.List;

public class ChooserDialogFragment extends DialogFragment {
    private String TAG;
    private View aNY;
    private static final boolean bDO;
    private List bDP;
    private MemoryUtil bDQ;
    private FileUtil bDR;
    private Config bDS;
    private int bDT;
    private List bDo;
    private Content bDy;
    private ViewGroup mContainer;
    private Handler mHandler;

    private void Ew() {
    }

    public static Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, boolean z) {
        return z ? Typeface.createFromAsset(context0.getAssets(), s) : Typeface.createFromFile(s);
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChooserDialogFragment chooserDialogFragment0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChooserDialogFragment chooserDialogFragment0, int v) {
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutInflater layoutInflater0, ViewGroup viewGroup0) {
    }

    static Config Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChooserDialogFragment chooserDialogFragment0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChooserDialogFragment chooserDialogFragment0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, View view0, boolean z) {

        class com.codekidlabs.storagechooser.fragments.ChooserDialogFragment.1 implements AdapterView.OnItemClickListener {
            final ChooserDialogFragment bDU;

            com.codekidlabs.storagechooser.fragments.ChooserDialogFragment.1(ChooserDialogFragment chooserDialogFragment0) {
            }

            @Override  // android.widget.AdapterView$OnItemClickListener
            public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
            }
        }

    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, String s, long v1) {
    }

    private void ep(int v) {
    }

    private String eq(int v) {
    }

    @Override  // android.app.DialogFragment
    public void onCancel(DialogInterface dialogInterface0) {
    }

    @Override  // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle0) {
        Dialog dialog0 = StorageChooser.bCu;
        dialog0.setContentView(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutInflater.from(this.getActivity().getApplicationContext()), this.mContainer));
        WindowManager.LayoutParams windowManager$LayoutParams0 = new WindowManager.LayoutParams();
        windowManager$LayoutParams0.copyFrom(dialog0.getWindow().getAttributes());
        windowManager$LayoutParams0.width = -2;
        windowManager$LayoutParams0.height = -2;
        dialog0.getWindow().setAttributes(windowManager$LayoutParams0);
        return dialog0;
    }

    @Override  // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }
}

