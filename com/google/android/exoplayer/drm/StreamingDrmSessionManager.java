package com.google.android.exoplayer.drm;

import android.media.MediaCrypto;
import android.media.MediaDrm.KeyRequest;
import android.media.MediaDrm.OnEventListener;
import android.media.MediaDrm.ProvisionRequest;
import android.media.MediaDrm;
import android.media.UnsupportedSchemeException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer.util.Util;
import java.util.HashMap;
import java.util.UUID;

public class StreamingDrmSessionManager implements DrmSessionManager {
    public interface EventListener {
        void onDrmKeysLoaded();

        void onDrmSessionManagerError(Exception arg1);
    }

    class MediaDrmEventListener implements MediaDrm.OnEventListener {
        private MediaDrmEventListener(StreamingDrmSessionManager streamingDrmSessionManager0) {
        }

        MediaDrmEventListener(StreamingDrmSessionManager streamingDrmSessionManager0, com.google.android.exoplayer.drm.StreamingDrmSessionManager.1 streamingDrmSessionManager$10) {
        }

        @Override  // android.media.MediaDrm$OnEventListener
        public void onEvent(MediaDrm mediaDrm0, byte[] arr_b, int v, int v1, byte[] arr_b1) {
        }
    }

    class MediaDrmHandler extends Handler {
        public MediaDrmHandler(StreamingDrmSessionManager streamingDrmSessionManager0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
            if(StreamingDrmSessionManager.access$200(StreamingDrmSessionManager.this) != 0) {
                switch(StreamingDrmSessionManager.this.state) {
                    case 3: 
                    case 4: {
                        break;
                    }
                    default: {
                        return;
                    }
                }
                int v = message0.what;
                if(v != 1) {
                    switch(v) {
                        case 2: {
                            StreamingDrmSessionManager.access$400(StreamingDrmSessionManager.this);
                            return;
                        }
                        case 3: {
                            break;
                        }
                        default: {
                            return;
                        }
                    }
                    StreamingDrmSessionManager.access$302(StreamingDrmSessionManager.this, 3);
                    KeysExpiredException keysExpiredException0 = new KeysExpiredException();
                    StreamingDrmSessionManager.this.onError(keysExpiredException0);
                    return;
                }
                StreamingDrmSessionManager.access$302(StreamingDrmSessionManager.this, 3);
                StreamingDrmSessionManager.this.postProvisionRequest();
            }
        }
    }

    class PostRequestHandler extends Handler {
        public PostRequestHandler(StreamingDrmSessionManager streamingDrmSessionManager0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
            try {
                switch(message0.what) {
                    case 0: {
                        arr_b = StreamingDrmSessionManager.this.callback.executeProvisionRequest(StreamingDrmSessionManager.this.uuid, ((MediaDrm.ProvisionRequest)message0.obj));
                        break;
                    }
                    case 1: {
                        arr_b = StreamingDrmSessionManager.this.callback.executeKeyRequest(StreamingDrmSessionManager.this.uuid, ((MediaDrm.KeyRequest)message0.obj));
                        break;
                    }
                    default: {
                        throw new RuntimeException();
                    }
                }
            }
            catch(Exception arr_b) {
            }
            StreamingDrmSessionManager.this.postResponseHandler.obtainMessage(message0.what, arr_b).sendToTarget();
        }
    }

