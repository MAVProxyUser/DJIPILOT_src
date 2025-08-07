package com.dji.active.wm100.controller;

import android.app.Activity;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface;
import com.dji.active.model.QRCodeBaseModel;
import com.dji.active.qr.ICaptureView;
import com.dji.active.wm100.IHandleCaptureResult;
import com.dji.active.wm100.IScanQRViewContainer;
import com.dji.service.areacode.AreaCodeStrategy;
import com.dji.service.areacode.DJIAreaCodeManger.DJIAreaCodeCallback;

public class WM100SnManager implements IHandleCaptureResult {
    QRCodeBaseModel bPx;
    public IScanQRViewContainer bPy;
    private ICaptureView bPz;
    Activity mActivity;

    private void Hi() {

        class com.dji.active.wm100.controller.WM100SnManager.4 implements GetSnListener {
            final WM100SnManager bPA;

            com.dji.active.wm100.controller.WM100SnManager.4(WM100SnManager wM100SnManager0) {
            }

            @Override  // com.dji.active.wm100.controller.ScanQRActiveWebController$GetSnListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ScanQRActiveFailType scanQRActiveWebController$ScanQRActiveFailType0) {
            }

            @Override  // com.dji.active.wm100.controller.ScanQRActiveWebController$GetSnListener
            public void onSuccess(String s) {
            }
        }

    }

    private void Jx() {

        class com.dji.active.wm100.controller.WM100SnManager.2 implements DialogInterface.OnDismissListener {
            final WM100SnManager bPA;

            com.dji.active.wm100.controller.WM100SnManager.2(WM100SnManager wM100SnManager0) {
            }

            @Override  // android.content.DialogInterface$OnDismissListener
            public void onDismiss(DialogInterface dialogInterface0) {
                WM100SnManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bPA).Id();
            }
        }

    }

    private void Jy() {
    }

    public String Jz() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM100SnManager wM100SnManager0) {
    }

    static ICaptureView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM100SnManager wM100SnManager0) {
        return wM100SnManager0.bPz;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM100SnManager wM100SnManager0) {
        wM100SnManager0.Jx();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM100SnManager wM100SnManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM100SnManager wM100SnManager0, int v) {
    }

    @Override  // com.dji.active.wm100.IHandleCaptureResult
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QRCodeBaseModel qRCodeBaseModel0, Activity activity0, ICaptureView iCaptureView0) {

        class com.dji.active.wm100.controller.WM100SnManager.1 implements DJIAreaCodeCallback {
            final WM100SnManager bPA;

            com.dji.active.wm100.controller.WM100SnManager.1(WM100SnManager wM100SnManager0) {
            }

            @Override  // com.dji.service.areacode.DJIAreaCodeManger$DJIAreaCodeCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AreaCodeStrategy areaCodeStrategy0) {

                class com.dji.active.wm100.controller.WM100SnManager.1.1 implements Runnable {
                    final com.dji.active.wm100.controller.WM100SnManager.1 bPB;

                    com.dji.active.wm100.controller.WM100SnManager.1.1(com.dji.active.wm100.controller.WM100SnManager.1 wM100SnManager$10) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.dji.service.areacode.DJIAreaCodeManger$DJIAreaCodeCallback
            public void onFailure(int v) {
                this.bPA.log("get cc failure");
                this.bPA.mActivity.runOnUiThread(new Runnable() {
                    final com.dji.active.wm100.controller.WM100SnManager.1 bPB;

                    @Override
                    public void run() {
                    }
                });
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IScanQRViewContainer iScanQRViewContainer0) {
    }

    private void eO(int v) {

        class com.dji.active.wm100.controller.WM100SnManager.3 implements DialogInterface.OnDismissListener {
            final WM100SnManager bPA;

            com.dji.active.wm100.controller.WM100SnManager.3(WM100SnManager wM100SnManager0) {
            }

            @Override  // android.content.DialogInterface$OnDismissListener
            public void onDismiss(DialogInterface dialogInterface0) {
            }
        }

    }

    public String getSn() {
    }

    private void log(String s) {
    }

    public void setSn(String s) {
    }
}

