package com.dji.frame.common;

import android.os.AsyncTask;
import com.dji.frame.interfaces.V_CallBack_Async;

public class V_AsyncTask extends AsyncTask {
    private V_CallBack_Async caS;

    public V_AsyncTask(V_CallBack_Async v_CallBack_Async0) {
        this.caS = v_CallBack_Async0;
    }

    @Override  // android.os.AsyncTask
    protected Object doInBackground(Object[] arr_object) {
    }

    @Override  // android.os.AsyncTask
    protected void onPostExecute(Object object0) {
    }

    @Override  // android.os.AsyncTask
    protected void onPreExecute() {
        super.onPreExecute();
    }
}

