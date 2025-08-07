package dji.assets.obbdownloader.copy;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.AsyncTask;
import dji.assets.obbdownloader.ObbInfo;
import dji.assets.obbdownloader.common.XAPKFile;
import java.io.File;
import java.io.IOException;

public class ObbCopyHelper {
    class CopyProgressDialog extends ProgressDialog {
        final ObbCopyHelper iSN;

        public CopyProgressDialog(ObbCopyHelper obbCopyHelper0, Context context0) {
        }
    }

    class CopyTask extends AsyncTask {
        final ObbCopyHelper iSN;
        private XAPKFile[] iSO;
        private String iSP;

        public CopyTask(XAPKFile[] arr_xAPKFile, String s) {
            this.iSO = arr_xAPKFile;
            this.iSP = s;
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s) throws IOException {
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
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean)object0));
        }
    }

    private ObbCopyListener iSK;
    private CopyProgressDialog iSL;
    private XAPKFile[] iSM;
    private Context mContext;

    public ObbCopyHelper(Context context0, ObbInfo obbInfo0) {
    }

    static ObbCopyListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObbCopyHelper obbCopyHelper0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ObbCopyListener obbCopyListener0) {
    }

    static CopyProgressDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObbCopyHelper obbCopyHelper0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ObbCopyListener obbCopyListener0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObbCopyHelper obbCopyHelper0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XAPKFile[] arr_xAPKFile, String s, ObbCopyListener obbCopyListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ObbCopyListener obbCopyListener0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iSM, s, obbCopyListener0);
    }
}

