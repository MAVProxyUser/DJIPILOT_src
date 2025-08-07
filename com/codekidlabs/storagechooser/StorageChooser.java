package com.codekidlabs.storagechooser;

import android.app.Activity;
import android.app.Dialog;
import android.app.FragmentManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.codekidlabs.storagechooser.models.Config;
import java.util.ArrayList;
import java.util.List;

public class StorageChooser {
    public static class Builder {
        Config bCC;
        private boolean bCD;
        private boolean bCE;
        private boolean bCF;
        private boolean bCG;
        private boolean bCH;
        private boolean bCI;
        private boolean bCJ;
        private boolean bCK;
        private boolean bCL;
        private boolean bCM;
        private boolean bCN;
        private boolean bCO;
        private float bCP;
        private Content bCQ;
        private Theme bCR;
        private FileType bCS;
        private ArrayList bCT;
        private Activity mActivity;
        private String type;

        public Builder A(String s) {
        }

        public Builder B(String s) {
            this.bCC.Mmmm(s);
            return this;
        }

        public Builder C(String s) {
        }

        public Builder Ccccccc(boolean z) {
        }

        public Builder Cccccccc(boolean z) {
        }

        public Builder Ccccccccc(boolean z) {
        }

        public Builder Cccccccccc(boolean z) {
        }

        public Builder Ccccccccccc(boolean z) {
        }

        public Builder Ep() {
        }

        public Builder Eq() {
            this.bCC.Mm(false);
            return this;
        }

        public StorageChooser Er() {
        }

        public Builder O0000000(float f) {
            this.bCP = f;
            return this;
        }

        public Builder Wwwww(List list0) {
        }

        public Builder Wwwwwww(Activity activity0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SharedPreferences sharedPreferences0) {
            this.bCC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sharedPreferences0);
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Content content0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileType storageChooser$FileType0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Theme storageChooser$Theme0) {
            this.bCR = storageChooser$Theme0;
            return this;
        }

        public Builder Zz(boolean z) {
        }

        public Builder Zzz(boolean z) {
        }

        public Builder Zzzz(boolean z) {
        }

        public Builder Zzzzz(boolean z) {
        }

        public Builder Zzzzzz(boolean z) {
        }

        public Builder z(String s) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FileType extends Enum {
        public static final enum FileType ARCHIVE;
        public static final enum FileType AUDIO;
        public static final enum FileType DOCS;
        public static final enum FileType IMAGES;
        public static final enum FileType VIDEO;
        private static final FileType[] bCU;

        static {
        }

        private FileType(String s, int v) {
        }

        public static FileType valueOf(String s) {
        }

        public static FileType[] values() {
        }
    }

    public interface OnCancelListener {
        void onCancel();
    }

    public interface OnMultipleSelectListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arg1);
    }

    public interface OnSelectListener {
        void onSelect(String arg1);
    }

    public static class Theme {
        public static final int bCV;
        public static final int bCW;
        public static final int bCX;
        public static final int bCY;
        public static final int bCZ;
        public static final int bDa;
        public static final int bDb;
        public static final int bDc;
        public static final int bDd;
        public static final int bDe;
        public static final int bDf;
        public static final int bDg;
        public static final int bDh;
        public static final int bDi;
        public static final int bDj;
        int[] bDk;
        Context context;

        public Theme(Context context0) {
        }

        public int[] Es() {
        }

        public int[] Et() {
        }

        public int[] Eu() {
        }

        public void Wwwwwwwwwwwwwwwwww(int[] arr_v) {
        }
    }

    public static final String NONE;
    private final String TAG;
    private Activity bCA;
    public static final String bCs;
    public static final String bCt;
    public static Dialog bCu;
    public static Config bCv;
    public static OnSelectListener bCw;
    public static OnCancelListener bCx;
    public static OnMultipleSelectListener bCy;
    public static String bCz;

    static {
    }

    public StorageChooser() {
    }

    StorageChooser(Activity activity0, Config config0) {
    }

    public static Config Ek() {
    }

    private Activity El() {
        return this.bCA;
    }

    private OnSelectListener Em() {
        return new OnSelectListener() {
            final StorageChooser bCB;

            @Override  // com.codekidlabs.storagechooser.StorageChooser$OnSelectListener
            public void onSelect(String s) {
                Log.e(StorageChooser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bCB), "You need to setup OnSelectListener from your side. OUTPUT: " + s);
            }
        };
    }

    private OnCancelListener En() {

        class com.codekidlabs.storagechooser.StorageChooser.2 implements OnCancelListener {
            final StorageChooser bCB;

            com.codekidlabs.storagechooser.StorageChooser.2(StorageChooser storageChooser0) {
            }

            @Override  // com.codekidlabs.storagechooser.StorageChooser$OnCancelListener
            public void onCancel() {
                Log.e(StorageChooser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bCB), "You need to setup OnCancelListener from your side. This is default OnCancelListener fired.");
            }
        }

    }

    private OnMultipleSelectListener Eo() {
        return new OnMultipleSelectListener() {
            final StorageChooser bCB;

            @Override  // com.codekidlabs.storagechooser.StorageChooser$OnMultipleSelectListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) {
            }
        };
    }

    private void Wwwwwwww(Activity activity0) {
    }

    private static Dialog Wwwwwwwww(Activity activity0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageChooser storageChooser0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Config config0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCancelListener storageChooser$OnCancelListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMultipleSelectListener storageChooser$OnMultipleSelectListener0) {
        StorageChooser.bCy = storageChooser$OnMultipleSelectListener0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSelectListener storageChooser$OnSelectListener0) {
    }

    private void init() {
    }

    public void show() {
    }
}

