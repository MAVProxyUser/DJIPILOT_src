package com.dji.industry.pilot.data.model;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.JavascriptInterface;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.ToastBox;

public class BaseJsModel {
    protected Context mContext;

    public BaseJsModel(Context context0) {
        this.mContext = context0;
    }

    public void onDestroy() {
    }

    @JavascriptInterface
    public void openWebUrl(String s) {
        try {
            Intent intent0 = new Intent("android.intent.action.VIEW", Uri.parse(s));
            this.mContext.startActivity(intent0);
        }
        catch(Exception exception0) {
            LogUtil.e("BaseJsModel", "openWebUrl error:" + exception0.getMessage());
        }
    }

    @JavascriptInterface
    public void showSimpleDialog(String s, String s1, String s2, String s3, boolean z) {
    }

    @JavascriptInterface
    public void showToast(String s) {
        ToastBox.showToast(s);
    }
}

