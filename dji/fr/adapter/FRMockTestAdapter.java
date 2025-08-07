package dji.fr.adapter;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Message;
import dji.fr.logic.FRBaseAdapter;
import dji.fr.utils.StaticHandler.StaticHoler;
import dji.fr.utils.StaticHandler;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushHome;

public class FRMockTestAdapter extends FRBaseAdapter implements Handler.Callback, StaticHoler {
    private static final byte[] jdg;
    private static final byte[] jdh;
    private static final byte[] jdi;
    private static final byte[] jdj;
    private static final int jdk;
    private static final int jdl;
    private StaticHandler mHandler;

    static {
    }

    public FRMockTestAdapter(Context context0) {
        super(context0);
        this.init();
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSR() {
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSS() {
    }

    private void cTg() {
    }

    private void cTh() {
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
    }

    private void init() {
    }

    @Override  // dji.fr.utils.StaticHandler$StaticHoler
    public boolean isFinished() {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushHome dataOsdGetPushHome0) {
    }
}