    class PostResponseHandler extends Handler {
        public PostResponseHandler(StreamingDrmSessionManager streamingDrmSessionManager0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static final int MSG_KEYS;
    private static final int MSG_PROVISION;
    public static final String PLAYREADY_CUSTOM_DATA_KEY;
    public static final UUID PLAYREADY_UUID;
    public static final UUID WIDEVINE_UUID;
    final MediaDrmCallback callback;
    private final Handler eventHandler;
    private final EventListener eventListener;
    private Exception lastException;
    private MediaCrypto mediaCrypto;
    private final MediaDrm mediaDrm;
    final MediaDrmHandler mediaDrmHandler;
    private int openCount;
    private final HashMap optionalKeyRequestParameters;
    private Handler postRequestHandler;
    final PostResponseHandler postResponseHandler;
    private boolean provisioningInProgress;
    private HandlerThread requestHandlerThread;
    private SchemeInitData schemeInitData;
    private byte[] sessionId;
    private int state;
    final UUID uuid;

    static {
    }

    public StreamingDrmSessionManager(UUID uUID0, Looper looper0, MediaDrmCallback mediaDrmCallback0, HashMap hashMap0, Handler handler0, EventListener streamingDrmSessionManager$EventListener0) throws UnsupportedDrmException {
        this.uuid = uUID0;
        this.callback = mediaDrmCallback0;
        this.optionalKeyRequestParameters = hashMap0;
        this.eventHandler = handler0;
        this.eventListener = streamingDrmSessionManager$EventListener0;
        try {
            this.mediaDrm = new MediaDrm(uUID0);
        }
        catch(UnsupportedSchemeException unsupportedSchemeException0) {
            throw new UnsupportedDrmException(1, unsupportedSchemeException0);
        }
        catch(Exception exception0) {
            throw new UnsupportedDrmException(2, exception0);
        }
        MediaDrmEventListener streamingDrmSessionManager$MediaDrmEventListener0 = new MediaDrmEventListener(this, null);
        this.mediaDrm.setOnEventListener(streamingDrmSessionManager$MediaDrmEventListener0);
        this.mediaDrmHandler = new MediaDrmHandler(this, looper0);
        this.postResponseHandler = new PostResponseHandler(this, looper0);
        this.state = 1;
    }

    static EventListener access$100(StreamingDrmSessionManager streamingDrmSessionManager0) {
    }

    static int access$200(StreamingDrmSessionManager streamingDrmSessionManager0) {
    }

    static int access$302(StreamingDrmSessionManager streamingDrmSessionManager0, int v) {
    }

    static void access$400(StreamingDrmSessionManager streamingDrmSessionManager0) {
    }

    static void access$700(StreamingDrmSessionManager streamingDrmSessionManager0, Object object0) {
    }

    static void access$800(StreamingDrmSessionManager streamingDrmSessionManager0, Object object0) {
    }

    @Override  // com.google.android.exoplayer.drm.DrmSessionManager
    public void close() {
    }

    @Override  // com.google.android.exoplayer.drm.DrmSessionManager
    public final Exception getError() {
    }

    @Override  // com.google.android.exoplayer.drm.DrmSessionManager
    public final MediaCrypto getMediaCrypto() {
    }

    public final byte[] getPropertyByteArray(String s) {
    }

    public final String getPropertyString(String s) {
    }

    @Override  // com.google.android.exoplayer.drm.DrmSessionManager
    public final int getState() {
        return this.state;
    }

    public static StreamingDrmSessionManager newPlayReadyInstance(Looper looper0, MediaDrmCallback mediaDrmCallback0, String s, Handler handler0, EventListener streamingDrmSessionManager$EventListener0) throws UnsupportedDrmException {
    }

    public static StreamingDrmSessionManager newWidevineInstance(Looper looper0, MediaDrmCallback mediaDrmCallback0, HashMap hashMap0, Handler handler0, EventListener streamingDrmSessionManager$EventListener0) throws UnsupportedDrmException {
    }

    private void onError(Exception exception0) {
        this.lastException = exception0;
        Handler handler0 = this.eventHandler;
        if(handler0 != null && this.eventListener != null) {
            handler0.post(new Runnable(exception0) {
                final Exception val$e;

                {
                    StreamingDrmSessionManager.this = streamingDrmSessionManager0;
                    this.val$e = exception0;
                    super();
                }

                @Override
                public void run() {
                }
            });
        }
        if(this.state != 4) {
            this.state = 0;
        }
    }

    private void onKeyResponse(Object object0) {

        class com.google.android.exoplayer.drm.StreamingDrmSessionManager.1 implements Runnable {
            com.google.android.exoplayer.drm.StreamingDrmSessionManager.1(StreamingDrmSessionManager streamingDrmSessionManager0) {
            }

            @Override
            public void run() {
                StreamingDrmSessionManager.access$100(StreamingDrmSessionManager.this).onDrmKeysLoaded();
            }
        }

    }

    private void onKeysError(Exception exception0) {
    }

    private void onProvisionResponse(Object object0) {
    }

    @Override  // com.google.android.exoplayer.drm.DrmSessionManager
    public void open(DrmInitData drmInitData0) {
        int v = this.openCount + 1;
        this.openCount = v;
        if(v != 1) {
            return;
        }
        if(this.postRequestHandler == null) {
            this.requestHandlerThread = new HandlerThread("DrmRequestHandler");
            this.requestHandlerThread.start();
            this.postRequestHandler = new PostRequestHandler(this, this.requestHandlerThread.getLooper());
        }
        if(this.schemeInitData == null) {
            this.schemeInitData = drmInitData0.get(this.uuid);
            if(this.schemeInitData == null) {
                this.onError(new IllegalStateException("Media does not support uuid: " + this.uuid));
                return;
            }
            if(Util.SDK_INT < 21) {
                byte[] arr_b = PsshAtomUtil.parseSchemeSpecificData(this.schemeInitData.data, StreamingDrmSessionManager.WIDEVINE_UUID);
                if(arr_b != null) {
                    this.schemeInitData = new SchemeInitData(this.schemeInitData.mimeType, arr_b);
                }
            }
        }
        this.state = 2;
        this.openInternal(true);
    }

    private void openInternal(boolean z) {
    }

    private void postKeyRequest() {
    }

    private void postProvisionRequest() {
    }

    @Override  // com.google.android.exoplayer.drm.DrmSessionManager
    public boolean requiresSecureDecoderComponent(String s) {
        switch(this.state) {
            case 3: 
            case 4: {
                return this.mediaCrypto.requiresSecureDecoderComponent(s);
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }

    public final void setPropertyByteArray(String s, byte[] arr_b) {
    }

    public final void setPropertyString(String s, String s1) {
    }
}

