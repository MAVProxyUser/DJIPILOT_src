package android.support.v4.media.session;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder.DeathRecipient;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import androidx.core.app.ComponentActivity.ExtraData;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public final class MediaControllerCompat {
    public static abstract class Callback implements IBinder.DeathRecipient {
        class MessageHandler extends Handler {
            private static final int MSG_DESTROYED;
            private static final int MSG_EVENT;
            private static final int MSG_SESSION_READY;
            private static final int MSG_UPDATE_CAPTIONING_ENABLED;
            private static final int MSG_UPDATE_EXTRAS;
            private static final int MSG_UPDATE_METADATA;
            private static final int MSG_UPDATE_PLAYBACK_STATE;
            private static final int MSG_UPDATE_QUEUE;
            private static final int MSG_UPDATE_QUEUE_TITLE;
            private static final int MSG_UPDATE_REPEAT_MODE;
            private static final int MSG_UPDATE_SHUFFLE_MODE;
            private static final int MSG_UPDATE_VOLUME;
            boolean mRegistered;

            MessageHandler(Callback mediaControllerCompat$Callback0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

        static class StubApi21 implements android.support.v4.media.session.MediaControllerCompatApi21.Callback {
            private final WeakReference mCallback;

            StubApi21(Callback mediaControllerCompat$Callback0) {
            }

            @Override  // android.support.v4.media.session.MediaControllerCompatApi21$Callback
            public void onAudioInfoChanged(int v, int v1, int v2, int v3, int v4) {
            }

            @Override  // android.support.v4.media.session.MediaControllerCompatApi21$Callback
            public void onExtrasChanged(Bundle bundle0) {
            }

            @Override  // android.support.v4.media.session.MediaControllerCompatApi21$Callback
            public void onMetadataChanged(Object object0) {
            }

            @Override  // android.support.v4.media.session.MediaControllerCompatApi21$Callback
            public void onPlaybackStateChanged(Object object0) {
            }

            @Override  // android.support.v4.media.session.MediaControllerCompatApi21$Callback
            public void onQueueChanged(List list0) {
                if(((Callback)this.mCallback.get()) != null) {
                    QueueItem.fromQueueItemList(list0);
                }
            }

            @Override  // android.support.v4.media.session.MediaControllerCompatApi21$Callback
            public void onQueueTitleChanged(CharSequence charSequence0) {
            }

            @Override  // android.support.v4.media.session.MediaControllerCompatApi21$Callback
            public void onSessionDestroyed() {
            }

            @Override  // android.support.v4.media.session.MediaControllerCompatApi21$Callback
            public void onSessionEvent(String s, Bundle bundle0) {
            }
        }

        static class StubCompat extends Stub {
            private final WeakReference mCallback;

            StubCompat(Callback mediaControllerCompat$Callback0) {
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onCaptioningEnabledChanged(boolean z) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onEvent(String s, Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onExtrasChanged(Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat0) throws RemoteException {
                Callback mediaControllerCompat$Callback0 = (Callback)this.mCallback.get();
                if(mediaControllerCompat$Callback0 != null) {
                    mediaControllerCompat$Callback0.postToHandler(2, playbackStateCompat0, null);
                }
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onQueueChanged(List list0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onQueueTitleChanged(CharSequence charSequence0) throws RemoteException {
                Callback mediaControllerCompat$Callback0 = (Callback)this.mCallback.get();
                if(mediaControllerCompat$Callback0 != null) {
                    mediaControllerCompat$Callback0.postToHandler(6, charSequence0, null);
                }
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onRepeatModeChanged(int v) throws RemoteException {
                Callback mediaControllerCompat$Callback0 = (Callback)this.mCallback.get();
                if(mediaControllerCompat$Callback0 != null) {
                    mediaControllerCompat$Callback0.postToHandler(9, Integer.valueOf(v), null);
                }
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onSessionDestroyed() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onSessionReady() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onShuffleModeChanged(int v) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onShuffleModeChangedRemoved(boolean z) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onVolumeInfoChanged(ParcelableVolumeInfo parcelableVolumeInfo0) throws RemoteException {
                Callback mediaControllerCompat$Callback0 = (Callback)this.mCallback.get();
                if(mediaControllerCompat$Callback0 != null) {
                    mediaControllerCompat$Callback0.postToHandler(4, (parcelableVolumeInfo0 == null ? null : new PlaybackInfo(parcelableVolumeInfo0.volumeType, parcelableVolumeInfo0.audioStream, parcelableVolumeInfo0.controlType, parcelableVolumeInfo0.maxVolume, parcelableVolumeInfo0.currentVolume)), null);
                }
            }
        }

        final Object mCallbackObj;
        MessageHandler mHandler;
        IMediaControllerCallback mIControllerCallback;

        @Override  // android.os.IBinder$DeathRecipient
        public void binderDied() {
        }

        public IMediaControllerCallback getIControllerCallback() {
        }

        public void onAudioInfoChanged(PlaybackInfo mediaControllerCompat$PlaybackInfo0) {
        }

        public void onCaptioningEnabledChanged(boolean z) {
        }

        public void onExtrasChanged(Bundle bundle0) {
        }

        public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat0) {
        }

        public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat0) {
        }

        public void onQueueChanged(List list0) {
        }

        public void onQueueTitleChanged(CharSequence charSequence0) {
        }

        public void onRepeatModeChanged(int v) {
        }

        public void onSessionDestroyed() {
        }

        public void onSessionEvent(String s, Bundle bundle0) {
        }

        public void onSessionReady() {
        }

        public void onShuffleModeChanged(int v) {
        }

        void postToHandler(int v, Object object0, Bundle bundle0) {
        }

        void setHandler(Handler handler0) {
        }
    }

    static class MediaControllerExtraData extends ExtraData {
        private final MediaControllerCompat mMediaController;

        MediaControllerExtraData(MediaControllerCompat mediaControllerCompat0) {
        }

        MediaControllerCompat getMediaController() {
        }
    }

    interface MediaControllerImpl {
        void addQueueItem(MediaDescriptionCompat arg1);

        void addQueueItem(MediaDescriptionCompat arg1, int arg2);

        void adjustVolume(int arg1, int arg2);

        boolean dispatchMediaButtonEvent(KeyEvent arg1);

        Bundle getExtras();

        long getFlags();

        Object getMediaController();

        MediaMetadataCompat getMetadata();

        String getPackageName();

        PlaybackInfo getPlaybackInfo();

        PlaybackStateCompat getPlaybackState();

        List getQueue();

        CharSequence getQueueTitle();

        int getRatingType();

        int getRepeatMode();

        PendingIntent getSessionActivity();

        int getShuffleMode();

        TransportControls getTransportControls();

        boolean isCaptioningEnabled();

        boolean isSessionReady();

        void registerCallback(Callback arg1, Handler arg2);

        void removeQueueItem(MediaDescriptionCompat arg1);

        void sendCommand(String arg1, Bundle arg2, ResultReceiver arg3);

        void setVolumeTo(int arg1, int arg2);

        void unregisterCallback(Callback arg1);
    }

    static class MediaControllerImplApi21 implements MediaControllerImpl {
        static class ExtraBinderRequestResultReceiver extends ResultReceiver {
            private WeakReference mMediaControllerImpl;

            ExtraBinderRequestResultReceiver(MediaControllerImplApi21 mediaControllerCompat$MediaControllerImplApi210) {
            }

            @Override  // android.os.ResultReceiver
            protected void onReceiveResult(int v, Bundle bundle0) {
            }
        }

        static class ExtraCallback extends StubCompat {
            ExtraCallback(Callback mediaControllerCompat$Callback0) {
                super(mediaControllerCompat$Callback0);
            }

            @Override  // android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat
            public void onExtrasChanged(Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat
            public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat
            public void onQueueChanged(List list0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat
            public void onQueueTitleChanged(CharSequence charSequence0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat
            public void onSessionDestroyed() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat
            public void onVolumeInfoChanged(ParcelableVolumeInfo parcelableVolumeInfo0) throws RemoteException {
                throw new AssertionError();
            }
        }

        private HashMap mCallbackMap;
        protected final Object mControllerObj;
        final Object mLock;
        private final List mPendingCallbacks;
        final Token mSessionToken;

        public MediaControllerImplApi21(Context context0, Token mediaSessionCompat$Token0) throws RemoteException {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat0, int v) {
            if((this.getFlags() & 4L) != 0L) {
                Bundle bundle0 = new Bundle();
                bundle0.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", mediaDescriptionCompat0);
                bundle0.putInt("android.support.v4.media.session.command.ARGUMENT_INDEX", v);
                this.sendCommand("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT", bundle0, null);
                return;
            }
            throw new UnsupportedOperationException("This session doesn\'t support queue management operations");
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public void adjustVolume(int v, int v1) {
            MediaControllerCompatApi21.adjustVolume(this.mControllerObj, v, v1);
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public boolean dispatchMediaButtonEvent(KeyEvent keyEvent0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public Bundle getExtras() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public long getFlags() {
            return MediaControllerCompatApi21.getFlags(this.mControllerObj);
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public Object getMediaController() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public MediaMetadataCompat getMetadata() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public String getPackageName() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public PlaybackInfo getPlaybackInfo() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public PlaybackStateCompat getPlaybackState() {
            if(this.mSessionToken.getExtraBinder() != null) {
                try {
                    return this.mSessionToken.getExtraBinder().getPlaybackState();
                }
                catch(RemoteException remoteException0) {
                    Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", remoteException0);
                }
            }
            Object object0 = MediaControllerCompatApi21.getPlaybackState(this.mControllerObj);
            return object0 == null ? null : PlaybackStateCompat.fromPlaybackState(object0);
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public List getQueue() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public CharSequence getQueueTitle() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public int getRatingType() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public int getRepeatMode() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public PendingIntent getSessionActivity() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public int getShuffleMode() {
            if(this.mSessionToken.getExtraBinder() != null) {
                try {
                    return this.mSessionToken.getExtraBinder().getShuffleMode();
                }
                catch(RemoteException remoteException0) {
                    Log.e("MediaControllerCompat", "Dead object in getShuffleMode.", remoteException0);
                }
            }
            return -1;
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public TransportControls getTransportControls() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public boolean isCaptioningEnabled() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public boolean isSessionReady() {
        }

        void processPendingCallbacksLocked() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public final void registerCallback(Callback mediaControllerCompat$Callback0, Handler handler0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public void removeQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
        }

        private void requestExtraBinder() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public void sendCommand(String s, Bundle bundle0, ResultReceiver resultReceiver0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public void setVolumeTo(int v, int v1) {
            MediaControllerCompatApi21.setVolumeTo(this.mControllerObj, v, v1);
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public final void unregisterCallback(Callback mediaControllerCompat$Callback0) {
        }
    }

    static class MediaControllerImplApi23 extends MediaControllerImplApi21 {
        public MediaControllerImplApi23(Context context0, Token mediaSessionCompat$Token0) throws RemoteException {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21
        public TransportControls getTransportControls() {
        }
    }

    static class MediaControllerImplApi24 extends MediaControllerImplApi23 {
        public MediaControllerImplApi24(Context context0, Token mediaSessionCompat$Token0) throws RemoteException {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi23
        public TransportControls getTransportControls() {
        }
    }

    static class MediaControllerImplBase implements MediaControllerImpl {
        private IMediaSession mBinder;
        private TransportControls mTransportControls;

        public MediaControllerImplBase(Token mediaSessionCompat$Token0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat0, int v) {
            try {
                if((this.mBinder.getFlags() & 4L) != 0L) {
                    this.mBinder.addQueueItemAt(mediaDescriptionCompat0, v);
                    return;
                }
                throw new UnsupportedOperationException("This session doesn\'t support queue management operations");
            }
            catch(RemoteException remoteException0) {
                Log.e("MediaControllerCompat", "Dead object in addQueueItemAt.", remoteException0);
                return;
            }
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public void adjustVolume(int v, int v1) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public boolean dispatchMediaButtonEvent(KeyEvent keyEvent0) {
            if(keyEvent0 != null) {
                try {
                    this.mBinder.sendMediaButton(keyEvent0);
                }
                catch(RemoteException remoteException0) {
                    Log.e("MediaControllerCompat", "Dead object in dispatchMediaButtonEvent.", remoteException0);
                }
                return false;
            }
            throw new IllegalArgumentException("event may not be null.");
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public Bundle getExtras() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public long getFlags() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public Object getMediaController() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public MediaMetadataCompat getMetadata() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public String getPackageName() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public PlaybackInfo getPlaybackInfo() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public PlaybackStateCompat getPlaybackState() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public List getQueue() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public CharSequence getQueueTitle() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public int getRatingType() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public int getRepeatMode() {
            try {
                return this.mBinder.getRepeatMode();
            }
            catch(RemoteException remoteException0) {
                Log.e("MediaControllerCompat", "Dead object in getRepeatMode.", remoteException0);
                return -1;
            }
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public PendingIntent getSessionActivity() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public int getShuffleMode() {
            try {
                return this.mBinder.getShuffleMode();
            }
            catch(RemoteException remoteException0) {
                Log.e("MediaControllerCompat", "Dead object in getShuffleMode.", remoteException0);
                return -1;
            }
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public TransportControls getTransportControls() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public boolean isCaptioningEnabled() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public boolean isSessionReady() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public void registerCallback(Callback mediaControllerCompat$Callback0, Handler handler0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public void removeQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public void sendCommand(String s, Bundle bundle0, ResultReceiver resultReceiver0) {
            try {
                this.mBinder.sendCommand(s, bundle0, new ResultReceiverWrapper(resultReceiver0));
            }
            catch(RemoteException remoteException0) {
                Log.e("MediaControllerCompat", "Dead object in sendCommand.", remoteException0);
            }
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public void setVolumeTo(int v, int v1) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$MediaControllerImpl
        public void unregisterCallback(Callback mediaControllerCompat$Callback0) {
        }
    }

    public static final class PlaybackInfo {
        public static final int PLAYBACK_TYPE_LOCAL;
        public static final int PLAYBACK_TYPE_REMOTE;
        private final int mAudioStream;
        private final int mCurrentVolume;
        private final int mMaxVolume;
        private final int mPlaybackType;
        private final int mVolumeControl;

        PlaybackInfo(int v, int v1, int v2, int v3, int v4) {
        }

        public int getAudioStream() {
        }

        public int getCurrentVolume() {
        }

        public int getMaxVolume() {
        }

        public int getPlaybackType() {
        }

        public int getVolumeControl() {
        }
    }

    public static abstract class TransportControls {
        public static final String EXTRA_LEGACY_STREAM_TYPE;

        public abstract void fastForward();

        public abstract void pause();

        public abstract void play();

        public abstract void playFromMediaId(String arg1, Bundle arg2);

        public abstract void playFromSearch(String arg1, Bundle arg2);

        public abstract void playFromUri(Uri arg1, Bundle arg2);

        public abstract void prepare();

        public abstract void prepareFromMediaId(String arg1, Bundle arg2);

        public abstract void prepareFromSearch(String arg1, Bundle arg2);

        public abstract void prepareFromUri(Uri arg1, Bundle arg2);

        public abstract void rewind();

        public abstract void seekTo(long arg1);

        public abstract void sendCustomAction(CustomAction arg1, Bundle arg2);

        public abstract void sendCustomAction(String arg1, Bundle arg2);

        public abstract void setCaptioningEnabled(boolean arg1);

        public abstract void setRating(RatingCompat arg1);

        public abstract void setRating(RatingCompat arg1, Bundle arg2);

        public abstract void setRepeatMode(int arg1);

        public abstract void setShuffleMode(int arg1);

        public abstract void skipToNext();

        public abstract void skipToPrevious();

        public abstract void skipToQueueItem(long arg1);

        public abstract void stop();
    }

    static class TransportControlsApi21 extends TransportControls {
        protected final Object mControlsObj;

        public TransportControlsApi21(Object object0) {
            this.mControlsObj = object0;
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void fastForward() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void pause() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void play() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void playFromMediaId(String s, Bundle bundle0) {
            android.support.v4.media.session.MediaControllerCompatApi21.TransportControls.playFromMediaId(this.mControlsObj, s, bundle0);
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void playFromSearch(String s, Bundle bundle0) {
            android.support.v4.media.session.MediaControllerCompatApi21.TransportControls.playFromSearch(this.mControlsObj, s, bundle0);
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void playFromUri(Uri uri0, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void prepare() {
            this.sendCustomAction("android.support.v4.media.session.action.PREPARE", null);
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void prepareFromMediaId(String s, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void prepareFromSearch(String s, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void prepareFromUri(Uri uri0, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void rewind() {
            android.support.v4.media.session.MediaControllerCompatApi21.TransportControls.rewind(this.mControlsObj);
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void seekTo(long v) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void sendCustomAction(CustomAction playbackStateCompat$CustomAction0, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void sendCustomAction(String s, Bundle bundle0) {
            MediaControllerCompat.validateCustomAction(s, bundle0);
            android.support.v4.media.session.MediaControllerCompatApi21.TransportControls.sendCustomAction(this.mControlsObj, s, bundle0);
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void setCaptioningEnabled(boolean z) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void setRating(RatingCompat ratingCompat0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void setRating(RatingCompat ratingCompat0, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void setRepeatMode(int v) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void setShuffleMode(int v) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void skipToNext() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void skipToPrevious() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void skipToQueueItem(long v) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void stop() {
        }
    }

    static class TransportControlsApi23 extends TransportControlsApi21 {
        public TransportControlsApi23(Object object0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControlsApi21
        public void playFromUri(Uri uri0, Bundle bundle0) {
            android.support.v4.media.session.MediaControllerCompatApi23.TransportControls.playFromUri(this.mControlsObj, uri0, bundle0);
        }
    }

    static class TransportControlsApi24 extends TransportControlsApi23 {
        public TransportControlsApi24(Object object0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControlsApi21
        public void prepare() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControlsApi21
        public void prepareFromMediaId(String s, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControlsApi21
        public void prepareFromSearch(String s, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControlsApi21
        public void prepareFromUri(Uri uri0, Bundle bundle0) {
        }
    }

    static class TransportControlsBase extends TransportControls {
        private IMediaSession mBinder;

        public TransportControlsBase(IMediaSession iMediaSession0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void fastForward() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void pause() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void play() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void playFromMediaId(String s, Bundle bundle0) {
            try {
                this.mBinder.playFromMediaId(s, bundle0);
            }
            catch(RemoteException remoteException0) {
                Log.e("MediaControllerCompat", "Dead object in playFromMediaId.", remoteException0);
            }
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void playFromSearch(String s, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void playFromUri(Uri uri0, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void prepare() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void prepareFromMediaId(String s, Bundle bundle0) {
            try {
                this.mBinder.prepareFromMediaId(s, bundle0);
            }
            catch(RemoteException remoteException0) {
                Log.e("MediaControllerCompat", "Dead object in prepareFromMediaId.", remoteException0);
            }
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void prepareFromSearch(String s, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void prepareFromUri(Uri uri0, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void rewind() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void seekTo(long v) {
            try {
                this.mBinder.seekTo(v);
            }
            catch(RemoteException remoteException0) {
                Log.e("MediaControllerCompat", "Dead object in seekTo.", remoteException0);
            }
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void sendCustomAction(CustomAction playbackStateCompat$CustomAction0, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void sendCustomAction(String s, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void setCaptioningEnabled(boolean z) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void setRating(RatingCompat ratingCompat0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void setRating(RatingCompat ratingCompat0, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void setRepeatMode(int v) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void setShuffleMode(int v) {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void skipToNext() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void skipToPrevious() {
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void skipToQueueItem(long v) {
            try {
                this.mBinder.skipToQueueItem(v);
            }
            catch(RemoteException remoteException0) {
                Log.e("MediaControllerCompat", "Dead object in skipToQueueItem.", remoteException0);
            }
        }

        @Override  // android.support.v4.media.session.MediaControllerCompat$TransportControls
        public void stop() {
        }
    }

    public static final String COMMAND_ADD_QUEUE_ITEM;
    public static final String COMMAND_ADD_QUEUE_ITEM_AT;
    public static final String COMMAND_ARGUMENT_INDEX;
    public static final String COMMAND_ARGUMENT_MEDIA_DESCRIPTION;
    public static final String COMMAND_GET_EXTRA_BINDER;
    public static final String COMMAND_REMOVE_QUEUE_ITEM;
    public static final String COMMAND_REMOVE_QUEUE_ITEM_AT;
    static final String TAG;
    private final MediaControllerImpl mImpl;
    private final HashSet mRegisteredCallbacks;
    private final Token mToken;

    public MediaControllerCompat(Context context0, Token mediaSessionCompat$Token0) throws RemoteException {
        this.mRegisteredCallbacks = new HashSet();
        if(mediaSessionCompat$Token0 != null) {
            this.mToken = mediaSessionCompat$Token0;
            if(Build.VERSION.SDK_INT >= 24) {
                this.mImpl = new MediaControllerImplApi24(context0, mediaSessionCompat$Token0);
                return;
            }
            if(Build.VERSION.SDK_INT >= 23) {
                this.mImpl = new MediaControllerImplApi23(context0, mediaSessionCompat$Token0);
                return;
            }
            if(Build.VERSION.SDK_INT >= 21) {
                this.mImpl = new MediaControllerImplApi21(context0, mediaSessionCompat$Token0);
                return;
            }
            this.mImpl = new MediaControllerImplBase(mediaSessionCompat$Token0);
            return;
        }
        throw new IllegalArgumentException("sessionToken must not be null");
    }

    public MediaControllerCompat(Context context0, MediaSessionCompat mediaSessionCompat0) {
    }

    public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
    }

    public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat0, int v) {
    }

    public void adjustVolume(int v, int v1) {
    }

    public boolean dispatchMediaButtonEvent(KeyEvent keyEvent0) {
    }

    public Bundle getExtras() {
    }

    public long getFlags() {
    }

    public static MediaControllerCompat getMediaController(Activity activity0) {
    }

    public Object getMediaController() {
    }

    public MediaMetadataCompat getMetadata() {
        return this.mImpl.getMetadata();
    }

    public String getPackageName() {
        return this.mImpl.getPackageName();
    }

    public PlaybackInfo getPlaybackInfo() {
    }

    public PlaybackStateCompat getPlaybackState() {
    }

    public List getQueue() {
    }

    public CharSequence getQueueTitle() {
        return this.mImpl.getQueueTitle();
    }

    public int getRatingType() {
    }

    public int getRepeatMode() {
    }

    public PendingIntent getSessionActivity() {
    }

    public Token getSessionToken() {
    }

    public Bundle getSessionToken2Bundle() {
    }

    public int getShuffleMode() {
    }

    public TransportControls getTransportControls() {
    }

    public boolean isCaptioningEnabled() {
    }

    public boolean isSessionReady() {
    }

    public void registerCallback(Callback mediaControllerCompat$Callback0) {
    }

    public void registerCallback(Callback mediaControllerCompat$Callback0, Handler handler0) {
    }

    public void removeQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
    }

    public void removeQueueItemAt(int v) {
    }

    public void sendCommand(String s, Bundle bundle0, ResultReceiver resultReceiver0) {
        if(!TextUtils.isEmpty(s)) {
            this.mImpl.sendCommand(s, bundle0, resultReceiver0);
            return;
        }
        throw new IllegalArgumentException("command must neither be null nor empty");
    }

    public static void setMediaController(Activity activity0, MediaControllerCompat mediaControllerCompat0) {
    }

    public void setVolumeTo(int v, int v1) {
        this.mImpl.setVolumeTo(v, v1);
    }

    public void unregisterCallback(Callback mediaControllerCompat$Callback0) {
    }

    static void validateCustomAction(String s, Bundle bundle0) {
        if(s == null) {
            return;
        }
        int v = -1;
        switch(s) {
            case "android.support.v4.media.session.action.FOLLOW": {
                v = 0;
                break;
            }
            case "android.support.v4.media.session.action.UNFOLLOW": {
                v = 1;
            }
        }
        switch(v) {
            case 0: 
            case 1: {
                break;
            }
            default: {
                return;
            }
        }
        if(bundle0 != null && (bundle0.containsKey("android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE"))) {
            return;
        }
        throw new IllegalArgumentException("An extra field android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE is required for this action " + s + ".");
    }
}

