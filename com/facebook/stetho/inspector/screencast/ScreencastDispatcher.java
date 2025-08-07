package com.facebook.stetho.inspector.screencast;

import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Base64OutputStream;
import com.facebook.stetho.common.LogUtil;
import com.facebook.stetho.inspector.elements.android.ActivityTracker;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.protocol.module.Page.ScreencastFrameEvent;
import com.facebook.stetho.inspector.protocol.module.Page.ScreencastFrameEventMetadata;
import com.facebook.stetho.inspector.protocol.module.Page.StartScreencastRequest;
import java.io.ByteArrayOutputStream;

public final class ScreencastDispatcher {
    class BitmapFetchRunnable implements Runnable {
        private BitmapFetchRunnable(ScreencastDispatcher screencastDispatcher0) {
        }

        BitmapFetchRunnable(ScreencastDispatcher screencastDispatcher0, com.facebook.stetho.inspector.screencast.ScreencastDispatcher.1 screencastDispatcher$10) {
        }

        @Override
        public void run() {
        }

        private void updateScreenBitmap() {
        }
    }

    class CancellationRunnable implements Runnable {
        private CancellationRunnable(ScreencastDispatcher screencastDispatcher0) {
        }

        CancellationRunnable(ScreencastDispatcher screencastDispatcher0, com.facebook.stetho.inspector.screencast.ScreencastDispatcher.1 screencastDispatcher$10) {
        }

        @Override
        public void run() {
        }
    }

    class EventDispatchRunnable implements Runnable {
        private Runnable mEndAction;

        private EventDispatchRunnable(ScreencastDispatcher screencastDispatcher0) {
        }

        EventDispatchRunnable(com.facebook.stetho.inspector.screencast.ScreencastDispatcher.1 screencastDispatcher$10) {
        }

        static EventDispatchRunnable access$400(EventDispatchRunnable screencastDispatcher$EventDispatchRunnable0, Runnable runnable0) {
        }

        @Override
        public void run() {
            if((ScreencastDispatcher.access$600(ScreencastDispatcher.this)) && ScreencastDispatcher.access$800(ScreencastDispatcher.this) != null) {
                ScreencastDispatcher.access$1300(ScreencastDispatcher.this).reset();
                Bitmap.CompressFormat bitmap$CompressFormat0 = Bitmap.CompressFormat.valueOf(ScreencastDispatcher.access$900(ScreencastDispatcher.this).format.toUpperCase());
                ScreencastDispatcher.access$800(ScreencastDispatcher.this).compress(bitmap$CompressFormat0, ScreencastDispatcher.access$900(ScreencastDispatcher.this).quality, new Base64OutputStream(ScreencastDispatcher.access$1300(ScreencastDispatcher.this), 0));
                ScreencastDispatcher.access$1400(ScreencastDispatcher.this).data = ScreencastDispatcher.access$1300(ScreencastDispatcher.this).toString();
                ScreencastDispatcher.this.mMetadata.pageScaleFactor = 1;
                ScreencastDispatcher.this.mMetadata.deviceWidth = ScreencastDispatcher.access$800(ScreencastDispatcher.this).getWidth();
                ScreencastDispatcher.this.mMetadata.deviceHeight = ScreencastDispatcher.access$800(ScreencastDispatcher.this).getHeight();
                ScreencastDispatcher.access$1400(ScreencastDispatcher.this).metadata = ScreencastDispatcher.this.mMetadata;
                ScreencastDispatcher.access$1600(ScreencastDispatcher.this).invokeMethod("Page.screencastFrame", ScreencastDispatcher.access$1400(ScreencastDispatcher.this), null);
                ScreencastDispatcher.access$1700(ScreencastDispatcher.this).postDelayed(this.mEndAction, 200L);
            }
        }

        private EventDispatchRunnable withEndAction(Runnable runnable0) {
        }
    }

    private static final long FRAME_DELAY;
    private final ActivityTracker mActivityTracker;
    private Handler mBackgroundHandler;
    private Bitmap mBitmap;
    private final BitmapFetchRunnable mBitmapFetchRunnable;
    private Canvas mCanvas;
    private ScreencastFrameEvent mEvent;
    private final EventDispatchRunnable mEventDispatchRunnable;
    private HandlerThread mHandlerThread;
    private boolean mIsRunning;
    private final Handler mMainHandler;
    private ScreencastFrameEventMetadata mMetadata;
    private JsonRpcPeer mPeer;
    private StartScreencastRequest mRequest;
    private ByteArrayOutputStream mStream;
    private final RectF mTempDst;
    private final RectF mTempSrc;

    static Canvas access$1000(ScreencastDispatcher screencastDispatcher0) {
    }

    static Canvas access$1002(ScreencastDispatcher screencastDispatcher0, Canvas canvas0) {
    }

    static RectF access$1100(ScreencastDispatcher screencastDispatcher0) {
    }

    static RectF access$1200(ScreencastDispatcher screencastDispatcher0) {
    }

    static ByteArrayOutputStream access$1300(ScreencastDispatcher screencastDispatcher0) {
    }

    static ByteArrayOutputStream access$1302(ScreencastDispatcher screencastDispatcher0, ByteArrayOutputStream byteArrayOutputStream0) {
    }

    static ScreencastFrameEvent access$1400(ScreencastDispatcher screencastDispatcher0) {
    }

    static JsonRpcPeer access$1600(ScreencastDispatcher screencastDispatcher0) {
    }

    static Handler access$1700(ScreencastDispatcher screencastDispatcher0) {
        return screencastDispatcher0.mMainHandler;
    }

    static HandlerThread access$1800(ScreencastDispatcher screencastDispatcher0) {
    }

    static HandlerThread access$1802(ScreencastDispatcher screencastDispatcher0, HandlerThread handlerThread0) {
    }

    static BitmapFetchRunnable access$1900(ScreencastDispatcher screencastDispatcher0) {
    }

    static EventDispatchRunnable access$300(ScreencastDispatcher screencastDispatcher0) {
    }

    static Handler access$500(ScreencastDispatcher screencastDispatcher0) {
    }

    static boolean access$600(ScreencastDispatcher screencastDispatcher0) {
    }

    static boolean access$602(ScreencastDispatcher screencastDispatcher0, boolean z) {
    }

    static ActivityTracker access$700(ScreencastDispatcher screencastDispatcher0) {
        return screencastDispatcher0.mActivityTracker;
    }

    static Bitmap access$800(ScreencastDispatcher screencastDispatcher0) {
    }

    static Bitmap access$802(ScreencastDispatcher screencastDispatcher0, Bitmap bitmap0) {
    }

    static StartScreencastRequest access$900(ScreencastDispatcher screencastDispatcher0) {
    }

    public void startScreencast(JsonRpcPeer jsonRpcPeer0, StartScreencastRequest page$StartScreencastRequest0) {
        LogUtil.d("Starting screencast");
        this.mRequest = page$StartScreencastRequest0;
        this.mHandlerThread = new HandlerThread("Screencast Thread");
        this.mHandlerThread.start();
        this.mPeer = jsonRpcPeer0;
        this.mIsRunning = true;
        this.mStream = new ByteArrayOutputStream();
        this.mBackgroundHandler = new Handler(this.mHandlerThread.getLooper());
        this.mMainHandler.postDelayed(this.mBitmapFetchRunnable, 200L);
    }

    public void stopScreencast() {
    }

    class com.facebook.stetho.inspector.screencast.ScreencastDispatcher.1 {
    }

}

