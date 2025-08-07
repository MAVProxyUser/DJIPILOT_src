package android.support.v4.media.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import java.util.List;

public interface IMediaControllerCallback extends IInterface {
    public static abstract class Stub extends Binder implements IMediaControllerCallback {
        static class Proxy implements IMediaControllerCallback {
            private IBinder mRemote;

            Proxy(IBinder iBinder0) {
            }

            @Override  // android.os.IInterface
            public IBinder asBinder() {
            }

            public String getInterfaceDescriptor() {
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onCaptioningEnabledChanged(boolean z) throws RemoteException {
                Parcel parcel0 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    parcel0.writeInt((z ? 1 : 0));
                    this.mRemote.transact(11, parcel0, null, 1);
                }
                catch(Throwable throwable0) {
                    parcel0.recycle();
                    throw throwable0;
                }
                parcel0.recycle();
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
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onQueueChanged(List list0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onQueueTitleChanged(CharSequence charSequence0) throws RemoteException {
            }

            @Override  // android.support.v4.media.session.IMediaControllerCallback
            public void onRepeatModeChanged(int v) throws RemoteException {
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
                Parcel parcel0 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    if(parcelableVolumeInfo0 == null) {
                        parcel0.writeInt(0);
                    }
                    else {
                        parcel0.writeInt(1);
                        parcelableVolumeInfo0.writeToParcel(parcel0, 0);
                    }
                    this.mRemote.transact(8, parcel0, null, 1);
                }
                catch(Throwable throwable0) {
                    parcel0.recycle();
                    throw throwable0;
                }
                parcel0.recycle();
            }
        }

        private static final String DESCRIPTOR;
        static final int TRANSACTION_onCaptioningEnabledChanged;
        static final int TRANSACTION_onEvent;
        static final int TRANSACTION_onExtrasChanged;
        static final int TRANSACTION_onMetadataChanged;
        static final int TRANSACTION_onPlaybackStateChanged;
        static final int TRANSACTION_onQueueChanged;
        static final int TRANSACTION_onQueueTitleChanged;
        static final int TRANSACTION_onRepeatModeChanged;
        static final int TRANSACTION_onSessionDestroyed;
        static final int TRANSACTION_onSessionReady;
        static final int TRANSACTION_onShuffleModeChanged;
        static final int TRANSACTION_onShuffleModeChangedRemoved;
        static final int TRANSACTION_onVolumeInfoChanged;

        public Stub() {
            this.attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        }

        @Override  // android.os.IInterface
        public IBinder asBinder() {
        }

        public static IMediaControllerCallback asInterface(IBinder iBinder0) {
        }

        @Override  // android.os.Binder
        public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
        }
    }

    void onCaptioningEnabledChanged(boolean arg1) throws RemoteException;

    void onEvent(String arg1, Bundle arg2) throws RemoteException;

    void onExtrasChanged(Bundle arg1) throws RemoteException;

    void onMetadataChanged(MediaMetadataCompat arg1) throws RemoteException;

    void onPlaybackStateChanged(PlaybackStateCompat arg1) throws RemoteException;

    void onQueueChanged(List arg1) throws RemoteException;

    void onQueueTitleChanged(CharSequence arg1) throws RemoteException;

    void onRepeatModeChanged(int arg1) throws RemoteException;

    void onSessionDestroyed() throws RemoteException;

    void onSessionReady() throws RemoteException;

    void onShuffleModeChanged(int arg1) throws RemoteException;

    void onShuffleModeChangedRemoved(boolean arg1) throws RemoteException;

    void onVolumeInfoChanged(ParcelableVolumeInfo arg1) throws RemoteException;
}

