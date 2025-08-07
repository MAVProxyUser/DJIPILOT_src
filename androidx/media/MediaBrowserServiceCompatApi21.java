package androidx.media;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.service.media.MediaBrowserService.BrowserRoot;
import android.service.media.MediaBrowserService.Result;
import android.service.media.MediaBrowserService;
import java.util.List;

class MediaBrowserServiceCompatApi21 {
    static class BrowserRoot {
        final Bundle mExtras;
        final String mRootId;

        BrowserRoot(String s, Bundle bundle0) {
            this.mRootId = s;
            this.mExtras = bundle0;
        }
    }

    static class MediaBrowserServiceAdaptor extends MediaBrowserService {
        final ServiceCompatProxy avf;

        MediaBrowserServiceAdaptor(Context context0, ServiceCompatProxy mediaBrowserServiceCompatApi21$ServiceCompatProxy0) {
        }

        @Override  // android.service.media.MediaBrowserService
        public MediaBrowserService.BrowserRoot onGetRoot(String s, int v, Bundle bundle0) {
        }

        @Override  // android.service.media.MediaBrowserService
        public void onLoadChildren(String s, MediaBrowserService.Result mediaBrowserService$Result0) {
        }
    }

    static class ResultWrapper {
        MediaBrowserService.Result avg;

        ResultWrapper(MediaBrowserService.Result mediaBrowserService$Result0) {
        }

        List Wwwwwwwwwwwwwwwwwwwww(List list0) {
        }

        public void detach() {
        }

        public void sendResult(Object object0) {
        }
    }

    public interface ServiceCompatProxy {
        BrowserRoot Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, int arg2, Bundle arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, ResultWrapper arg2);
    }

    public static void Kkkkkkkkkkkkkkkkk(Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
    }

    public static IBinder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Intent intent0) {
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ServiceCompatProxy mediaBrowserServiceCompatApi21$ServiceCompatProxy0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s) {
    }
}

