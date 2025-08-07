package com.codekidlabs.storagechooser.fragments;

import android.app.Dialog;
import android.app.DialogFragment;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Animatable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView.OnItemLongClickListener;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import at.markushi.ui.CircleButton;
import com.codekidlabs.storagechooser.Content;
import com.codekidlabs.storagechooser.R.anim;
import com.codekidlabs.storagechooser.R.drawable;
import com.codekidlabs.storagechooser.R.layout;
import com.codekidlabs.storagechooser.R.style;
import com.codekidlabs.storagechooser.StorageChooser;
import com.codekidlabs.storagechooser.adapters.SecondaryChooserAdapter;
import com.codekidlabs.storagechooser.models.Config;
import com.codekidlabs.storagechooser.utils.FileUtil;
import com.codekidlabs.storagechooser.utils.ResourceUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SecondaryChooserFragment extends DialogFragment {
    class FileFilterTask extends AsyncTask {
        private Config bDS;
        final SecondaryChooserFragment bEB;
        private boolean bEC;
        private File[] bED;

        FileFilterTask(SecondaryChooserFragment secondaryChooserFragment0, Config config0, boolean z) {
        }

        protected Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Void[] arr_void) {
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) {
        }

        @Override  // android.os.AsyncTask
        protected Object doInBackground(Object[] arr_object) {
        }

        @Override  // android.os.AsyncTask
        protected void onPostExecute(Object object0) {
        }

        @Override  // android.os.AsyncTask
        protected void onPreExecute() {
        }
    }

    private final String TAG;
    private View aNY;
    private List bDP;
    private FileUtil bDR;
    private Config bDS;
    private static final String bDV;
    private static final String bDW;
    private static final int bDX;
    private static final int bDY;
    private static boolean bDZ;
    private int[] bDk;
    private Content bDy;
    private AdapterView.OnItemClickListener bEA;
    private static String bEa;
    private static String bEb;
    private View bEc;
    private TextView bEd;
    private ImageButton bEe;
    private Button bEf;
    private Button bEg;
    private ImageView bEh;
    private EditText bEi;
    private CircleButton bEj;
    private RelativeLayout bEk;
    private ProgressBar bEl;
    private String bEm;
    private SecondaryChooserAdapter bEn;
    private ResourceUtil bEo;
    private ArrayList bEp;
    private View.OnClickListener bEq;
    private View.OnClickListener bEr;
    private View.OnClickListener bEs;
    private boolean bEt;
    private boolean bEu;
    private View.OnClickListener bEv;
    private AdapterView.OnItemClickListener bEw;
    private AdapterView.OnItemLongClickListener bEx;
    private View.OnClickListener bEy;
    private View.OnClickListener bEz;
    private boolean isOpen;
    private ListView listView;
    private ViewGroup mContainer;
    private Context mContext;
    private Handler mHandler;

    static {
    }

    static boolean Cccccc(boolean z) {
    }

    public void EA() {
    }

    private void EB() {

        class com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.10 implements Runnable {
            final SecondaryChooserFragment bEB;

            com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.10(SecondaryChooserFragment secondaryChooserFragment0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void EC() {
    }

    private void ED() {
    }

    private void EE() {
    }

    private void EF() {
    }

    private void EG() {
        SecondaryChooserFragment.bDZ = false;
        this.listView.setOnItemClickListener(this.bEw);
        this.bEp.clear();
        this.bEn.bDm.clear();
        this.EL();
        this.listView.setOnItemLongClickListener(this.bEx);
    }

    public void EH() {
    }

    public void EI() {
    }

    private void EJ() {
    }

    private void EK() {
    }

    private void EL() {
    }

    private boolean EM() {
    }

    private void Ex() {
    }

    private void Ey() {
        Animation animation0 = AnimationUtils.loadAnimation(this.mContext, anim.anim_close_folder_view);
        this.bEk.startAnimation(animation0);
        this.bEk.setVisibility(4);
        this.bEh.setImageDrawable(ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, drawable.drawable_close_to_plus));
        ((Animatable)this.bEh.getDrawable()).start();
        this.bEh.setOnClickListener(this.bEs);
        SecondaryChooserAdapter.bDl = true;
        this.bEc.startAnimation(animation0);
        this.bEc.setVisibility(4);
    }

    private boolean Ez() {
    }

    private void I(String s) {
        List list0 = this.bDP;
        if(list0 == null) {
            this.bDP = new ArrayList();
        }
        else {
            list0.clear();
        }
        this.bDR = new FileUtil();
        SecondaryChooserFragment.bEa = "" + s;
        if(this.bEn != null && this.bEn.Ev() != null) {
            this.bEn.D("");
        }
        SecondaryChooserFragment.bEb = "";
        if(!this.bEu) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bDR.Y(""));
            this.EI();
            this.EH();
        }
        else if(this.bDS.Ff()) {
            new FileFilterTask(this, this.bDS, true).execute(new Void[0]);
        }
        else if(this.bDS.Fd() == null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bDR.Z(""));
            this.EI();
            this.EH();
        }
        else {
            new FileFilterTask(this, this.bDS, false).execute(new Void[0]);
        }
        this.EJ();
    }

    private void J(String s) {

        class com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.12 implements Comparator {
            final SecondaryChooserFragment bEB;

            com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.12(SecondaryChooserFragment secondaryChooserFragment0) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }

            public int compare(String s, String s1) {
            }
        }

    }

    // String Decryptor: 1 succeeded, 0 failed
    private int K(String s) {
    }

    static ProgressBar Wwwwwwwwwwwwwwwwwwwww(SecondaryChooserFragment secondaryChooserFragment0) {
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwww(SecondaryChooserFragment secondaryChooserFragment0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwww(SecondaryChooserFragment secondaryChooserFragment0) {
        secondaryChooserFragment0.EB();
    }

    static ListView Wwwwwwwwwwwwwwwwwwwwwwwww(SecondaryChooserFragment secondaryChooserFragment0) {
    }

    static AdapterView.OnItemClickListener Wwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryChooserFragment secondaryChooserFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, View view0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryChooserFragment secondaryChooserFragment0) {
    }

    static EditText Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryChooserFragment secondaryChooserFragment0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryChooserFragment secondaryChooserFragment0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryChooserFragment secondaryChooserFragment0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryChooserFragment secondaryChooserFragment0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, String s, long v1) {
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutInflater layoutInflater0, ViewGroup viewGroup0) {
        this.bDS = StorageChooser.bCv;
        this.bDk = this.bDS.Eu();
        this.mHandler = new Handler();
        this.bDy = this.bDS.Fc() == null ? new Content() : this.bDS.Fc();
        LayoutInflater layoutInflater1 = layoutInflater0.cloneInContext(new ContextThemeWrapper(this.getActivity(), style.DialogTheme));
        this.mContext = this.getActivity().getApplicationContext();
        this.bEo = new ResourceUtil(this.mContext);
        this.aNY = layoutInflater1.inflate(layout.custom_storage_list, viewGroup0, false);
        boolean z = this.bDS.EO();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, this.aNY, z);
        this.EC();
        this.EF();
        this.ED();
        return this.aNY;
    }

    static Config Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryChooserFragment secondaryChooserFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, View view0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryChooserFragment secondaryChooserFragment0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File[] arr_file) {
        if(arr_file != null) {
            for(int v = 0; v < arr_file.length; ++v) {
                File file0 = arr_file[v];
                if(this.bDS.EX()) {
                    this.bDP.add(file0.getName());
                }
                else if(!file0.getName().startsWith(".")) {
                    this.bDP.add(file0.getName());
                }
            }
            Collections.sort(this.bDP, new Comparator() {
                final SecondaryChooserFragment bEB;

                {
                    SecondaryChooserFragment.this = secondaryChooserFragment0;
                    super();
                }

                @Override
                public int compare(Object object0, Object object1) {
                }

                public int compare(String s, String s1) {
                    return s.compareToIgnoreCase(s1);
                }
            });
            return;
        }
        this.bDP.clear();
    }

    // String Decryptor: 1 succeeded, 0 failed
    static String access$100() {
    }

    private void dismissDialog(int v) {
        switch(v) {
            case 0: {
                StorageChooser.bCz = "";
                try {
                    this.dismiss();
                }
                catch(Exception unused_ex) {
                }
                return;
            }
            case 1: {
                break;
            }
            default: {
                return;
            }
        }
        ChooserDialogFragment chooserDialogFragment0 = new ChooserDialogFragment();
        try {
            chooserDialogFragment0.show(this.bDS.getFragmentManager(), "storagechooser_dialog");
            return;
        }
        catch(Exception unused_ex) {
        }
    }

    private void er(int v) {
    }

    @Override  // android.app.DialogFragment
    public void onCancel(DialogInterface dialogInterface0) {
    }

    @Override  // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle0) {
    }

    @Override  // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // android.app.DialogFragment
    public void onDismiss(DialogInterface dialogInterface0) {
    }

    class com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.1 implements View.OnClickListener {
        final SecondaryChooserFragment bEB;

        com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.1(SecondaryChooserFragment secondaryChooserFragment0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }
    }


    class com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.2 implements View.OnClickListener {
        final SecondaryChooserFragment bEB;

        com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.2(SecondaryChooserFragment secondaryChooserFragment0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }
    }


    class com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.3 implements View.OnClickListener {
        final SecondaryChooserFragment bEB;

        com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.3(SecondaryChooserFragment secondaryChooserFragment0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
            SecondaryChooserFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bEB);
        }
    }


    class com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.4 implements View.OnClickListener {
        final SecondaryChooserFragment bEB;

        com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.4(SecondaryChooserFragment secondaryChooserFragment0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
            if(SecondaryChooserFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bEB)) {
                if(FileUtil.Kkkkkkkkkkkkkkkkkkk(SecondaryChooserFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bEB).getText().toString().trim(), SecondaryChooserFragment.access$100())) {
                    Toast.makeText(SecondaryChooserFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bEB), this.bEB.bDy.Ed(), 0).show();
                    this.bEB.J(SecondaryChooserFragment.access$100());
                    this.bEB.EA();
                    SecondaryChooserFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bEB);
                    return;
                }
                Toast.makeText(SecondaryChooserFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bEB), this.bEB.bDy.Ee(), 0).show();
            }
        }
    }


    class com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.5 implements AdapterView.OnItemClickListener {
        final SecondaryChooserFragment bEB;

        com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.5(SecondaryChooserFragment secondaryChooserFragment0) {
        }

        @Override  // android.widget.AdapterView$OnItemClickListener
        public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        }
    }


    class com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.6 implements AdapterView.OnItemLongClickListener {
        final SecondaryChooserFragment bEB;

        com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.6() {
            SecondaryChooserFragment.this = secondaryChooserFragment0;
            super();
        }

        @Override  // android.widget.AdapterView$OnItemLongClickListener
        public boolean onItemLongClick(AdapterView adapterView0, View view0, int v, long v1) {
        }
    }


    class com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.7 implements View.OnClickListener {
        final SecondaryChooserFragment bEB;

        com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.7(SecondaryChooserFragment secondaryChooserFragment0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }
    }


    class com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.8 implements View.OnClickListener {
        final SecondaryChooserFragment bEB;

        com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.8(SecondaryChooserFragment secondaryChooserFragment0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }
    }


    class com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.9 implements AdapterView.OnItemClickListener {
        final SecondaryChooserFragment bEB;

        com.codekidlabs.storagechooser.fragments.SecondaryChooserFragment.9() {
            SecondaryChooserFragment.this = secondaryChooserFragment0;
            super();
        }

        @Override  // android.widget.AdapterView$OnItemClickListener
        public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
            if(!FileUtil.X(("/" + ((String)SecondaryChooserFragment.this.bDP.get(v))))) {
                SecondaryChooserFragment.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(v, view0);
                return;
            }
            SecondaryChooserFragment.this.EG();
            SecondaryChooserFragment.this.I("/" + ((String)SecondaryChooserFragment.this.bDP.get(v)));
        }
    }

}

