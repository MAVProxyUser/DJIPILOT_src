package androidx.media;

import android.content.Context;
import android.os.Bundle;
import android.service.media.MediaBrowserService.Result;
import android.service.media.MediaBrowserService;
import java.lang.reflect.Field;
import java.util.List;

class MediaBrowserServiceCompatApi26 {
    static class MediaBrowserServiceAdaptor extends androidx.media.MediaBrowserServiceCompatApi23.MediaBrowserServiceAdaptor {
        MediaBrowserServiceAdaptor(Context context0, ServiceCompatProxy mediaBrowserServiceCompatApi26$ServiceCompatProxy0) {
        }

        @Override  // android.service.media.MediaBrowserService
        public void onLoadChildren(String s, MediaBrowserService.Result mediaBrowserService$Result0, Bundle bundle0) {
        }
    }

    static class ResultWrapper {
        MediaBrowserService.Result avg;

        ResultWrapper(MediaBrowserService.Result mediaBrowserService$Result0) {
        }

        List Wwwwwwwwwwwwwwwwwwwww(List list0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v) {
        }

        public void detach() {
        }
    }

    public interface ServiceCompatProxy extends androidx.media.MediaBrowserServiceCompatApi23.ServiceCompatProxy {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, ResultWrapper arg2, Bundle arg3);
    }

    private static final String TAG;
    static Field avh;

    static {
    }

    public static Bundle Kkkkkkkkkkkkkkkk(Object object0) {
        return ((MediaBrowserService)object0).getBrowserRootHints();
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ServiceCompatProxy mediaBrowserServiceCompatApi26$ServiceCompatProxy0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, Bundle bundle0) {
    }
}

