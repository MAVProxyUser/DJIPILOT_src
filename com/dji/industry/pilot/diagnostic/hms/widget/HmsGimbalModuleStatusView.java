package com.dji.industry.pilot.diagnostic.hms.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.data.repository.PayloadRepository;
import com.dji.industry.pilot.diagnostic.hms.model.HMSDiagnostics;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.view.SingleChoiceDialog.OnDialogButtonClickListener;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.functions.Function;
import java.util.List;
import org.reactivestreams.Publisher;

public class HmsGimbalModuleStatusView extends AbstractHmsModuleStatusView {
    @interface PayloadType {
    }

    private int deb;
    AircraftRepository dev;
    private static final int dfb;
    private static final int dfc;
    private static final int dfd;
    private static final int dfe;
    private String dff;
    private String dfg;
    private boolean dfh;
    private boolean dfi;
    CameraRepository dfj;
    PayloadRepository dfk;
    private TextView dfl;
    private String dfm;
    private boolean dfn;
    private boolean dfo;

    public HmsGimbalModuleStatusView(Context context0) {
        this(context0, null);
    }

    public HmsGimbalModuleStatusView(Context context0, AttributeSet attributeSet0) {
    }

    public HmsGimbalModuleStatusView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private String Ccccccc(CameraIndex cameraIndex0) {
    }

    private Observable Cccccccc(CameraIndex cameraIndex0) {
    }

    private void Ccccccccc(CameraIndex cameraIndex0) {
    }

