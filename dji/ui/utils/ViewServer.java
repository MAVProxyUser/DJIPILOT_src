package dji.ui.utils;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewDebug;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Method;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ViewServer implements Runnable {
    static class NoopViewServer extends ViewServer {
        private NoopViewServer() {
        }

        NoopViewServer(dji.ui.utils.ViewServer.1 viewServer$10) {
        }

        @Override  // dji.ui.utils.ViewServer
        public void Kkkkkk(Activity activity0) {
        }

        @Override  // dji.ui.utils.ViewServer
        public void Kkkkkkk(Activity activity0) {
        }

        @Override  // dji.ui.utils.ViewServer
        public void Kkkkkkkk(Activity activity0) {
        }

        @Override  // dji.ui.utils.ViewServer
        public void Wwwwwwwwwwwwwwwwwwwwwwwww(View view0, String s) {
        }

        @Override  // dji.ui.utils.ViewServer
        public void cp(View view0) {
        }

        @Override  // dji.ui.utils.ViewServer
        public void cq(View view0) {
        }

        @Override  // dji.ui.utils.ViewServer
        public boolean isRunning() {
            return false;
        }

        @Override  // dji.ui.utils.ViewServer
        public void run() {
        }

        @Override  // dji.ui.utils.ViewServer
        public boolean start() throws IOException {
        }

        @Override  // dji.ui.utils.ViewServer
        public boolean stop() {
        }
    }

    static class UncloseableOutputStream extends OutputStream {
        private final OutputStream mTF;

        UncloseableOutputStream(OutputStream outputStream0) {
        }

        @Override
        public void close() throws IOException {
        }

        @Override
        public boolean equals(Object object0) {
            return this.mTF.equals(object0);
        }

        @Override
        public void flush() throws IOException {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }

        @Override
        public void write(int v) throws IOException {
        }

        @Override
        public void write(byte[] arr_b) throws IOException {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
            this.mTF.write(arr_b, v, v1);
        }
    }

    class ViewServerWorker implements WindowListener, Runnable {
        private Socket mTG;
        private boolean mTH;
        private boolean mTI;
        private final Object[] mTJ;
        final ViewServer mTK;

        public ViewServerWorker(ViewServer viewServer0, Socket socket0) {
        }

        private View Vu(int v) {
            View view0;
            if(v == -1) {
                ViewServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mTK).readLock().lock();
                ViewServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mTK).readLock().unlock();
                return ViewServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mTK);
            }
            ViewServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mTK).readLock().lock();
            try {
                Iterator iterator0 = ViewServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mTK).entrySet().iterator();
                while(true) {
                label_6:
                    if(!iterator0.hasNext()) {
                        goto label_17;
                    }
                    Object object0 = iterator0.next();
                    Map.Entry map$Entry0 = (Map.Entry)object0;
                    if(System.identityHashCode(map$Entry0.getKey()) != v) {
                        goto label_6;
                    }
                    view0 = (View)map$Entry0.getKey();
                    break;
                }
            }
            catch(Throwable throwable0) {
                ViewServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mTK).readLock().unlock();
                throw throwable0;
            }
            ViewServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mTK).readLock().unlock();
            return view0;
        label_17:
            ViewServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mTK).readLock().unlock();
            return null;
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Socket socket0) {
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Socket socket0) {
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Socket socket0, String s, String s1) {
            BufferedWriter bufferedWriter1;
            BufferedWriter bufferedWriter0 = null;
            try {
                int v = s1.indexOf(0x20) == -1 ? s1.length() : s1.indexOf(0x20);
                int v1 = (int)Long.parseLong(s1.substring(0, v), 16);
                s1 = v >= s1.length() ? "" : s1.substring(v + 1);
                View view0 = this.Vu(v1);
                if(view0 == null) {
                    return false;
                }
                Method method0 = ViewDebug.class.getDeclaredMethod("dispatchCommand", View.class, String.class, String.class, OutputStream.class);
                method0.setAccessible(true);
                method0.invoke(null, view0, s, s1, new UncloseableOutputStream(socket0.getOutputStream()));
                if(socket0.isOutputShutdown()) {
                    goto label_35;
                }
                else {
                    bufferedWriter1 = new BufferedWriter(new OutputStreamWriter(socket0.getOutputStream()));
                    goto label_15;
                }
                goto label_36;
            }
            catch(Exception exception0) {
                goto label_21;
                try {
                label_15:
                    bufferedWriter1.write("DONE\n");
                    bufferedWriter1.flush();
                    goto label_36;
                }
                catch(Exception exception0) {
                    bufferedWriter0 = bufferedWriter1;
                    try {
                    label_21:
                        Log.w("ViewServer", "Could not send command " + s + " with parameters " + s1, exception0);
                    }
                    catch(Throwable throwable0) {
                        goto label_31;
                    }
                    if(bufferedWriter0 == null) {
                        return false;
                    }
                    try {
                        bufferedWriter0.close();
                    }
                    catch(IOException unused_ex) {
                    }
                    return false;
                }
                catch(Throwable throwable0) {
                    bufferedWriter0 = bufferedWriter1;
                }
            }
            catch(Throwable throwable0) {
            }
        label_31:
            if(bufferedWriter0 != null) {
                try {
                    bufferedWriter0.close();
                }
                catch(IOException unused_ex) {
                }
            }
            throw throwable0;
        label_35:
            bufferedWriter1 = null;
        label_36:
            if(bufferedWriter1 != null) {
                try {
                    bufferedWriter1.close();
                    return true;
                }
                catch(IOException unused_ex) {
                    return false;
                }
            }
            return true;
        }

        @Override  // dji.ui.utils.ViewServer$WindowListener
        public void ect() {
            Object[] arr_object = this.mTJ;
            synchronized(arr_object) {
                this.mTH = true;
                this.mTJ.notifyAll();
                return;
            }
        }

        @Override  // dji.ui.utils.ViewServer$WindowListener
        public void ecu() {
        }

        private boolean ecv() {
        }

        @Override
        public void run() {
        }
    }

    interface WindowListener {
        void ect();

        void ecu();
    }

    private static final String LOG_TAG;
    private final int liI;
    private final List mListeners;
    private final HashMap mTA;
    private final ReentrantReadWriteLock mTB;
    private View mTC;
    private final ReentrantReadWriteLock mTD;
    private static ViewServer mTE;
    private static final int mTn;
    private static final int mTo;
    private static final String mTp;
    private static final String mTq;
    private static final String mTr;
    private static final String mTs;
    private static final String mTt;
    private static final String mTu;
    private static final String mTv;
    private static final String mTw;
    private ServerSocket mTx;
    private Thread mTy;
    private ExecutorService mTz;

    private ViewServer() {
        this.mListeners = new CopyOnWriteArrayList();
        this.mTA = new HashMap();
        this.mTB = new ReentrantReadWriteLock();
        this.mTD = new ReentrantReadWriteLock();
        this.liI = -1;
    }

    private ViewServer(int v) {
    }

    ViewServer(dji.ui.utils.ViewServer.1 viewServer$10) {
    }

    public void Kkkkkk(Activity activity0) {
    }

    public void Kkkkkkk(Activity activity0) {
        this.cp(activity0.getWindow().getDecorView());
    }

    public void Kkkkkkkk(Activity activity0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(View view0, String s) {
    }

    static ReentrantReadWriteLock Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewServer viewServer0) {
    }

    static HashMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewServer viewServer0) {
        return viewServer0.mTA;
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewServer viewServer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WindowListener viewServer$WindowListener0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewServer viewServer0, WindowListener viewServer$WindowListener0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Socket socket0, String s) {
        return ViewServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(socket0, s);
    }

    static ReentrantReadWriteLock Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewServer viewServer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WindowListener viewServer$WindowListener0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewServer viewServer0, WindowListener viewServer$WindowListener0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Socket socket0, String s) {
    }

    public void cp(View view0) {
    }

    public void cq(View view0) {
    }

    public static ViewServer du(Context context0) {
    }

    private void ecr() {
        for(Object object0: this.mListeners) {
            ((WindowListener)object0).ect();
        }
    }

    private void ecs() {
    }

    public boolean isRunning() {
    }

    @Override
    public void run() {
    }

    public boolean start() throws IOException {
    }

    public boolean stop() {
    }

    class dji.ui.utils.ViewServer.1 {
    }

}

