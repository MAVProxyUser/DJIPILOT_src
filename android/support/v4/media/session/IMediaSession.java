package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.view.KeyEvent;
import java.util.List;

public interface IMediaSession extends IInterface {
    public static abstract class Stub extends Binder implements IMediaSession {
        static class Proxy implements IMediaSession {
            private IBinder mRemote;

            Proxy(IBinder iBinder0) {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) throws RemoteException {
                Parcel parcel0 = Parcel.obtain();
                Parcel parcel1 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if(mediaDescriptionCompat0 == null) {
                        parcel0.writeInt(0);
                    }
                    else {
                        parcel0.writeInt(1);
                        mediaDescriptionCompat0.writeToParcel(parcel0, 0);
                    }
                    this.mRemote.transact(41, parcel0, parcel1, 0);
                    parcel1.readException();
                }
                catch(Throwable throwable0) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable0;
                }
                parcel1.recycle();
                parcel0.recycle();
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void addQueueItemAt(MediaDescriptionCompat mediaDescriptionCompat0, int v) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void adjustVolume(int v, int v1, String s) throws RemoteException {
                Parcel parcel0 = Parcel.obtain();
                Parcel parcel1 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcel0.writeInt(v);
                    parcel0.writeInt(v1);
                    parcel0.writeString(s);
                    this.mRemote.transact(11, parcel0, parcel1, 0);
                    parcel1.readException();
                }
                catch(Throwable throwable0) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable0;
                }
                parcel1.recycle();
                parcel0.recycle();
            }

            @Override  // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void fastForward() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public Bundle getExtras() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public long getFlags() throws RemoteException {
            }

            public String getInterfaceDescriptor() {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public PendingIntent getLaunchPendingIntent() throws RemoteException {
                PendingIntent pendingIntent0;
                Parcel parcel0 = Parcel.obtain();
                Parcel parcel1 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    this.mRemote.transact(8, parcel0, parcel1, 0);
                    parcel1.readException();
                    if(parcel1.readInt() == 0) {
                        goto label_13;
                    }
                    else {
                        pendingIntent0 = (PendingIntent)PendingIntent.CREATOR.createFromParcel(parcel1);
                    }
                    goto label_14;
                }
                catch(Throwable throwable0) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable0;
                }
            label_13:
                pendingIntent0 = null;
            label_14:
                parcel1.recycle();
                parcel0.recycle();
                return pendingIntent0;
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public MediaMetadataCompat getMetadata() throws RemoteException {
                MediaMetadataCompat mediaMetadataCompat0;
                Parcel parcel0 = Parcel.obtain();
                Parcel parcel1 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    this.mRemote.transact(27, parcel0, parcel1, 0);
                    parcel1.readException();
                    if(parcel1.readInt() == 0) {
                        goto label_13;
                    }
                    else {
                        mediaMetadataCompat0 = (MediaMetadataCompat)MediaMetadataCompat.CREATOR.createFromParcel(parcel1);
                    }
                    goto label_14;
                }
                catch(Throwable throwable0) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable0;
                }
            label_13:
                mediaMetadataCompat0 = null;
            label_14:
                parcel1.recycle();
                parcel0.recycle();
                return mediaMetadataCompat0;
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public String getPackageName() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public PlaybackStateCompat getPlaybackState() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public List getQueue() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public CharSequence getQueueTitle() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public int getRatingType() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public int getRepeatMode() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public int getShuffleMode() throws RemoteException {
                int v;
                Parcel parcel0 = Parcel.obtain();
                Parcel parcel1 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    this.mRemote.transact(0x2F, parcel0, parcel1, 0);
                    parcel1.readException();
                    v = parcel1.readInt();
                }
                catch(Throwable throwable0) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable0;
                }
                parcel1.recycle();
                parcel0.recycle();
                return v;
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public String getTag() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public ParcelableVolumeInfo getVolumeAttributes() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public boolean isCaptioningEnabled() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public boolean isShuffleModeEnabledRemoved() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public boolean isTransportControlEnabled() throws RemoteException {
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
                Parcel parcel0 = Parcel.obtain();
                Parcel parcel1 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcel0.writeString(s);
                    if(bundle0 == null) {
                        parcel0.writeInt(0);
                    }
                    else {
                        parcel0.writeInt(1);
                        bundle0.writeToParcel(parcel0, 0);
                    }
                    this.mRemote.transact(14, parcel0, parcel1, 0);
                    parcel1.readException();
                }
                catch(Throwable throwable0) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable0;
                }
                parcel1.recycle();
                parcel0.recycle();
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
                Parcel parcel0 = Parcel.obtain();
                Parcel parcel1 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcel0.writeString(s);
                    if(bundle0 == null) {
                        parcel0.writeInt(0);
                    }
                    else {
                        parcel0.writeInt(1);
                        bundle0.writeToParcel(parcel0, 0);
                    }
                    this.mRemote.transact(34, parcel0, parcel1, 0);
                    parcel1.readException();
                }
                catch(Throwable throwable0) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable0;
                }
                parcel1.recycle();
                parcel0.recycle();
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
                Parcel parcel0 = Parcel.obtain();
                Parcel parcel1 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if(ratingCompat0 == null) {
                        parcel0.writeInt(0);
                    }
                    else {
                        parcel0.writeInt(1);
                        ratingCompat0.writeToParcel(parcel0, 0);
                    }
                    if(bundle0 == null) {
                        parcel0.writeInt(0);
                    }
                    else {
                        parcel0.writeInt(1);
                        bundle0.writeToParcel(parcel0, 0);
                    }
                    this.mRemote.transact(51, parcel0, parcel1, 0);
                    parcel1.readException();
                }
                catch(Throwable throwable0) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable0;
                }
                parcel1.recycle();
                parcel0.recycle();
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void registerCallbackListener(IMediaControllerCallback iMediaControllerCallback0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void removeQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) throws RemoteException {
                Parcel parcel0 = Parcel.obtain();
                Parcel parcel1 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if(mediaDescriptionCompat0 == null) {
                        parcel0.writeInt(0);
                    }
                    else {
                        parcel0.writeInt(1);
                        mediaDescriptionCompat0.writeToParcel(parcel0, 0);
                    }
                    this.mRemote.transact(43, parcel0, parcel1, 0);
                    parcel1.readException();
                }
                catch(Throwable throwable0) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable0;
                }
                parcel1.recycle();
                parcel0.recycle();
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void removeQueueItemAt(int v) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void rewind() throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void seekTo(long v) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void sendCommand(String s, Bundle bundle0, ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void sendCustomAction(String s, Bundle bundle0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public boolean sendMediaButton(KeyEvent keyEvent0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void setCaptioningEnabled(boolean z) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void setRepeatMode(int v) throws RemoteException {
                Parcel parcel0 = Parcel.obtain();
                Parcel parcel1 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcel0.writeInt(v);
                    this.mRemote.transact(39, parcel0, parcel1, 0);
                    parcel1.readException();
                }
                catch(Throwable throwable0) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable0;
                }
                parcel1.recycle();
                parcel0.recycle();
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void setShuffleMode(int v) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void setShuffleModeEnabledRemoved(boolean z) throws RemoteException {
                Parcel parcel0 = Parcel.obtain();
                Parcel parcel1 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcel0.writeInt((z ? 1 : 0));
                    this.mRemote.transact(40, parcel0, parcel1, 0);
                    parcel1.readException();
                }
                catch(Throwable throwable0) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable0;
                }
                parcel1.recycle();
                parcel0.recycle();
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void setVolumeTo(int v, int v1, String s) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void skipToQueueItem(long v) throws RemoteException {
                Parcel parcel0 = Parcel.obtain();
                Parcel parcel1 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcel0.writeLong(v);
                    this.mRemote.transact(17, parcel0, parcel1, 0);
                    parcel1.readException();
                }
                catch(Throwable throwable0) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable0;
                }
                parcel1.recycle();
                parcel0.recycle();
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void stop() throws RemoteException {
                Parcel parcel0 = Parcel.obtain();
                Parcel parcel1 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    this.mRemote.transact(19, parcel0, parcel1, 0);
                    parcel1.readException();
                }
                catch(Throwable throwable0) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable0;
                }
                parcel1.recycle();
                parcel0.recycle();
            }

            @Override  // android.support.v4.media.session.IMediaSession
            public void unregisterCallbackListener(IMediaControllerCallback iMediaControllerCallback0) throws RemoteException {
            }
        }

        private static final String DESCRIPTOR;
        static final int TRANSACTION_addQueueItem;
        static final int TRANSACTION_addQueueItemAt;
        static final int TRANSACTION_adjustVolume;
        static final int TRANSACTION_fastForward;
        static final int TRANSACTION_getExtras;
        static final int TRANSACTION_getFlags;
        static final int TRANSACTION_getLaunchPendingIntent;
        static final int TRANSACTION_getMetadata;
        static final int TRANSACTION_getPackageName;
        static final int TRANSACTION_getPlaybackState;
        static final int TRANSACTION_getQueue;
        static final int TRANSACTION_getQueueTitle;
        static final int TRANSACTION_getRatingType;
        static final int TRANSACTION_getRepeatMode;
        static final int TRANSACTION_getShuffleMode;
        static final int TRANSACTION_getTag;
        static final int TRANSACTION_getVolumeAttributes;
        static final int TRANSACTION_isCaptioningEnabled;
        static final int TRANSACTION_isShuffleModeEnabledRemoved;
        static final int TRANSACTION_isTransportControlEnabled;
        static final int TRANSACTION_next;
        static final int TRANSACTION_pause;
        static final int TRANSACTION_play;
        static final int TRANSACTION_playFromMediaId;
        static final int TRANSACTION_playFromSearch;
        static final int TRANSACTION_playFromUri;
        static final int TRANSACTION_prepare;
        static final int TRANSACTION_prepareFromMediaId;
        static final int TRANSACTION_prepareFromSearch;
        static final int TRANSACTION_prepareFromUri;
        static final int TRANSACTION_previous;
        static final int TRANSACTION_rate;
        static final int TRANSACTION_rateWithExtras;
        static final int TRANSACTION_registerCallbackListener;
        static final int TRANSACTION_removeQueueItem;
        static final int TRANSACTION_removeQueueItemAt;
        static final int TRANSACTION_rewind;
        static final int TRANSACTION_seekTo;
        static final int TRANSACTION_sendCommand;
        static final int TRANSACTION_sendCustomAction;
        static final int TRANSACTION_sendMediaButton;
        static final int TRANSACTION_setCaptioningEnabled;
        static final int TRANSACTION_setRepeatMode;
        static final int TRANSACTION_setShuffleMode;
        static final int TRANSACTION_setShuffleModeEnabledRemoved;
        static final int TRANSACTION_setVolumeTo;
        static final int TRANSACTION_skipToQueueItem;
        static final int TRANSACTION_stop;
        static final int TRANSACTION_unregisterCallbackListener;

        public Stub() {
            this.attachInterface(this, "android.support.v4.media.session.IMediaSession");
        }

        @Override  // android.os.IInterface
        public IBinder asBinder() {
        }

        public static IMediaSession asInterface(IBinder iBinder0) {
        }

        @Override  // android.os.Binder
        public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
        }
    }

    void addQueueItem(MediaDescriptionCompat arg1) throws RemoteException;

    void addQueueItemAt(MediaDescriptionCompat arg1, int arg2) throws RemoteException;

    void adjustVolume(int arg1, int arg2, String arg3) throws RemoteException;

    void fastForward() throws RemoteException;

    Bundle getExtras() throws RemoteException;

    long getFlags() throws RemoteException;

    PendingIntent getLaunchPendingIntent() throws RemoteException;

    MediaMetadataCompat getMetadata() throws RemoteException;

    String getPackageName() throws RemoteException;

    PlaybackStateCompat getPlaybackState() throws RemoteException;

    List getQueue() throws RemoteException;

    CharSequence getQueueTitle() throws RemoteException;

    int getRatingType() throws RemoteException;

    int getRepeatMode() throws RemoteException;

    int getShuffleMode() throws RemoteException;

    String getTag() throws RemoteException;

    ParcelableVolumeInfo getVolumeAttributes() throws RemoteException;

    boolean isCaptioningEnabled() throws RemoteException;

    boolean isShuffleModeEnabledRemoved() throws RemoteException;

    boolean isTransportControlEnabled() throws RemoteException;

    void next() throws RemoteException;

    void pause() throws RemoteException;

    void play() throws RemoteException;

    void playFromMediaId(String arg1, Bundle arg2) throws RemoteException;

    void playFromSearch(String arg1, Bundle arg2) throws RemoteException;

    void playFromUri(Uri arg1, Bundle arg2) throws RemoteException;

    void prepare() throws RemoteException;

    void prepareFromMediaId(String arg1, Bundle arg2) throws RemoteException;

    void prepareFromSearch(String arg1, Bundle arg2) throws RemoteException;

    void prepareFromUri(Uri arg1, Bundle arg2) throws RemoteException;

    void previous() throws RemoteException;

    void rate(RatingCompat arg1) throws RemoteException;

    void rateWithExtras(RatingCompat arg1, Bundle arg2) throws RemoteException;

    void registerCallbackListener(IMediaControllerCallback arg1) throws RemoteException;

    void removeQueueItem(MediaDescriptionCompat arg1) throws RemoteException;

    void removeQueueItemAt(int arg1) throws RemoteException;

    void rewind() throws RemoteException;

    void seekTo(long arg1) throws RemoteException;

    void sendCommand(String arg1, Bundle arg2, ResultReceiverWrapper arg3) throws RemoteException;

    void sendCustomAction(String arg1, Bundle arg2) throws RemoteException;

    boolean sendMediaButton(KeyEvent arg1) throws RemoteException;

    void setCaptioningEnabled(boolean arg1) throws RemoteException;

    void setRepeatMode(int arg1) throws RemoteException;

    void setShuffleMode(int arg1) throws RemoteException;

    void setShuffleModeEnabledRemoved(boolean arg1) throws RemoteException;

    void setVolumeTo(int arg1, int arg2, String arg3) throws RemoteException;

    void skipToQueueItem(long arg1) throws RemoteException;

    void stop() throws RemoteException;

    void unregisterCallbackListener(IMediaControllerCallback arg1) throws RemoteException;
}

