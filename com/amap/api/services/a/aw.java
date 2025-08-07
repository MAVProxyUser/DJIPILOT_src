package com.amap.api.services.a;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.help.Inputtips.InputtipsListener;
import com.amap.api.services.help.InputtipsQuery;
import com.amap.api.services.interfaces.IInputtipsSearch;
import java.util.ArrayList;

public class aw implements IInputtipsSearch {
    private Context a;
    private InputtipsListener b;
    private Handler c;
    private InputtipsQuery d;

    public aw(Context context0, InputtipsListener inputtips$InputtipsListener0) {
    }

    public aw(Context context0, InputtipsQuery inputtipsQuery0) {
        this.a = context0.getApplicationContext();
        this.d = inputtipsQuery0;
        this.c = t.a();
    }

    static InputtipsListener a(aw aw0) {
    }

    static ArrayList a(aw aw0, InputtipsQuery inputtipsQuery0) throws AMapException {
        return aw0.a(inputtipsQuery0);
    }

    private ArrayList a(InputtipsQuery inputtipsQuery0) throws AMapException {
    }

    static InputtipsQuery b(aw aw0) {
    }

    static Handler c(aw aw0) {
    }

    @Override  // com.amap.api.services.interfaces.IInputtipsSearch
    public InputtipsQuery getQuery() {
    }

    @Override  // com.amap.api.services.interfaces.IInputtipsSearch
    public ArrayList requestInputtips() throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IInputtipsSearch
    public void requestInputtips(String s, String s1) throws AMapException {
        this.requestInputtips(s, s1, null);
    }

    @Override  // com.amap.api.services.interfaces.IInputtipsSearch
    public void requestInputtips(String s, String s1, String s2) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IInputtipsSearch
    public void requestInputtipsAsyn() {

        class com.amap.api.services.a.aw.1 implements Runnable {
            final aw a;

            com.amap.api.services.a.aw.1(aw aw0) {
            }

            @Override
            public void run() {
                Message message0 = t.a().obtainMessage();
                message0.obj = aw.a(this.a);
                message0.arg1 = 5;
                try {
                    Bundle bundle0 = new Bundle();
                    bundle0.putParcelableArrayList("result", aw.a(this.a, aw.b(this.a)));
                    message0.setData(bundle0);
                    message0.what = 1000;
                }
                catch(AMapException aMapException0) {
                    try {
                        message0.what = aMapException0.getErrorCode();
                    }
                    catch(Throwable throwable0) {
                        aw.c(this.a).sendMessage(message0);
                        throw throwable0;
                    }
                }
                catch(Throwable throwable0) {
                    aw.c(this.a).sendMessage(message0);
                    throw throwable0;
                }
                aw.c(this.a).sendMessage(message0);
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IInputtipsSearch
    public void setInputtipsListener(InputtipsListener inputtips$InputtipsListener0) {
    }

    @Override  // com.amap.api.services.interfaces.IInputtipsSearch
    public void setQuery(InputtipsQuery inputtipsQuery0) {
    }
}

