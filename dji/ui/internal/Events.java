package dji.ui.internal;

import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.FocusMode;

public class Events {
    public static final class CameraHyperanalyticPanelControlEvent {
        private final int index;
        private final boolean mwc;

        public CameraHyperanalyticPanelControlEvent(boolean z, int v) {
        }

        public boolean dYu() {
        }

        public int getIndex() {
        }
    }

    public static final class CameraHyperanalyticTipControlEvent {
        private final int index;

        public CameraHyperanalyticTipControlEvent(int v) {
        }

        public int getIndex() {
        }
    }

    public static final class CameraMfDemarcateEvent {
        private final int index;
        private final boolean mwc;

        public CameraMfDemarcateEvent(boolean z, int v) {
            this.mwc = z;
            this.index = v;
        }

        public boolean dYv() {
        }

        public int getIndex() {
        }
    }

    public static final class CameraModeChangedEvent {
        private final int index;
        private final CameraMode mode;

        public CameraModeChangedEvent(int v, CameraMode settingsDefinitions$CameraMode0) {
        }

        public int getIndex() {
            return this.index;
        }

        public CameraMode getMode() {
        }

        @Override
        public String toString() {
        }
    }

    public static final class CameraModeChangingEvent {
        private final int keyIndex;
        private final boolean mwd;

        public CameraModeChangingEvent(int v, boolean z) {
        }

        public boolean dYw() {
        }

        public int getKeyIndex() {
        }
    }

    public static final class CameraResetEvent {
    }

    public static final class CameraSettingAdvancedPanelControlEvent {
        private final int index;
        private final boolean mwc;

        public CameraSettingAdvancedPanelControlEvent(boolean z, int v) {
        }

        public boolean dYu() {
        }

        public int getIndex() {
        }
    }

    public static final class CameraSettingExposurePanelControlEvent {
        private final int index;
        private final boolean mwc;

        public CameraSettingExposurePanelControlEvent(boolean z, int v) {
            this.mwc = z;
            this.index = v;
        }

        public boolean dYu() {
        }

        public int getIndex() {
        }
    }

    public static final class CameraSettingMenuControlEvent {
        private final boolean enable;
        private final int index;

        public CameraSettingMenuControlEvent(boolean z, int v) {
        }

        public int getIndex() {
        }

        public boolean isEnable() {
            return this.enable;
        }
    }

    public static final class CameraShootOrRecordStopEvent {
        private final int index;

        public CameraShootOrRecordStopEvent(int v) {
        }

        public int getIndex() {
        }
    }

    public static final class CloseCameraSettingPanelEvent {
        private final int keyIndex;

        public CloseCameraSettingPanelEvent(int v) {
        }

        public int getKeyIndex() {
        }
    }

    public static final class DualCameraSyncCaptureEvent {
        private final int index;
        private final boolean isRecording;
        private final CameraMode jFg;

        public DualCameraSyncCaptureEvent(int v, CameraMode settingsDefinitions$CameraMode0, boolean z) {
        }

        public CameraMode baj() {
        }

        public int getIndex() {
        }

        public boolean isRecording() {
        }

        @Override
        public String toString() {
        }
    }

    public static final class DualCameraSyncModeEvent {
        private final int index;
        private final boolean mwe;

        public DualCameraSyncModeEvent(int v, boolean z) {
        }

        public boolean dYx() {
        }

        public int getIndex() {
        }

        @Override
        public String toString() {
            return "DualCameraSyncModeEvent{index=" + this.index + ", videoMode=" + this.mwe + '}';
        }
    }

    public static final class EnableAFCEvent {
        private final boolean mwf;

        public EnableAFCEvent(boolean z) {
            this.mwf = z;
        }

        public boolean dYy() {
        }
    }

    public static final class FocusModeSetEvent {
        public final FocusMode focusMode;

        public FocusModeSetEvent(FocusMode settingsDefinitions$FocusMode0) {
        }
    }

    public static final class GridLineEvent {
        public static final int TYPE_NONE;
        public int keyIndex;
        public static final int mwg;
        public static final int mwh;
        public int mwi;

        public GridLineEvent(int v) {
            this.keyIndex = 0;
            this.mwi = v;
        }

        public GridLineEvent(int v, int v1) {
        }
    }

    public static final class LengthUnitEvent {
    }

    public static final class LonLatUnitEvent {
    }

    public static final class MenuButtonEnableEvent {
        private final boolean mwj;

        public MenuButtonEnableEvent(boolean z) {
            this.mwj = z;
        }

        public boolean dYz() {
        }
    }

    public static final class PanoramaModeEnterFailedEvent {
    }

    public static final class PreFlightCheckListControlEvent {
    }

    public static final class TempAlertEvent {
        private final boolean enable;
        private final float fSP;

        public TempAlertEvent(boolean z, float f) {
        }

        public float getThreshold() {
            return this.fSP;
        }

        public boolean isEnable() {
        }
    }

    public static final class TemperatureUnitChangedEvent {
    }

    public static final class ThermalCameraSceneSettingPanelEvent {
        private final int keyIndex;
        private final boolean mwc;

        public ThermalCameraSceneSettingPanelEvent(int v, boolean z) {
        }

        public boolean dYv() {
        }

        public int getKeyIndex() {
        }
    }

    public static final class ThermalCameraSceneSettingWidgetEvent {
        private final int keyIndex;
        private final boolean mwc;

        public ThermalCameraSceneSettingWidgetEvent(int v, boolean z) {
            this.keyIndex = v;
            this.mwc = z;
        }

        public boolean dYv() {
        }

        public int getKeyIndex() {
        }
    }

    public static final class WatermarkCustomPreviewWidgetEvent {
        private final int keyIndex;
        private final boolean mwc;

        public WatermarkCustomPreviewWidgetEvent(int v, boolean z) {
        }

        public boolean dYv() {
        }

        public int getKeyIndex() {
            return this.keyIndex;
        }
    }

    public static final class WatermarkWidgetEvent {
        private boolean mwc;

        public WatermarkWidgetEvent(boolean z) {
            this.mwc = z;
        }

        public boolean dYv() {
        }
    }

    public static final class XT2PIPModeValueChangedEvent {
    }

}

