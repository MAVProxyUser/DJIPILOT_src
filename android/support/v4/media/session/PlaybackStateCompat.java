package android.support.v4.media.session;

import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

public final class PlaybackStateCompat implements Parcelable {
    public @interface Actions {
    }

    public static final class Builder {
        private long mActions;
        private long mActiveItemId;
        private long mBufferedPosition;
        private final List mCustomActions;
        private int mErrorCode;
        private CharSequence mErrorMessage;
        private Bundle mExtras;
        private long mPosition;
        private float mRate;
        private int mState;
        private long mUpdateTime;

        public Builder() {
        }

        public Builder(PlaybackStateCompat playbackStateCompat0) {
        }

        public Builder addCustomAction(CustomAction playbackStateCompat$CustomAction0) {
        }

        public Builder addCustomAction(String s, String s1, int v) {
        }

        public PlaybackStateCompat build() {
        }

        public Builder setActions(long v) {
        }

        public Builder setActiveQueueItemId(long v) {
        }

        public Builder setBufferedPosition(long v) {
        }

        public Builder setErrorMessage(int v, CharSequence charSequence0) {
            this.mErrorCode = v;
            this.mErrorMessage = charSequence0;
            return this;
        }

        public Builder setErrorMessage(CharSequence charSequence0) {
            this.mErrorMessage = charSequence0;
            return this;
        }

        public Builder setExtras(Bundle bundle0) {
        }

        public Builder setState(int v, long v1, float f) {
            return this.setState(v, v1, f, SystemClock.elapsedRealtime());
        }

        public Builder setState(int v, long v1, float f, long v2) {
        }
    }

    public static final class CustomAction implements Parcelable {
        public static final class android.support.v4.media.session.PlaybackStateCompat.CustomAction.Builder {
            private final String mAction;
            private Bundle mExtras;
            private final int mIcon;
            private final CharSequence mName;

            public android.support.v4.media.session.PlaybackStateCompat.CustomAction.Builder(String s, CharSequence charSequence0, int v) {
            }

            public CustomAction build() {
            }

            public android.support.v4.media.session.PlaybackStateCompat.CustomAction.Builder setExtras(Bundle bundle0) {
            }
        }

        public static final Parcelable.Creator CREATOR;
        private final String mAction;
        private Object mCustomActionObj;
        private final Bundle mExtras;
        private final int mIcon;
        private final CharSequence mName;

        static {
        }

        CustomAction(Parcel parcel0) {
        }

        CustomAction(String s, CharSequence charSequence0, int v, Bundle bundle0) {
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
        }

        public static CustomAction fromCustomAction(Object object0) {
        }

        public String getAction() {
        }

        public Object getCustomAction() {
        }

        public Bundle getExtras() {
        }

        public int getIcon() {
        }

        public CharSequence getName() {
        }

        @Override
        public String toString() {
            return "Action:mName=\'" + this.mName + ", mIcon=" + this.mIcon + ", mExtras=" + this.mExtras;
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            parcel0.writeString(this.mAction);
            TextUtils.writeToParcel(this.mName, parcel0, v);
            parcel0.writeInt(this.mIcon);
            parcel0.writeBundle(this.mExtras);
        }

