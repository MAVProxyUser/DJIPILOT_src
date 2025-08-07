package com.amap.api.services.help;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IInputtipsSearch;
import java.util.List;

public final class Inputtips {
    public interface InputtipsListener {
        void onGetInputtips(List arg1, int arg2);
    }

    private IInputtipsSearch a;

    public Inputtips(Context context0, InputtipsListener inputtips$InputtipsListener0) {
    }

    public Inputtips(Context context0, InputtipsQuery inputtipsQuery0) {
    }

    public InputtipsQuery getQuery() {
    }

    public List requestInputtips() throws AMapException {
        IInputtipsSearch iInputtipsSearch0 = this.a;
        return iInputtipsSearch0 != null ? iInputtipsSearch0.requestInputtips() : null;
    }

    public void requestInputtips(String s, String s1) throws AMapException {
    }

    public void requestInputtips(String s, String s1, String s2) throws AMapException {
    }

    public void requestInputtipsAsyn() {
    }

    public void setInputtipsListener(InputtipsListener inputtips$InputtipsListener0) {
        IInputtipsSearch iInputtipsSearch0 = this.a;
        if(iInputtipsSearch0 != null) {
            iInputtipsSearch0.setInputtipsListener(inputtips$InputtipsListener0);
        }
    }

    public void setQuery(InputtipsQuery inputtipsQuery0) {
        IInputtipsSearch iInputtipsSearch0 = this.a;
        if(iInputtipsSearch0 != null) {
            iInputtipsSearch0.setQuery(inputtipsQuery0);
        }
    }
}

