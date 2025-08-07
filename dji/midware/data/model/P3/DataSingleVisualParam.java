package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.liveview.DataStreamSource;
import dji.midware.util.BytesUtil;

public class DataSingleVisualParam extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DrawHeading extends Enum {
        private static final DrawHeading[] $VALUES;
        public static final enum DrawHeading FORWARD;
        public static final enum DrawHeading FREE;
        public static final enum DrawHeading OTHER;
        private final int data;
        private static volatile DrawHeading[] sValues;

        static {
        }

        private DrawHeading(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DrawHeading find(int v) {
        }

        public int value() {
        }

        public static DrawHeading valueOf(String s) {
            return (DrawHeading)Enum.valueOf(DrawHeading.class, s);
        }

        public static DrawHeading[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DrawMode extends Enum {
        private static final DrawMode[] $VALUES;
        public static final enum DrawMode AUTO;
        public static final enum DrawMode MANUAL;
        public static final enum DrawMode OTHER;
        private final int data;

        static {
            DrawMode.AUTO = new DrawMode("AUTO", 0, 4);
            DrawMode.MANUAL = new DrawMode("MANUAL", 1, 5);
            DrawMode.OTHER = new DrawMode("OTHER", 2, 100);
            DrawMode.$VALUES = new DrawMode[]{DrawMode.AUTO, DrawMode.MANUAL, DrawMode.OTHER};
        }

        private DrawMode(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static DrawMode find(int v) {
            DrawMode dataSingleVisualParam$DrawMode0 = DrawMode.AUTO;
            DrawMode[] arr_dataSingleVisualParam$DrawMode = DrawMode.values();
            for(int v1 = 0; v1 < arr_dataSingleVisualParam$DrawMode.length; ++v1) {
                DrawMode dataSingleVisualParam$DrawMode1 = arr_dataSingleVisualParam$DrawMode[v1];
                if(dataSingleVisualParam$DrawMode1._equals(v)) {
                    return dataSingleVisualParam$DrawMode1;
                }
            }
            return dataSingleVisualParam$DrawMode0;
        }

        public int value() {
        }

        public static DrawMode valueOf(String s) {
        }

        public static DrawMode[] values() {
            return (DrawMode[])DrawMode.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ParamCmdId extends Enum {
        private static final ParamCmdId[] $VALUES;
        public static final enum ParamCmdId DRAW_HEADING;
        public static final enum ParamCmdId DRAW_MODE;
        public static final enum ParamCmdId DRAW_SPEED;
        public static final enum ParamCmdId DYNAMIC_HOME;
        public static final enum ParamCmdId FLY_PARALLEL_GO;
        public static final enum ParamCmdId FLY_RC_GIMBAL_CTRL;
        public static final enum ParamCmdId FLY_USER_SPEED;
        public static final enum ParamCmdId FLY_YAW_RESPONE;
        public static final enum ParamCmdId HIGH_SPEED_ENABLED;
        public static final enum ParamCmdId HOMING_MONO_SENSE_ON;
        public static final enum ParamCmdId LOG_ENABLE;
        public static final enum ParamCmdId MULTI_QUICK_SHOT;
        public static final enum ParamCmdId MULTI_TRACKING;
        public static final enum ParamCmdId OMNI_AVOIDANCE_SWITCH;
        public static final enum ParamCmdId OTHER;
        public static final enum ParamCmdId PALM_CONTROL_AWAY;
        public static final enum ParamCmdId PALM_CONTROL_MODE;
        public static final enum ParamCmdId PANORAMA_SAVE_ORG;
        public static final enum ParamCmdId POI_ENABLED;
        public static final enum ParamCmdId QUICK_MOVIE_CIRCLE_NUMBER;
        public static final enum ParamCmdId QUICK_MOVIE_DRONIE_MAXIMUM_DISTANCE;
        public static final enum ParamCmdId QUICK_MOVIE_HELIX_MAXIMUM_DISTANCE;
        public static final enum ParamCmdId QUICK_MOVIE_ROCKET_MAXIMUM_DISTANCE;
        public static final enum ParamCmdId SMART_TRACK_CAMERA;
        public static final enum ParamCmdId SMART_TRACK_CIRCLE_RADIUS;
        public static final enum ParamCmdId SMART_TRACK_PAYLOAD_CONTROL;
        public static final enum ParamCmdId SMART_TRACK_TRACKING_VIDEO_STREAM_UUID;
        public static final enum ParamCmdId TAPFLY_ENTER_EXIT_SET;
        public static final enum ParamCmdId TIMELAPSE;
        public static final enum ParamCmdId TIME_LAPSE_MAX_SPEED;
        public static final enum ParamCmdId TIME_LAPSE_MIN_SPEED;
        public static final enum ParamCmdId TIME_LAPSE_SPEED;
        public static final enum ParamCmdId TRACK_ASS;
        public static final enum ParamCmdId TRACK_AUTO_FOCUS;
        public static final enum ParamCmdId TRACK_BACKWARD;
        public static final enum ParamCmdId TRACK_CIRCLE_X;
        public static final enum ParamCmdId TRACK_CIRCLE_Y;
        public static final enum ParamCmdId TRACK_CIRCLE_Z;
        public static final enum ParamCmdId TRACK_FOLLOW_GAIN;
        public static final enum ParamCmdId TRACK_GPS;
        public static final enum ParamCmdId TRACK_INTELLIGENT;
        public static final enum ParamCmdId TRACK_MAXIMUM_SPEED;
        public static final enum ParamCmdId TRACK_MODE;
        public static final enum ParamCmdId TRACK_PROFILE_HEAD;
        public static final enum ParamCmdId TRACK_TERRAIN_FOLLOW;
        private int data;
        private static volatile ParamCmdId[] paramCmdIds;

        static {
        }

        private ParamCmdId(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static ParamCmdId find(int v) {
            ParamCmdId dataSingleVisualParam$ParamCmdId0 = ParamCmdId.OTHER;
            if(ParamCmdId.paramCmdIds == null) {
                ParamCmdId.paramCmdIds = ParamCmdId.values();
            }
            for(int v1 = 0; v1 < ParamCmdId.paramCmdIds.length; ++v1) {
                if(ParamCmdId.paramCmdIds[v1]._equals(v)) {
                    return ParamCmdId.paramCmdIds[v1];
                }
            }
            return dataSingleVisualParam$ParamCmdId0;
        }

        public int value() {
        }

        public static ParamCmdId valueOf(String s) {
        }

        public static ParamCmdId[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TrackHeading extends Enum {
        private static final TrackHeading[] $VALUES;
        public static final enum TrackHeading FOLLOW;
        public static final enum TrackHeading FORWARD;
        public static final enum TrackHeading OTHER;
        private final int data;

        static {
        }

        private TrackHeading(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static TrackHeading find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static TrackHeading valueOf(String s) {
        }

        public static TrackHeading[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TrackingMode extends Enum {
        private static final TrackingMode[] $VALUES;
        public static final enum TrackingMode CIRCLE;
        public static final enum TrackingMode FIXED_ANGLE;
        public static final enum TrackingMode HEADLESS_FOLLOW;
        public static final enum TrackingMode HEAD_LOCK;
        public static final enum TrackingMode OTHER;
        public static final enum TrackingMode PARALLEL_FOLLOW;
        public static final enum TrackingMode QUICK_MOVIE;
        public static final enum TrackingMode SMART_TRACK_CIRCLE;
        public static final enum TrackingMode SMART_TRACK_FREE;
        public static final enum TrackingMode SMART_TRACK_FREE_LOCK_YAW;
        public static final enum TrackingMode SPOTLIGHT;
        public static final enum TrackingMode WATCH_TARGET;
        public static final enum TrackingMode WAYPOINT;
        private int data;
        private static volatile TrackingMode[] sValues;

        static {
        }

        private TrackingMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TrackingMode find(int v) {
        }

        public int value() {
        }

        public static TrackingMode valueOf(String s) {
        }

        public static TrackingMode[] values() {
        }
    }

    private boolean bGet;
    private float mBackWard;
    private float mCircleY;
    private byte[] mCustomData;
    private int mCustomValue;
    private float mFollowGain;
    private boolean mHasCameraVideoSource;
    private ParamCmdId mParamCmdId;
    private float mSettingSpeed;
    private TrackingMode mTrackMode;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getBackWardGain() {
    }

    public float getCircleY() {
    }

    public DrawHeading getDrawHeading() {
    }

    public DrawMode getDrawMode() {
    }

    public float getDrawSpeed() {
    }

    public boolean getDynamicHome() {
    }

    public float getFollowGain() {
    }

    public boolean getGpsTracking() {
    }

    public int getHomingMonoSenseOn() {
        return this._recData == null || this._recData.length <= 0 || ParamCmdId.find(((Integer)this.get(0, 1, Integer.class)).intValue()) != ParamCmdId.HOMING_MONO_SENSE_ON ? 0 : ((int)(((Integer)this.get(2, 1, Integer.class))));
    }

    public boolean getOmniAvoidanceEnable() {
    }

    public boolean getPalmControlAway() {
    }

    public int getPalmControlMode() {
    }

    public boolean getPanoramaSaveOrg() {
    }

    public int getParallelGo() {
    }

    public float getQuickMovieDronieDistance() {
    }

    public float getQuickMovieHelixDistance() {
    }

    public float getQuickMovieRocketDistance() {
    }

    public float getTimeLapseMaxSpeed() {
    }

    public float getTimeLapseMinSpeed() {
    }

    public float getTimeLapseSpeed() {
    }

    public boolean getTrackAss() {
        return this._recData != null && this._recData.length > 0 && ParamCmdId.find(((Integer)this.get(0, 1, Integer.class)).intValue()) == ParamCmdId.TRACK_ASS && ((int)(((Integer)this.get(2, 1, Integer.class)))) != 0;
    }

    public boolean getTrackAutoFocus() {
        return this._recData != null && this._recData.length > 0 && ParamCmdId.find(((Integer)this.get(0, 1, Integer.class)).intValue()) == ParamCmdId.TRACK_AUTO_FOCUS && ((int)(((Integer)this.get(2, 1, Integer.class)))) != 0;
    }

    public TrackHeading getTrackHeading() {
    }

    public boolean getTrackIntelligent() {
    }

    public TrackingMode getTrackMode() {
    }

    public float getUserSpeed() {
    }

    public int getYawResponse() {
    }

    public boolean isHorizontalObstacleBypassEnabled() {
    }

    public boolean isMultiQuickShotEnabled() {
        return this._recData != null && this._recData.length > 0 && ParamCmdId.find(((Integer)this.get(0, 1, Integer.class)).intValue()) == ParamCmdId.MULTI_QUICK_SHOT && ((int)(((Integer)this.get(2, 1, Integer.class)))) == 1;
    }

    public boolean isMultiTrackingEnabled() {
    }

    public boolean isRcGimbalCtrlEnable() {
    }

    public DataSingleVisualParam setBackWardGain(float f) {
        this.mBackWard = f;
        return this;
    }

    public DataSingleVisualParam setCameraVideoStream(DataStreamSource dataStreamSource0) {
    }

    public DataSingleVisualParam setCircleY(float f) {
    }

    public DataSingleVisualParam setDrawHeading(DrawHeading dataSingleVisualParam$DrawHeading0) {
    }

    public DataSingleVisualParam setDrawMode(DrawMode dataSingleVisualParam$DrawMode0) {
    }

    public DataSingleVisualParam setDrawSpeed(float f) {
    }

    public DataSingleVisualParam setDynamicHome(boolean z) {
    }

    public DataSingleVisualParam setFollowGain(float f) {
    }

    public DataSingleVisualParam setGet(boolean z) {
    }

    public DataSingleVisualParam setGpsTracking(boolean z) {
    }

    public DataSingleVisualParam setHighSpeedEnabled(boolean z) {
    }

    public DataSingleVisualParam setHomingMonoSenseOn(int v) {
    }

    public DataSingleVisualParam setLogEnable(boolean z) {
    }

    public DataSingleVisualParam setMultiQuickShotEnabled(boolean z) {
    }

    public DataSingleVisualParam setMultiTrackEnabled(boolean z) {
    }

    public DataSingleVisualParam setOmniAvoidanceEnable(boolean z) {
    }

    public DataSingleVisualParam setPOIEnabled(boolean z) {
    }

    public DataSingleVisualParam setPalmControlAway(boolean z) {
    }

    public DataSingleVisualParam setPalmControlMode(int v) {
    }

    public DataSingleVisualParam setPanoramaSaveOrg(boolean z) {
    }

    public DataSingleVisualParam setParallelGo(int v) {
    }

    public DataSingleVisualParam setParamCmdId(ParamCmdId dataSingleVisualParam$ParamCmdId0) {
    }

    public DataSingleVisualParam setRcGimbalCtrl(boolean z) {
    }

    public DataSingleVisualParam setSpotlightCameraZoom(int v) {
    }

    public DataSingleVisualParam setSpotlightCircularRadius(float f) {
        this.mCustomData = BytesUtil.O0000(f);
        return this;
    }

    public DataSingleVisualParam setSpotlightPayloadControl(byte[] arr_b) {
    }

    public DataSingleVisualParam setSpotlightTrackVideoStreamUUID(int v) {
    }

    public DataSingleVisualParam setTapFlyEnterOrExit(boolean z) {
        this.setParamCmdId(ParamCmdId.TAPFLY_ENTER_EXIT_SET);
        this.mCustomValue = z;
        return this;
    }

    public DataSingleVisualParam setTimeLapseSpeed(float f) {
    }

    public DataSingleVisualParam setTimelapseEnabled(boolean z) {
    }

    public DataSingleVisualParam setTrackAss(boolean z) {
    }

    public DataSingleVisualParam setTrackAutoFocus(boolean z) {
    }

    public DataSingleVisualParam setTrackHeading(TrackHeading dataSingleVisualParam$TrackHeading0) {
    }

    public DataSingleVisualParam setTrackIntelligent(boolean z) {
        this.mCustomValue = z;
        return this;
    }

    public DataSingleVisualParam setTrackMode(TrackingMode dataSingleVisualParam$TrackingMode0) {
    }

    public DataSingleVisualParam setTrackingMaximumSpeed(int v) {
    }

    public DataSingleVisualParam setUserSpeed(float f) {
    }

    public DataSingleVisualParam setYawResponse(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    private void update3ByteDataValue() {
    }

    private void updateCameraVideoSourceData() {
    }

    private void updateDrawData() {
    }

    private void updateFlyUserSpeed() {
    }

    private void updateSpotlightCameraZoom() {
    }

    private void updateSpotlightCircularRadius() {
    }

    private void updateSpotlightPayloadControl() {
    }

    private void updateSpotlightTrackStreamUUID() {
    }

    private void updateTimelapseSpeed(int v) {
    }

    private void updateTrackBackWard() {
    }

    private void updateTrackCircle() {
    }

    private void updateTrackFollowGain() {
        this._sendData = new byte[6];
        System.arraycopy(BytesUtil.O0000(this.mFollowGain), 0, this._sendData, 2, 4);
    }

    private void updateTrackModeSet() {
    }

    class dji.midware.data.model.P3.DataSingleVisualParam.1 {
        static final int[] kFt;

        static {
        }
    }

}

