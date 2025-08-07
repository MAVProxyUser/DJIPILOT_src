package dji.internal.diagnostics;

import dji.internal.DJIComponentIndexMapper.ComponentType;
import dji.internal.DJIComponentIndexMapper;
import dji.internal.util.Util;
import dji.midware.component.DJIComponentManager.CameraComponentType;
import dji.midware.component.DJIComponentManager;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.sdk.base.DJIDiagnostics.DJIDiagnosticsType;
import dji.sdk.base.DJIDiagnostics;
import java.util.ArrayList;
import java.util.List;

public class CameraDiagnosticsHandler extends DiagnosticsBaseHandler {
    private int cameraIndex;
    private boolean jtQ;
    private boolean jtR;
    private boolean jtS;
    private boolean jtT;
    private boolean jtU;
    private boolean jtV;
    private boolean jtW;
    private boolean jtX;
    private boolean jtY;
    private boolean jtZ;
    private boolean jua;
    private boolean jub;
    private boolean juc;
    private boolean jud;
    private boolean jue;
    private boolean juf;
    private boolean jug;
    private boolean juh;
    private boolean jui;
    private boolean juj;

    public CameraDiagnosticsHandler(DiagnosticsHandlerUpdateObserver diagnosticsHandlerUpdateObserver0) {
        super(diagnosticsHandlerUpdateObserver0);
        this.jtU = false;
        this.jtV = false;
        this.jtW = false;
        this.jtX = false;
        this.cameraIndex = 0;
    }

    public CameraDiagnosticsHandler(DiagnosticsHandlerUpdateObserver diagnosticsHandlerUpdateObserver0, int v) {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public List cZh() {
        int v = DJIComponentIndexMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, ComponentType.CAMERA);
        if(Util.getResouce() != null && DJIComponentManager.getInstance().Ir(v) != CameraComponentType.None) {
            if(this.cameraIndex == 2 && DJIComponentManager.getInstance().dmG() != CameraComponentType.XT2) {
                return null;
            }
            List list0 = new ArrayList();
            if(this.jtQ) {
                String s = Util.getString("dji_check_camera_upgrade_reason");
                String s1 = Util.getString("dji_check_camera_upgrade_solution");
                ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.CAMERA, DJIDiagnosticsError.CAMERA_UPGRADE_ERROR.value(), s, s1, this.cameraIndex));
            }
            if(this.jtR) {
                String s2 = Util.getString("dji_check_camera_sensor_reason");
                String s3 = Util.getString("dji_check_camera_sensor_solution");
                ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.CAMERA, DJIDiagnosticsError.CAMERA_SENSOR_ERROR.value(), s2, s3, this.cameraIndex));
            }
            if(this.jtS) {
                String s4 = Util.getString("dji_check_camera_over_heat_reason");
                String s5 = Util.getString("dji_check_camera_over_heat_solution");
                ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.CAMERA, DJIDiagnosticsError.CAMERA_OVER_HEAT.value(), s4, s5, this.cameraIndex));
            }
            if(this.jtT) {
                String s6 = Util.getString("dji_check_camera_encrypt_error_reason");
                String s7 = Util.getString("dji_check_camera_encrypt_error_solution");
                ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.CAMERA, DJIDiagnosticsError.CAMERA_ENCRYPTION_ERROR.value(), s6, s7, this.cameraIndex));
            }
            if(this.jtY) {
                String s8 = Util.getString("dji_check_camera_no_sd_card_reason");
                String s9 = Util.getString("dji_check_camera_no_sd_card_solution");
                ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.CAMERA, DJIDiagnosticsError.CAMERA_NO_SD_CARD.value(), s8, s9, this.cameraIndex));
            }
            if(this.jtZ) {
                String s10 = Util.getString("dji_check_camera_sd_card_error_reason");
                String s11 = Util.getString("dji_check_camera_sd_card_error_solution");
                ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.CAMERA, DJIDiagnosticsError.CAMERA_SD_CARD_ERROR.value(), s10, s11, this.cameraIndex));
            }
            if(this.jua) {
                String s12 = Util.getString("dji_check_camera_sd_card_no_space_reason");
                String s13 = Util.getString("dji_check_camera_sd_card_no_space_solution");
                ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.CAMERA, DJIDiagnosticsError.CAMERA_SD_CARD_NO_SPACE.value(), s12, s13, this.cameraIndex));
            }
            if(this.jub) {
                String s14 = Util.getString("dji_check_camera_sd_card_full_reason");
                String s15 = Util.getString("dji_check_camera_sd_card_full_solution");
                ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.CAMERA, DJIDiagnosticsError.CAMERA_SD_CARD_FULL.value(), s14, s15, this.cameraIndex));
            }
            if(this.juc) {
                String s16 = Util.getString("dji_check_camera_sd_card_read_only_reason");
                String s17 = Util.getString("dji_check_camera_sd_card_read_only_solution");
                ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.CAMERA, DJIDiagnosticsError.CAMERA_SD_CARD_READ_ONLY.value(), s16, s17, this.cameraIndex));
            }
            if(this.jud) {
                String s18 = Util.getString("dji_check_camera_sd_card_not_format_reason");
                String s19 = Util.getString("dji_check_camera_sd_card_not_format_solution");
                ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.CAMERA, DJIDiagnosticsError.CAMERA_SD_CARD_NOT_FORMATTED.value(), s18, s19, this.cameraIndex));
            }
            return list0;
        }
        return null;
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onCreate() {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onDestroy() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }
}

