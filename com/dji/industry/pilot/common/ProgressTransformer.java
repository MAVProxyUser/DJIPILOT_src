package com.dji.industry.pilot.common;

import android.content.Context;
import android.content.DialogInterface;
import com.dji.industry.pilot.utils.Navigator;
import com.dji.industry.pilot.view.CommonLoadingDialog;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;

public class ProgressTransformer implements SingleTransformer {
    private CommonLoadingDialog cyf;
    private WeakReference cyg;
    private boolean cyh;

    public ProgressTransformer() {
        this(Navigator.getCurrentActivity());
    }

    public ProgressTransformer(Context context0) {
        this.cyh = false;
        if(context0 == null) {
            return;
        }
        this.cyf = new CommonLoadingDialog(context0);
        this.cyf.mm(null);
        this.cyf.setOnDismissListener(new -..Lambda.ProgressTransformer.xgiNB5R5dUTR21kbNNnTwIcO0l4(this));
    }

    private void UL() throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) throws Exception {
    }

    @Override  // io.reactivex.SingleTransformer
    public SingleSource apply(Single single0) {
    }

    public static void lambda$0kppPcvCzuQBmUFk6EA1ZC_KqnI(ProgressTransformer progressTransformer0, Disposable disposable0) {
        progressTransformer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    public static void lambda$s9xNmHDy3t4b0t8Lzh7T5DDozvI(ProgressTransformer progressTransformer0) {
    }

    public static void lambda$xgiNB5R5dUTR21kbNNnTwIcO0l4(ProgressTransformer progressTransformer0, DialogInterface dialogInterface0) {
    }
}