        final class android.support.v4.media.session.PlaybackStateCompat.CustomAction.1 implements Parcelable.Creator {
            public CustomAction createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            public CustomAction[] newArray(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    public @interface ErrorCode {
    }

    public @interface MediaKeyAction {
    }

    public @interface RepeatMode {
    }

    public @interface ShuffleMode {
    }

    public @interface State {
    }

    public static final long ACTION_FAST_FORWARD;
    public static final long ACTION_PAUSE;
    public static final long ACTION_PLAY;
    public static final long ACTION_PLAY_FROM_MEDIA_ID;
    public static final long ACTION_PLAY_FROM_SEARCH;
    public static final long ACTION_PLAY_FROM_URI;
    public static final long ACTION_PLAY_PAUSE;
    public static final long ACTION_PREPARE;
    public static final long ACTION_PREPARE_FROM_MEDIA_ID;
    public static final long ACTION_PREPARE_FROM_SEARCH;
    public static final long ACTION_PREPARE_FROM_URI;
    public static final long ACTION_REWIND;
    public static final long ACTION_SEEK_TO;
    public static final long ACTION_SET_CAPTIONING_ENABLED;
    public static final long ACTION_SET_RATING;
    public static final long ACTION_SET_REPEAT_MODE;
    public static final long ACTION_SET_SHUFFLE_MODE;
    public static final long ACTION_SET_SHUFFLE_MODE_ENABLED;
    public static final long ACTION_SKIP_TO_NEXT;
    public static final long ACTION_SKIP_TO_PREVIOUS;
    public static final long ACTION_SKIP_TO_QUEUE_ITEM;
    public static final long ACTION_STOP;
    public static final Parcelable.Creator CREATOR;
    public static final int ERROR_CODE_ACTION_ABORTED;
    public static final int ERROR_CODE_APP_ERROR;
    public static final int ERROR_CODE_AUTHENTICATION_EXPIRED;
    public static final int ERROR_CODE_CONCURRENT_STREAM_LIMIT;
    public static final int ERROR_CODE_CONTENT_ALREADY_PLAYING;
    public static final int ERROR_CODE_END_OF_QUEUE;
    public static final int ERROR_CODE_NOT_AVAILABLE_IN_REGION;
    public static final int ERROR_CODE_NOT_SUPPORTED;
    public static final int ERROR_CODE_PARENTAL_CONTROL_RESTRICTED;
    public static final int ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED;
    public static final int ERROR_CODE_SKIP_LIMIT_REACHED;
    public static final int ERROR_CODE_UNKNOWN_ERROR;
    private static final int KEYCODE_MEDIA_PAUSE;
    private static final int KEYCODE_MEDIA_PLAY;
    public static final long PLAYBACK_POSITION_UNKNOWN;
    public static final int REPEAT_MODE_ALL;
    public static final int REPEAT_MODE_GROUP;
    public static final int REPEAT_MODE_INVALID;
    public static final int REPEAT_MODE_NONE;
    public static final int REPEAT_MODE_ONE;
    public static final int SHUFFLE_MODE_ALL;
    public static final int SHUFFLE_MODE_GROUP;
    public static final int SHUFFLE_MODE_INVALID;
    public static final int SHUFFLE_MODE_NONE;
    public static final int STATE_BUFFERING;
    public static final int STATE_CONNECTING;
    public static final int STATE_ERROR;
    public static final int STATE_FAST_FORWARDING;
    public static final int STATE_NONE;
    public static final int STATE_PAUSED;
    public static final int STATE_PLAYING;
    public static final int STATE_REWINDING;
    public static final int STATE_SKIPPING_TO_NEXT;
    public static final int STATE_SKIPPING_TO_PREVIOUS;
    public static final int STATE_SKIPPING_TO_QUEUE_ITEM;
    public static final int STATE_STOPPED;
    final long mActions;
    final long mActiveItemId;
    final long mBufferedPosition;
    List mCustomActions;
    final int mErrorCode;
    final CharSequence mErrorMessage;
    final Bundle mExtras;
    final long mPosition;
    final float mSpeed;
    final int mState;
    private Object mStateObj;
    final long mUpdateTime;

    static {
    }

    PlaybackStateCompat(int v, long v1, long v2, float f, long v3, int v4, CharSequence charSequence0, long v5, List list0, long v6, Bundle bundle0) {
    }

    PlaybackStateCompat(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public static PlaybackStateCompat fromPlaybackState(Object object0) {
    }

    public long getActions() {
    }

    public long getActiveQueueItemId() {
    }

    public long getBufferedPosition() {
    }

    public long getCurrentPosition(Long long0) {
    }

    public List getCustomActions() {
    }

    public int getErrorCode() {
    }

    public CharSequence getErrorMessage() {
    }

    public Bundle getExtras() {
    }

    public long getLastPositionUpdateTime() {
    }

    public float getPlaybackSpeed() {
    }

    public Object getPlaybackState() {
        if(this.mStateObj == null && Build.VERSION.SDK_INT >= 21) {
            ArrayList arrayList0 = null;
            List list0 = this.mCustomActions;
            if(list0 != null) {
                arrayList0 = new ArrayList(list0.size());
                for(Object object0: this.mCustomActions) {
                    arrayList0.add(((CustomAction)object0).getCustomAction());
                }
            }
            if(Build.VERSION.SDK_INT >= 22) {
                this.mStateObj = PlaybackStateCompatApi22.newInstance(this.mState, this.mPosition, this.mBufferedPosition, this.mSpeed, this.mActions, this.mErrorMessage, this.mUpdateTime, arrayList0, this.mActiveItemId, this.mExtras);
                return this.mStateObj;
            }
            this.mStateObj = PlaybackStateCompatApi21.newInstance(this.mState, this.mPosition, this.mBufferedPosition, this.mSpeed, this.mActions, this.mErrorMessage, this.mUpdateTime, arrayList0, this.mActiveItemId);
        }
        return this.mStateObj;
    }

    public long getPosition() {
    }

    public int getState() {
    }

    public static int toKeyCode(long v) {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class android.support.v4.media.session.PlaybackStateCompat.1 implements Parcelable.Creator {
        public PlaybackStateCompat createFromParcel(Parcel parcel0) {
            return new PlaybackStateCompat(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public PlaybackStateCompat[] newArray(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

