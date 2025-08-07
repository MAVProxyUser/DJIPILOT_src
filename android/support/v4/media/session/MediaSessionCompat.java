package android.support.v4.media.session;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.RemoteControlClient.MetadataEditor;
import android.media.RemoteControlClient.OnMetadataUpdateListener;
import android.media.RemoteControlClient.OnPlaybackPositionUpdateListener;
import android.media.RemoteControlClient;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.core.app.BundleCompat;
import androidx.media.MediaSessionManager.RemoteUserInfo;
import androidx.media.VolumeProviderCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class MediaSessionCompat {
    public static abstract class Callback {
        class CallbackHandler extends Handler {
            private static final int MSG_MEDIA_PLAY_PAUSE_KEY_DOUBLE_TAP_TIMEOUT;

            CallbackHandler(Callback mediaSessionCompat$Callback0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

        class StubApi21 implements android.support.v4.media.session.MediaSessionCompatApi21.Callback {
            StubApi21(Callback mediaSessionCompat$Callback0) {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public void onCommand(String s, Bundle bundle0, ResultReceiver resultReceiver0) {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public void onCustomAction(String s, Bundle bundle0) {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public void onFastForward() {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public boolean onMediaButtonEvent(Intent intent0) {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public void onPause() {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public void onPlay() {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public void onPlayFromMediaId(String s, Bundle bundle0) {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public void onPlayFromSearch(String s, Bundle bundle0) {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public void onRewind() {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public void onSeekTo(long v) {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public void onSetRating(Object object0) {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public void onSetRating(Object object0, Bundle bundle0) {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public void onSkipToNext() {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public void onSkipToPrevious() {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public void onSkipToQueueItem(long v) {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi21$Callback
            public void onStop() {
            }
        }

        class StubApi23 extends StubApi21 implements android.support.v4.media.session.MediaSessionCompatApi23.Callback {
            StubApi23(Callback mediaSessionCompat$Callback0) {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi23$Callback
            public void onPlayFromUri(Uri uri0, Bundle bundle0) {
            }
        }

        class StubApi24 extends StubApi23 implements android.support.v4.media.session.MediaSessionCompatApi24.Callback {
            StubApi24(Callback mediaSessionCompat$Callback0) {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi24$Callback
            public void onPrepare() {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi24$Callback
            public void onPrepareFromMediaId(String s, Bundle bundle0) {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi24$Callback
            public void onPrepareFromSearch(String s, Bundle bundle0) {
            }

            @Override  // android.support.v4.media.session.MediaSessionCompatApi24$Callback
            public void onPrepareFromUri(Uri uri0, Bundle bundle0) {
            }
        }

        private CallbackHandler mCallbackHandler;
        final Object mCallbackObj;
        private boolean mMediaPlayPauseKeyPending;
        WeakReference mSessionImpl;

        void handleMediaPlayPauseKeySingleTapIfPending(RemoteUserInfo mediaSessionManager$RemoteUserInfo0) {
        }

        public void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
        }

        public void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat0, int v) {
        }

        public void onCommand(String s, Bundle bundle0, ResultReceiver resultReceiver0) {
        }

        public void onCustomAction(String s, Bundle bundle0) {
        }

        public void onFastForward() {
        }

        public boolean onMediaButtonEvent(Intent intent0) {
        }

        public void onPause() {
        }

        public void onPlay() {
        }

        public void onPlayFromMediaId(String s, Bundle bundle0) {
        }

        public void onPlayFromSearch(String s, Bundle bundle0) {
        }

        public void onPlayFromUri(Uri uri0, Bundle bundle0) {
        }

        public void onPrepare() {
        }

        public void onPrepareFromMediaId(String s, Bundle bundle0) {
        }

        public void onPrepareFromSearch(String s, Bundle bundle0) {
        }

        public void onPrepareFromUri(Uri uri0, Bundle bundle0) {
        }

        public void onRemoveQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
        }

        public void onRemoveQueueItemAt(int v) {
        }

        public void onRewind() {
        }

        public void onSeekTo(long v) {
        }

        public void onSetCaptioningEnabled(boolean z) {
        }

        public void onSetRating(RatingCompat ratingCompat0) {
        }

        public void onSetRating(RatingCompat ratingCompat0, Bundle bundle0) {
        }

        public void onSetRepeatMode(int v) {
        }

        public void onSetShuffleMode(int v) {
        }

        public void onSkipToNext() {
        }

        public void onSkipToPrevious() {
        }

        public void onSkipToQueueItem(long v) {
        }

        public void onStop() {
        }

        void setSessionImpl(MediaSessionImpl mediaSessionCompat$MediaSessionImpl0, Handler handler0) {
        }
    }

    interface MediaSessionImpl {
        String getCallingPackage();

        RemoteUserInfo getCurrentControllerInfo();

        Object getMediaSession();

        PlaybackStateCompat getPlaybackState();

        Object getRemoteControlClient();

        Token getSessionToken();

        boolean isActive();

        void release();

        void sendSessionEvent(String arg1, Bundle arg2);

        void setActive(boolean arg1);

        void setCallback(Callback arg1, Handler arg2);

        void setCaptioningEnabled(boolean arg1);

        void setCurrentControllerInfo(RemoteUserInfo arg1);

        void setExtras(Bundle arg1);

        void setFlags(int arg1);

        void setMediaButtonReceiver(PendingIntent arg1);

        void setMetadata(MediaMetadataCompat arg1);

        void setPlaybackState(PlaybackStateCompat arg1);

        void setPlaybackToLocal(int arg1);

        void setPlaybackToRemote(VolumeProviderCompat arg1);

        void setQueue(List arg1);

        void setQueueTitle(CharSequence arg1);

        void setRatingType(int arg1);

        void setRepeatMode(int arg1);

        void setSessionActivity(PendingIntent arg1);

        void setShuffleMode(int arg1);
    }

    static class MediaSessionImplApi18 extends MediaSessionImplBase {
        private static boolean sIsMbrPendingIntentSupported;

        static {
        }

        MediaSessionImplApi18(Context context0, String s, ComponentName componentName0, PendingIntent pendingIntent0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase
        int getRccTransportControlFlagsFromActions(long v) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase
        void registerMediaButtonEventReceiver(PendingIntent pendingIntent0, ComponentName componentName0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase
        public void setCallback(Callback mediaSessionCompat$Callback0, Handler handler0) {

            class android.support.v4.media.session.MediaSessionCompat.MediaSessionImplApi18.1 implements RemoteControlClient.OnPlaybackPositionUpdateListener {
                android.support.v4.media.session.MediaSessionCompat.MediaSessionImplApi18.1(MediaSessionImplApi18 mediaSessionCompat$MediaSessionImplApi180) {
                }

                @Override  // android.media.RemoteControlClient$OnPlaybackPositionUpdateListener
                public void onPlaybackPositionUpdate(long v) {
                }
            }

        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase
        void setRccState(PlaybackStateCompat playbackStateCompat0) {
            long v = playbackStateCompat0.getPosition();
            float f = playbackStateCompat0.getPlaybackSpeed();
            long v1 = playbackStateCompat0.getLastPositionUpdateTime();
            long v2 = SystemClock.elapsedRealtime();
            if(playbackStateCompat0.getState() == 3) {
                long v3 = 0L;
                if(v > 0L) {
                    if(v1 > 0L) {
                        v3 = v2 - v1;
                        if(((f > 0.0f)) && f != 1.0f) {
                            v3 = (long)(((float)v3) * f);
                        }
                    }
                    v += v3;
                }
            }
            this.mRcc.setPlaybackState(this.getRccStateFromState(playbackStateCompat0.getState()), v, f);
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase
        void unregisterMediaButtonEventReceiver(PendingIntent pendingIntent0, ComponentName componentName0) {
        }
    }

    static class MediaSessionImplApi19 extends MediaSessionImplApi18 {
        MediaSessionImplApi19(Context context0, String s, ComponentName componentName0, PendingIntent pendingIntent0) {
            super(context0, s, componentName0, pendingIntent0);
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase
        RemoteControlClient.MetadataEditor buildRccMetadata(Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi18
        int getRccTransportControlFlagsFromActions(long v) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi18
        public void setCallback(Callback mediaSessionCompat$Callback0, Handler handler0) {

            class android.support.v4.media.session.MediaSessionCompat.MediaSessionImplApi19.1 implements RemoteControlClient.OnMetadataUpdateListener {
                android.support.v4.media.session.MediaSessionCompat.MediaSessionImplApi19.1(MediaSessionImplApi19 mediaSessionCompat$MediaSessionImplApi190) {
                }

                @Override  // android.media.RemoteControlClient$OnMetadataUpdateListener
                public void onMetadataUpdate(int v, Object object0) {
                }
            }

        }
    }

    static class MediaSessionImplApi21 implements MediaSessionImpl {
        class ExtraSession extends Stub {
            ExtraSession(MediaSessionImplApi21 mediaSessionCompat$MediaSessionImplApi210) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
                throw new AssertionError();
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void addQueueItemAt(MediaDescriptionCompat mediaDescriptionCompat0, int v) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void adjustVolume(int v, int v1, String s) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void fastForward() throws RemoteException {
                throw new AssertionError();
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public Bundle getExtras() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public long getFlags() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public PendingIntent getLaunchPendingIntent() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public MediaMetadataCompat getMetadata() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public String getPackageName() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public PlaybackStateCompat getPlaybackState() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public List getQueue() {
                return null;
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public CharSequence getQueueTitle() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public int getRatingType() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public int getRepeatMode() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public int getShuffleMode() {
                return MediaSessionImplApi21.this.mShuffleMode;
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public String getTag() {
                throw new AssertionError();
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public ParcelableVolumeInfo getVolumeAttributes() {
                throw new AssertionError();
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public boolean isCaptioningEnabled() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public boolean isShuffleModeEnabledRemoved() {
                return false;
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public boolean isTransportControlEnabled() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void next() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void pause() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void play() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void playFromMediaId(String s, Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void playFromSearch(String s, Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void playFromUri(Uri uri0, Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void prepare() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void prepareFromMediaId(String s, Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void prepareFromSearch(String s, Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void prepareFromUri(Uri uri0, Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void previous() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void rate(RatingCompat ratingCompat0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void rateWithExtras(RatingCompat ratingCompat0, Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void registerCallbackListener(IMediaControllerCallback iMediaControllerCallback0) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void removeQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void removeQueueItemAt(int v) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void rewind() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void seekTo(long v) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void sendCommand(String s, Bundle bundle0, ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper0) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void sendCustomAction(String s, Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public boolean sendMediaButton(KeyEvent keyEvent0) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void setCaptioningEnabled(boolean z) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void setRepeatMode(int v) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void setShuffleMode(int v) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void setShuffleModeEnabledRemoved(boolean z) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void setVolumeTo(int v, int v1, String s) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void skipToQueueItem(long v) {
                throw new AssertionError();
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void stop() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void unregisterCallbackListener(IMediaControllerCallback iMediaControllerCallback0) {
            }
        }

        boolean mCaptioningEnabled;
        boolean mDestroyed;
        final RemoteCallbackList mExtraControllerCallbacks;
        MediaMetadataCompat mMetadata;
        PlaybackStateCompat mPlaybackState;
        List mQueue;
        int mRatingType;
        int mRepeatMode;
        final Object mSessionObj;
        int mShuffleMode;
        final Token mToken;

        MediaSessionImplApi21(Context context0, String s, Bundle bundle0) {
        }

        MediaSessionImplApi21(Object object0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public String getCallingPackage() {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public RemoteUserInfo getCurrentControllerInfo() {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public Object getMediaSession() {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public PlaybackStateCompat getPlaybackState() {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public Object getRemoteControlClient() {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public Token getSessionToken() {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public boolean isActive() {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void release() {
            this.mDestroyed = true;
            MediaSessionCompatApi21.release(this.mSessionObj);
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void sendSessionEvent(String s, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setActive(boolean z) {
            MediaSessionCompatApi21.setActive(this.mSessionObj, z);
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setCallback(Callback mediaSessionCompat$Callback0, Handler handler0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setCaptioningEnabled(boolean z) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setCurrentControllerInfo(RemoteUserInfo mediaSessionManager$RemoteUserInfo0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setExtras(Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setFlags(int v) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setMediaButtonReceiver(PendingIntent pendingIntent0) {
            MediaSessionCompatApi21.setMediaButtonReceiver(this.mSessionObj, pendingIntent0);
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setMetadata(MediaMetadataCompat mediaMetadataCompat0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setPlaybackState(PlaybackStateCompat playbackStateCompat0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setPlaybackToLocal(int v) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setPlaybackToRemote(VolumeProviderCompat volumeProviderCompat0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setQueue(List list0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setQueueTitle(CharSequence charSequence0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setRatingType(int v) {
            if(Build.VERSION.SDK_INT < 22) {
                this.mRatingType = v;
                return;
            }
            MediaSessionCompatApi22.setRatingType(this.mSessionObj, v);
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setRepeatMode(int v) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setSessionActivity(PendingIntent pendingIntent0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setShuffleMode(int v) {
        }
    }

    static class MediaSessionImplApi28 extends MediaSessionImplApi21 {
        MediaSessionImplApi28(Context context0, String s, Bundle bundle0) {
            super(context0, s, bundle0);
        }

        MediaSessionImplApi28(Object object0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi21
        public final RemoteUserInfo getCurrentControllerInfo() {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi21
        public void setCurrentControllerInfo(RemoteUserInfo mediaSessionManager$RemoteUserInfo0) {
        }
    }

    static class MediaSessionImplBase implements MediaSessionImpl {
        static final class Command {
            public final String command;
            public final Bundle extras;
            public final ResultReceiver stub;

            public Command(String s, Bundle bundle0, ResultReceiver resultReceiver0) {
            }
        }

        class MediaSessionStub extends Stub {
            MediaSessionStub(MediaSessionImplBase mediaSessionCompat$MediaSessionImplBase0) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void addQueueItemAt(MediaDescriptionCompat mediaDescriptionCompat0, int v) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void adjustVolume(int v, int v1, String s) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void fastForward() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public Bundle getExtras() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public long getFlags() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public PendingIntent getLaunchPendingIntent() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public MediaMetadataCompat getMetadata() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public String getPackageName() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public PlaybackStateCompat getPlaybackState() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public List getQueue() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public CharSequence getQueueTitle() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public int getRatingType() {
                return MediaSessionImplBase.this.mRatingType;
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public int getRepeatMode() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public int getShuffleMode() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public String getTag() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public ParcelableVolumeInfo getVolumeAttributes() {
                int v4;
                int v3;
                int v2;
                int v1;
                int v;
                Object object0 = MediaSessionImplBase.this.mLock;
                synchronized(object0) {
                    v = MediaSessionImplBase.this.mVolumeType;
                    v1 = MediaSessionImplBase.this.mLocalStream;
                    VolumeProviderCompat volumeProviderCompat0 = MediaSessionImplBase.this.mVolumeProvider;
                    if(v == 2) {
                        v2 = volumeProviderCompat0.getCurrentVolume();
                        v3 = volumeProviderCompat0.getMaxVolume();
                        v4 = volumeProviderCompat0.getVolumeControl();
                    }
                    else {
                        v3 = MediaSessionImplBase.this.mAudioManager.getStreamMaxVolume(v1);
                        v2 = MediaSessionImplBase.this.mAudioManager.getStreamVolume(v1);
                        v4 = 2;
                    }
                }
                return new ParcelableVolumeInfo(v, v1, v4, v3, v2);
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public boolean isCaptioningEnabled() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public boolean isShuffleModeEnabledRemoved() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public boolean isTransportControlEnabled() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void next() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void pause() throws RemoteException {
                this.postToHandler(12);
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void play() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void playFromMediaId(String s, Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void playFromSearch(String s, Bundle bundle0) throws RemoteException {
                this.postToHandler(9, s, bundle0);
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void playFromUri(Uri uri0, Bundle bundle0) throws RemoteException {
            }

            void postToHandler(int v) {
            }

            void postToHandler(int v, int v1) {
            }

            void postToHandler(int v, Object object0) {
            }

            void postToHandler(int v, Object object0, int v1) {
                MediaSessionImplBase.this.postToHandler(v, v1, 0, object0, null);
            }

            void postToHandler(int v, Object object0, Bundle bundle0) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void prepare() throws RemoteException {
                this.postToHandler(3);
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void prepareFromMediaId(String s, Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void prepareFromSearch(String s, Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void prepareFromUri(Uri uri0, Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void previous() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void rate(RatingCompat ratingCompat0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void rateWithExtras(RatingCompat ratingCompat0, Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void registerCallbackListener(IMediaControllerCallback iMediaControllerCallback0) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void removeQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
                this.postToHandler(27, mediaDescriptionCompat0);
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void removeQueueItemAt(int v) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void rewind() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void seekTo(long v) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void sendCommand(String s, Bundle bundle0, ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper0) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void sendCustomAction(String s, Bundle bundle0) throws RemoteException {
                this.postToHandler(20, s, bundle0);
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public boolean sendMediaButton(KeyEvent keyEvent0) {
                boolean z = (MediaSessionImplBase.this.mFlags & 1) != 0;
                if(z) {
                    this.postToHandler(21, keyEvent0);
                }
                return z;
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void setCaptioningEnabled(boolean z) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void setRepeatMode(int v) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void setShuffleMode(int v) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void setShuffleModeEnabledRemoved(boolean z) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void setVolumeTo(int v, int v1, String s) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void skipToQueueItem(long v) {
                this.postToHandler(11, Long.valueOf(v));
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void stop() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void unregisterCallbackListener(IMediaControllerCallback iMediaControllerCallback0) {
            }
        }

        class MessageHandler extends Handler {
            private static final int KEYCODE_MEDIA_PAUSE;
            private static final int KEYCODE_MEDIA_PLAY;
            private static final int MSG_ADD_QUEUE_ITEM;
            private static final int MSG_ADD_QUEUE_ITEM_AT;
            private static final int MSG_ADJUST_VOLUME;
            private static final int MSG_COMMAND;
            private static final int MSG_CUSTOM_ACTION;
            private static final int MSG_FAST_FORWARD;
            private static final int MSG_MEDIA_BUTTON;
            private static final int MSG_NEXT;
            private static final int MSG_PAUSE;
            private static final int MSG_PLAY;
            private static final int MSG_PLAY_MEDIA_ID;
            private static final int MSG_PLAY_SEARCH;
            private static final int MSG_PLAY_URI;
            private static final int MSG_PREPARE;
            private static final int MSG_PREPARE_MEDIA_ID;
            private static final int MSG_PREPARE_SEARCH;
            private static final int MSG_PREPARE_URI;
            private static final int MSG_PREVIOUS;
            private static final int MSG_RATE;
            private static final int MSG_RATE_EXTRA;
            private static final int MSG_REMOVE_QUEUE_ITEM;
            private static final int MSG_REMOVE_QUEUE_ITEM_AT;
            private static final int MSG_REWIND;
            private static final int MSG_SEEK_TO;
            private static final int MSG_SET_CAPTIONING_ENABLED;
            private static final int MSG_SET_REPEAT_MODE;
            private static final int MSG_SET_SHUFFLE_MODE;
            private static final int MSG_SET_VOLUME;
            private static final int MSG_SKIP_TO_ITEM;
            private static final int MSG_STOP;

            public MessageHandler(MediaSessionImplBase mediaSessionCompat$MediaSessionImplBase0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
                Callback mediaSessionCompat$Callback0 = MediaSessionImplBase.this.mCallback;
                if(mediaSessionCompat$Callback0 == null) {
                    return;
                }
                Bundle bundle0 = message0.getData();
                MediaSessionCompat.ensureClassLoader(bundle0);
                RemoteUserInfo mediaSessionManager$RemoteUserInfo0 = new RemoteUserInfo(bundle0.getString("data_calling_pkg"), bundle0.getInt("data_calling_pid"), bundle0.getInt("data_calling_uid"));
                MediaSessionImplBase.this.setCurrentControllerInfo(mediaSessionManager$RemoteUserInfo0);
                MediaSessionCompat.ensureClassLoader(bundle0.getBundle("data_extras"));
                try {
                    switch(message0.what) {
                        case 1: {
                            Command mediaSessionCompat$MediaSessionImplBase$Command0 = (Command)message0.obj;
                            break;
                        }
                        case 2: {
                            MediaSessionImplBase.this.adjustVolume(message0.arg1, 0);
                            break;
                        }
                        case 4: {
                            String s = (String)message0.obj;
                            break;
                        }
                        case 5: {
                            String s1 = (String)message0.obj;
                            break;
                        }
                        case 6: {
                            Uri uri0 = (Uri)message0.obj;
                            break;
                        }
                        case 8: {
                            String s2 = (String)message0.obj;
                            break;
                        }
                        case 9: {
                            String s3 = (String)message0.obj;
                            break;
                        }
                        case 10: {
                            Uri uri1 = (Uri)message0.obj;
                            break;
                        }
                        case 11: {
                            Long long0 = (Long)message0.obj;
                            break;
                        }
                        case 18: {
                            Long long1 = (Long)message0.obj;
                            break;
                        }
                        case 19: {
                            RatingCompat ratingCompat0 = (RatingCompat)message0.obj;
                            break;
                        }
                        case 20: {
                            String s4 = (String)message0.obj;
                            break;
                        }
                        case 21: {
                            KeyEvent keyEvent0 = (KeyEvent)message0.obj;
                            Intent intent0 = new Intent("android.intent.action.MEDIA_BUTTON");
                            intent0.putExtra("android.intent.extra.KEY_EVENT", keyEvent0);
                            if(!mediaSessionCompat$Callback0.onMediaButtonEvent(intent0)) {
                                this.onMediaButtonEvent(keyEvent0, mediaSessionCompat$Callback0);
                            }
                            break;
                        }
                        case 22: {
                            MediaSessionImplBase.this.setVolumeTo(message0.arg1, 0);
                            break;
                        }
                        case 25: {
                            MediaDescriptionCompat mediaDescriptionCompat0 = (MediaDescriptionCompat)message0.obj;
                            break;
                        }
                        case 26: {
                            MediaDescriptionCompat mediaDescriptionCompat1 = (MediaDescriptionCompat)message0.obj;
                            break;
                        }
                        case 27: {
                            MediaDescriptionCompat mediaDescriptionCompat2 = (MediaDescriptionCompat)message0.obj;
                            break;
                        }
                        case 28: {
                            if(MediaSessionImplBase.this.mQueue != null && message0.arg1 >= 0 && message0.arg1 < MediaSessionImplBase.this.mQueue.size()) {
                                QueueItem mediaSessionCompat$QueueItem0 = (QueueItem)MediaSessionImplBase.this.mQueue.get(message0.arg1);
                            }
                            break;
                        }
                        case 29: {
                            Boolean boolean0 = (Boolean)message0.obj;
                            break;
                        }
                        case 0x1F: {
                            RatingCompat ratingCompat1 = (RatingCompat)message0.obj;
                        }
                    }
                }
                catch(Throwable throwable0) {
                    MediaSessionImplBase.this.setCurrentControllerInfo(null);
                    throw throwable0;
                }
                MediaSessionImplBase.this.setCurrentControllerInfo(null);
            }

            private void onMediaButtonEvent(KeyEvent keyEvent0, Callback mediaSessionCompat$Callback0) {
            }
        }

        static final int RCC_PLAYSTATE_NONE;
        final AudioManager mAudioManager;
        volatile Callback mCallback;
        boolean mCaptioningEnabled;
        private final Context mContext;
        final RemoteCallbackList mControllerCallbacks;
        boolean mDestroyed;
        Bundle mExtras;
        int mFlags;
        private MessageHandler mHandler;
        boolean mIsActive;
        private boolean mIsMbrRegistered;
        private boolean mIsRccRegistered;
        int mLocalStream;
        final Object mLock;
        private final ComponentName mMediaButtonReceiverComponentName;
        private final PendingIntent mMediaButtonReceiverIntent;
        MediaMetadataCompat mMetadata;
        final String mPackageName;
        List mQueue;
        CharSequence mQueueTitle;
        int mRatingType;
        final RemoteControlClient mRcc;
        private RemoteUserInfo mRemoteUserInfo;
        int mRepeatMode;
        PendingIntent mSessionActivity;
        int mShuffleMode;
        PlaybackStateCompat mState;
        private final MediaSessionStub mStub;
        final String mTag;
        private final Token mToken;
        private androidx.media.VolumeProviderCompat.Callback mVolumeCallback;
        VolumeProviderCompat mVolumeProvider;
        int mVolumeType;

        public MediaSessionImplBase(Context context0, String s, ComponentName componentName0, PendingIntent pendingIntent0) {
        }

        void adjustVolume(int v, int v1) {
        }

        RemoteControlClient.MetadataEditor buildRccMetadata(Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public String getCallingPackage() {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public RemoteUserInfo getCurrentControllerInfo() {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public Object getMediaSession() {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public PlaybackStateCompat getPlaybackState() {
        }

        int getRccStateFromState(int v) {
        }

        int getRccTransportControlFlagsFromActions(long v) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public Object getRemoteControlClient() {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public Token getSessionToken() {
            return this.mToken;
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public boolean isActive() {
        }

        void postToHandler(int v, int v1, int v2, Object object0, Bundle bundle0) {
        }

        void registerMediaButtonEventReceiver(PendingIntent pendingIntent0, ComponentName componentName0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void release() {
        }

        private void sendCaptioningEnabled(boolean z) {
        }

        private void sendEvent(String s, Bundle bundle0) {
        }

        private void sendExtras(Bundle bundle0) {
        }

        private void sendMetadata(MediaMetadataCompat mediaMetadataCompat0) {
        }

        private void sendQueue(List list0) {
            for(int v = this.mControllerCallbacks.beginBroadcast() - 1; v >= 0; --v) {
                IMediaControllerCallback iMediaControllerCallback0 = (IMediaControllerCallback)this.mControllerCallbacks.getBroadcastItem(v);
                try {
                    iMediaControllerCallback0.onQueueChanged(list0);
                }
                catch(RemoteException unused_ex) {
                }
            }
            this.mControllerCallbacks.finishBroadcast();
        }

        private void sendQueueTitle(CharSequence charSequence0) {
        }

        private void sendRepeatMode(int v) {
        }

        private void sendSessionDestroyed() {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void sendSessionEvent(String s, Bundle bundle0) {
        }

        private void sendShuffleMode(int v) {
        }

        private void sendState(PlaybackStateCompat playbackStateCompat0) {
        }

        void sendVolumeInfoChanged(ParcelableVolumeInfo parcelableVolumeInfo0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setActive(boolean z) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setCallback(Callback mediaSessionCompat$Callback0, Handler handler0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setCaptioningEnabled(boolean z) {
            if(this.mCaptioningEnabled != z) {
                this.mCaptioningEnabled = z;
                this.sendCaptioningEnabled(z);
            }
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setCurrentControllerInfo(RemoteUserInfo mediaSessionManager$RemoteUserInfo0) {
            Object object0 = this.mLock;
            synchronized(object0) {
                this.mRemoteUserInfo = mediaSessionManager$RemoteUserInfo0;
                return;
            }
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setExtras(Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setFlags(int v) {
            Object object0 = this.mLock;
            synchronized(object0) {
                this.mFlags = v;
            }
            this.update();
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setMediaButtonReceiver(PendingIntent pendingIntent0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setMetadata(MediaMetadataCompat mediaMetadataCompat0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setPlaybackState(PlaybackStateCompat playbackStateCompat0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setPlaybackToLocal(int v) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setPlaybackToRemote(VolumeProviderCompat volumeProviderCompat0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setQueue(List list0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setQueueTitle(CharSequence charSequence0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setRatingType(int v) {
        }

        void setRccState(PlaybackStateCompat playbackStateCompat0) {
            int v = this.getRccStateFromState(playbackStateCompat0.getState());
            this.mRcc.setPlaybackState(v);
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setRepeatMode(int v) {
            if(this.mRepeatMode != v) {
                this.mRepeatMode = v;
                this.sendRepeatMode(v);
            }
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setSessionActivity(PendingIntent pendingIntent0) {
        }

        @Override  // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
        public void setShuffleMode(int v) {
        }

        void setVolumeTo(int v, int v1) {
            if(this.mVolumeType != 2) {
                this.mAudioManager.setStreamVolume(this.mLocalStream, v, v1);
            }
        }

        void unregisterMediaButtonEventReceiver(PendingIntent pendingIntent0, ComponentName componentName0) {
        }

        boolean update() {
        }

        class android.support.v4.media.session.MediaSessionCompat.MediaSessionImplBase.1 extends androidx.media.VolumeProviderCompat.Callback {
            android.support.v4.media.session.MediaSessionCompat.MediaSessionImplBase.1(MediaSessionImplBase mediaSessionCompat$MediaSessionImplBase0) {
            }

            @Override  // androidx.media.VolumeProviderCompat$Callback
            public void onVolumeChanged(VolumeProviderCompat volumeProviderCompat0) {
            }
        }

    }

    public interface OnActiveChangeListener {
        void onActiveChanged();
    }

    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator CREATOR;
        public static final int UNKNOWN_ID;
        private final MediaDescriptionCompat mDescription;
        private final long mId;
        private Object mItem;

        static {
        }

        QueueItem(Parcel parcel0) {
        }

        public QueueItem(MediaDescriptionCompat mediaDescriptionCompat0, long v) {
        }

        private QueueItem(Object object0, MediaDescriptionCompat mediaDescriptionCompat0, long v) {
            if(mediaDescriptionCompat0 != null) {
                if(v != -1L) {
                    this.mDescription = mediaDescriptionCompat0;
                    this.mId = v;
                    this.mItem = object0;
                    return;
                }
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            throw new IllegalArgumentException("Description cannot be null.");
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
        }

        public static QueueItem fromQueueItem(Object object0) {
        }

        public static List fromQueueItemList(List list0) {
            if(list0 != null && Build.VERSION.SDK_INT >= 21) {
                List list1 = new ArrayList();
                for(Object object0: list0) {
                    list1.add(QueueItem.fromQueueItem(object0));
                }
                return list1;
            }
            return null;
        }

        public MediaDescriptionCompat getDescription() {
        }

        public long getQueueId() {
            return this.mId;
        }

        public Object getQueueItem() {
        }

        @Override
        public String toString() {
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class android.support.v4.media.session.MediaSessionCompat.QueueItem.1 implements Parcelable.Creator {
            public QueueItem createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            public QueueItem[] newArray(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    public static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator CREATOR;
        ResultReceiver mResultReceiver;

        static {
            ResultReceiverWrapper.CREATOR = new Parcelable.Creator() {
                {
                    super();
                }

                public ResultReceiverWrapper createFromParcel(Parcel parcel0) {
                    return new ResultReceiverWrapper(parcel0);
                }

                @Override  // android.os.Parcelable$Creator
                public Object createFromParcel(Parcel parcel0) {
                }

                public ResultReceiverWrapper[] newArray(int v) {
                }

                @Override  // android.os.Parcelable$Creator
                public Object[] newArray(int v) {
                }
            };
        }

        ResultReceiverWrapper(Parcel parcel0) {
        }

        public ResultReceiverWrapper(ResultReceiver resultReceiver0) {
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
        }
    }

    public @interface SessionFlags {
    }

    public static final class Token implements Parcelable {
        public static final Parcelable.Creator CREATOR;
        private IMediaSession mExtraBinder;
        private final Object mInner;
        private Bundle mSessionToken2Bundle;

        static {
            Token.CREATOR = new Parcelable.Creator() {
                public Token createFromParcel(Parcel parcel0) {
                }

                @Override  // android.os.Parcelable$Creator
                public Object createFromParcel(Parcel parcel0) {
                }

                public Token[] newArray(int v) {
                }

                @Override  // android.os.Parcelable$Creator
                public Object[] newArray(int v) {
                }
            };
        }

        Token(Object object0) {
        }

        Token(Object object0, IMediaSession iMediaSession0) {
        }

        Token(Object object0, IMediaSession iMediaSession0, Bundle bundle0) {
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public static Token fromBundle(Bundle bundle0) {
        }

        public static Token fromToken(Object object0) {
        }

        public static Token fromToken(Object object0, IMediaSession iMediaSession0) {
            return object0 == null || Build.VERSION.SDK_INT < 21 ? null : new Token(MediaSessionCompatApi21.verifyToken(object0), iMediaSession0);
        }

        public IMediaSession getExtraBinder() {
            return this.mExtraBinder;
        }

        public Bundle getSessionToken2Bundle() {
        }

        public Object getToken() {
        }

        @Override
        public int hashCode() {
        }

        public void setExtraBinder(IMediaSession iMediaSession0) {
        }

        public void setSessionToken2Bundle(Bundle bundle0) {
            this.mSessionToken2Bundle = bundle0;
        }

        public Bundle toBundle() {
            Bundle bundle0 = new Bundle();
            bundle0.putParcelable("android.support.v4.media.session.TOKEN", this);
            IMediaSession iMediaSession0 = this.mExtraBinder;
            if(iMediaSession0 != null) {
                BundleCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle0, "android.support.v4.media.session.EXTRA_BINDER", iMediaSession0.asBinder());
            }
            Bundle bundle1 = this.mSessionToken2Bundle;
            if(bundle1 != null) {
                bundle0.putBundle("android.support.v4.media.session.SESSION_TOKEN2_BUNDLE", bundle1);
            }
            return bundle0;
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
        }
    }

    public static final String ACTION_ARGUMENT_CAPTIONING_ENABLED;
    public static final String ACTION_ARGUMENT_EXTRAS;
    public static final String ACTION_ARGUMENT_MEDIA_ID;
    public static final String ACTION_ARGUMENT_QUERY;
    public static final String ACTION_ARGUMENT_RATING;
    public static final String ACTION_ARGUMENT_REPEAT_MODE;
    public static final String ACTION_ARGUMENT_SHUFFLE_MODE;
    public static final String ACTION_ARGUMENT_URI;
    public static final String ACTION_FLAG_AS_INAPPROPRIATE;
    public static final String ACTION_FOLLOW;
    public static final String ACTION_PLAY_FROM_URI;
    public static final String ACTION_PREPARE;
    public static final String ACTION_PREPARE_FROM_MEDIA_ID;
    public static final String ACTION_PREPARE_FROM_SEARCH;
    public static final String ACTION_PREPARE_FROM_URI;
    public static final String ACTION_SET_CAPTIONING_ENABLED;
    public static final String ACTION_SET_RATING;
    public static final String ACTION_SET_REPEAT_MODE;
    public static final String ACTION_SET_SHUFFLE_MODE;
    public static final String ACTION_SKIP_AD;
    public static final String ACTION_UNFOLLOW;
    public static final String ARGUMENT_MEDIA_ATTRIBUTE;
    public static final String ARGUMENT_MEDIA_ATTRIBUTE_VALUE;
    private static final String DATA_CALLING_PACKAGE;
    private static final String DATA_CALLING_PID;
    private static final String DATA_CALLING_UID;
    private static final String DATA_EXTRAS;
    public static final int FLAG_HANDLES_MEDIA_BUTTONS;
    public static final int FLAG_HANDLES_QUEUE_COMMANDS;
    public static final int FLAG_HANDLES_TRANSPORT_CONTROLS;
    public static final String KEY_EXTRA_BINDER;
    public static final String KEY_SESSION_TOKEN2_BUNDLE;
    public static final String KEY_TOKEN;
    private static final int MAX_BITMAP_SIZE_IN_DP;
    public static final int MEDIA_ATTRIBUTE_ALBUM;
    public static final int MEDIA_ATTRIBUTE_ARTIST;
    public static final int MEDIA_ATTRIBUTE_PLAYLIST;
    static final String TAG;
    private final ArrayList mActiveListeners;
    private final MediaControllerCompat mController;
    private final MediaSessionImpl mImpl;
    static int sMaxBitmapSize;

    private MediaSessionCompat(Context context0, MediaSessionImpl mediaSessionCompat$MediaSessionImpl0) {

        class android.support.v4.media.session.MediaSessionCompat.3 extends Callback {
            android.support.v4.media.session.MediaSessionCompat.3(MediaSessionCompat mediaSessionCompat0) {
            }
        }

    }

    public MediaSessionCompat(Context context0, String s) {
        this(context0, s, null, null);
    }

    public MediaSessionCompat(Context context0, String s, ComponentName componentName0, PendingIntent pendingIntent0) {
    }

    private MediaSessionCompat(Context context0, String s, ComponentName componentName0, PendingIntent pendingIntent0, Bundle bundle0) {

        class android.support.v4.media.session.MediaSessionCompat.1 extends Callback {
            android.support.v4.media.session.MediaSessionCompat.1(MediaSessionCompat mediaSessionCompat0) {
            }
        }


        class android.support.v4.media.session.MediaSessionCompat.2 extends Callback {
            android.support.v4.media.session.MediaSessionCompat.2() {
                MediaSessionCompat.this = mediaSessionCompat0;
                super();
            }
        }

    }

    public MediaSessionCompat(Context context0, String s, Bundle bundle0) {
        this(context0, s, null, null, bundle0);
    }

    public void addOnActiveChangeListener(OnActiveChangeListener mediaSessionCompat$OnActiveChangeListener0) {
    }

    public static void ensureClassLoader(Bundle bundle0) {
    }

    public static MediaSessionCompat fromMediaSession(Context context0, Object object0) {
    }

    public String getCallingPackage() {
    }

    public MediaControllerCompat getController() {
    }

    public final RemoteUserInfo getCurrentControllerInfo() {
    }

    public Object getMediaSession() {
    }

    public Object getRemoteControlClient() {
    }

    public Token getSessionToken() {
    }

    static PlaybackStateCompat getStateWithUpdatedPosition(PlaybackStateCompat playbackStateCompat0, MediaMetadataCompat mediaMetadataCompat0) {
    }

    public boolean isActive() {
        return this.mImpl.isActive();
    }

    public void release() {
    }

    public void removeOnActiveChangeListener(OnActiveChangeListener mediaSessionCompat$OnActiveChangeListener0) {
        if(mediaSessionCompat$OnActiveChangeListener0 != null) {
            this.mActiveListeners.remove(mediaSessionCompat$OnActiveChangeListener0);
            return;
        }
        throw new IllegalArgumentException("Listener may not be null");
    }

    public void sendSessionEvent(String s, Bundle bundle0) {
        if(!TextUtils.isEmpty(s)) {
            this.mImpl.sendSessionEvent(s, bundle0);
            return;
        }
        throw new IllegalArgumentException("event cannot be null or empty");
    }

    public void setActive(boolean z) {
    }

    public void setCallback(Callback mediaSessionCompat$Callback0) {
        this.setCallback(mediaSessionCompat$Callback0, null);
    }

    public void setCallback(Callback mediaSessionCompat$Callback0, Handler handler0) {
    }

    public void setCaptioningEnabled(boolean z) {
    }

    public void setExtras(Bundle bundle0) {
    }

    public void setFlags(int v) {
        this.mImpl.setFlags(v);
    }

    public void setMediaButtonReceiver(PendingIntent pendingIntent0) {
        this.mImpl.setMediaButtonReceiver(pendingIntent0);
    }

    public void setMetadata(MediaMetadataCompat mediaMetadataCompat0) {
    }

    public void setPlaybackState(PlaybackStateCompat playbackStateCompat0) {
    }

    public void setPlaybackToLocal(int v) {
    }

    public void setPlaybackToRemote(VolumeProviderCompat volumeProviderCompat0) {
    }

    public void setQueue(List list0) {
    }

    public void setQueueTitle(CharSequence charSequence0) {
    }

    public void setRatingType(int v) {
    }

    public void setRepeatMode(int v) {
    }

    public void setSessionActivity(PendingIntent pendingIntent0) {
    }

    public void setShuffleMode(int v) {
    }
}