    private Single Cccccccccc(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.diagnostic.hms.widget.HmsGimbalModuleStatusView.1 implements Function {
            final int dfp;
            final HmsGimbalModuleStatusView dfq;
            int retryTime;

            com.dji.industry.pilot.diagnostic.hms.widget.HmsGimbalModuleStatusView.1(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0) {
            }

            public Publisher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Flowable)object0));
            }
        }

    }

    private void Illlllllllllllllllllll(Integer integer0) throws Exception {
    }

    private void Illllllllllllllllllllll(Integer integer0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
        this.dfi = boolean0.booleanValue();
        this.alW();
    }

    private void Kkkkkkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    public void QQOOOO(List list0) {
    }

    private static String Ssssssss(String s, String s1) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, String s) throws Exception {
        int v;
        if(!TextUtils.isEmpty(s)) {
            String[] arr_s = TextUtils.split(s, ",");
            if(arr_s.length != 0) {
                if(view0 != this.deT) {
                    v = CameraIndex.CAMERA_XT2.value();
                }
                else if(this.deQ != null) {
                    v = this.deQ.getComponentIndex();
                }
                else {
                    v = CameraIndex.UNKNOWN.value();
                }
                int[] arr_v = new int[arr_s.length];
                String[] arr_s1 = new String[arr_s.length];
                int v2 = 0;
                for(int v1 = 0; v1 < arr_s.length; ++v1) {
                    String[] arr_s2 = TextUtils.split(arr_s[v1], ":");
                    arr_v[v1] = Integer.parseInt(arr_s2[0]);
                    arr_s1[v1] = arr_s2[1];
                    if(v == arr_v[v1]) {
                        v2 = v1;
                    }
                }
                if(arr_s.length == 1) {
                    this.Ccccccccc(CameraIndex.find(arr_v[0]));
                    return;
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_s1, arr_v, v2);
            }
        }
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1, Boolean boolean2) throws Exception {
    }

    private Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Integer integer0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HMSDiagnostics hMSDiagnostics0) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0, CameraIndex cameraIndex0) {
        return observable0.zipWith(this.Cccccccc(cameraIndex0), -..Lambda.HmsGimbalModuleStatusView.qcYPfh-q1LiagtwjTjAhbpJWwwQ.INSTANCE);
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Boolean boolean0) throws Exception {
    }

    private Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Integer integer0) throws Exception {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Integer integer0, Integer integer1) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, CameraIndex cameraIndex0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s, int[] arr_v, int v) {

        class com.dji.industry.pilot.diagnostic.hms.widget.HmsGimbalModuleStatusView.2 implements OnDialogButtonClickListener {
            final HmsGimbalModuleStatusView dfq;
            final int[] dfr;

            com.dji.industry.pilot.diagnostic.hms.widget.HmsGimbalModuleStatusView.2(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, int[] arr_v) {
            }

            @Override  // com.dji.industry.pilot.view.SingleChoiceDialog$OnDialogButtonClickListener
            public void amk() {
            }

            @Override  // com.dji.industry.pilot.view.SingleChoiceDialog$OnDialogButtonClickListener
            public void lF(int v) {
                CameraIndex cameraIndex0 = CameraIndex.find(this.dfr[v]);
                HmsGimbalModuleStatusView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dfq, cameraIndex0);
            }
        }

    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected Observable alS() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected View alT() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected View alU() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected View alV() {
        return this.ami();
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected void amc() {
    }

    protected TextView amf() {
    }

    protected TextView ami() {
    }

    private void amj() {
    }

    private void gq(String s) throws Exception {
    }

    private void lB(int v) {
    }

    private void lC(int v) {
    }

    private float lD(int v) {
    }

    private int lE(int v) {
        if(!this.isConnected()) {
            return 0x7F080441;  // drawable:ic_hms_psdk
        }
        switch(v) {
            case 1: {
                return 0x7F08043B;  // drawable:ic_hms_camera
            }
            case 2: {
                return 0x7F080442;  // drawable:ic_hms_radar
            }
            default: {
                return 0x7F080441;  // drawable:ic_hms_psdk
            }
        }
    }

    public static String lambda$-jX65l9ENop7PzZFvoRlYbsgbMI(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, CameraIndex cameraIndex0, Integer integer0, Integer integer1) {
    }

    public static void lambda$2bJCCiL1XRy9NSf1pU7PbZ9ftRM(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, Boolean boolean0) {
    }

    public static void lambda$2w6Dm-SpmGOZGkpBn-Fx5p5tBc4(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, Boolean boolean0) {
    }

    public static void lambda$BcDRynRvuwYYiTXuYyQbry_aHy8(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, Boolean boolean0) {
    }

    public static void lambda$Ck6eTr5yRlcSvjv79CB3pjTbDQs(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, CameraIndex cameraIndex0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$DY-bBSRtGT3UksYGKA_hlrE0xyQ(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, Integer integer0) {
    }

    public static Integer lambda$IpZ9Dt8Fs961wOwhMKqp7Zi6VgQ(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, Boolean boolean0, Integer integer0) {
    }

    public static ObservableSource lambda$c1_pwcRY8vS3TXulYFtqJH4YZ8M(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, CameraIndex cameraIndex0, Boolean boolean0) {
    }

    public static Integer lambda$ffjiDskuyoG5Rc4PQdoN0jD_mcs(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, Boolean boolean0, Integer integer0) {
    }

    public static void lambda$k48_7iEdV30P81RujBe-Sva8EPQ(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, Integer integer0) {
    }

    public static void lambda$n2pLtErLdzvdQW-eBZQLqxghkAY(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, String s) {
        hmsGimbalModuleStatusView0.gq(s);
    }

    public static void lambda$qW93QTEsFE6x9JaKqipgxxQ02n8(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, CameraIndex cameraIndex0, SingleEmitter singleEmitter0) {
    }

    public static String lambda$qcYPfh-q1LiagtwjTjAhbpJWwwQ(String s, String s1) {
    }

    public static Boolean lambda$rekzYdmZVkRnJwBUgvt9ZI87DVU(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, Boolean boolean0, Boolean boolean1, Boolean boolean2) {
    }

    public static void lambda$x45gwqOjh9KkM9c5grIg641QWC8(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, View view0, String s) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected int ly(int v) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    public void onClick(View view0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected void onConnected() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected void onDisconnect() {
    }

    class com.dji.industry.pilot.diagnostic.hms.widget.HmsGimbalModuleStatusView.3 {
        static final int[] dfs;

        static {
        }
    }

}

