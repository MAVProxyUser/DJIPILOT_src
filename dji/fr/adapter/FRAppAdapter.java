package dji.fr.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler.Callback;
import android.os.Message;
import com.dji.mapkit.core.models.DJILatLng;
import dji.fr.logic.FRBaseAdapter;
import dji.fr.model.FRObject.AppBehavior;
import dji.fr.model.FRObject.CameraBehaviorEvent;
import dji.fr.model.PopViewItem.ErrorModel;
import dji.fr.utils.StaticHandler.StaticHoler;
import dji.fr.utils.StaticHandler;
import dji.midware.data.model.P3.DataAppOperation;
import dji.midware.data.model.P3.DataFlycJoystick;
import dji.midware.data.model.P3.DataFlycSetJoyStickParams;

public class FRAppAdapter extends FRBaseAdapter implements Handler.Callback, StaticHoler {
    private static final int jcN;
    private DJILatLng jcO;
    private StaticHandler mHandler;

    public FRAppAdapter(Context context0) {
    }

    public void Illllllllllllllllllll(DJILatLng dJILatLng0) {
    }

    private void Illllllllllllllllllllllllll(Bitmap bitmap0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ErrorModel popViewItem$ErrorModel0) {
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSR() {
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSS() {
    }

    private int cST() {
    }

    private void cSU() {
    }

    private void cSV() {
    }

    private void cSW() {
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
    }

    @Override  // dji.fr.utils.StaticHandler$StaticHoler
    public boolean isFinished() {
    }

    public void onEvent3BackgroundThread(AppBehavior fRObject$AppBehavior0) {
    }

    public void onEvent3BackgroundThread(CameraBehaviorEvent fRObject$CameraBehaviorEvent0) {
    }

    public void onEvent3BackgroundThread(DataAppOperation dataAppOperation0) {
    }

    public void onEvent3BackgroundThread(DataFlycJoystick dataFlycJoystick0) {
    }

    public void onEvent3BackgroundThread(DataFlycSetJoyStickParams dataFlycSetJoyStickParams0) {
    }

    private void updateAppRecordVideoButtonPressed(int v, int v1) {
    }

    private void updateAppShootPhotoButtonPressed(int v) {
    }

    public void updateAppVisionWarning(String s) {
    }

    class dji.fr.adapter.FRAppAdapter.1 {
        static final int[] jcP;
        static final int[] jcQ;
        static final int[] jcR;
        static final int[] jcS;

        static {
        }
    }

}

