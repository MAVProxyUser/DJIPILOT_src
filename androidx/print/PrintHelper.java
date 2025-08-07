package androidx.print;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.CancellationSignal.OnCancelListener;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes.Builder;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter.LayoutResultCallback;
import android.print.PrintDocumentAdapter.WriteResultCallback;
import android.print.PrintDocumentAdapter;
import java.io.FileNotFoundException;

public final class PrintHelper {
    public interface OnPrintFinishCallback {
        void onFinish();
    }

    class PrintBitmapAdapter extends PrintDocumentAdapter {
        final PrintHelper azD;
        private final String azE;
        private final int azF;
        private final OnPrintFinishCallback azG;
        private PrintAttributes azH;
        private final Bitmap mBitmap;

        PrintBitmapAdapter(PrintHelper printHelper0, String s, int v, Bitmap bitmap0, OnPrintFinishCallback printHelper$OnPrintFinishCallback0) {
        }

        @Override  // android.print.PrintDocumentAdapter
        public void onFinish() {
        }

        @Override  // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes printAttributes0, PrintAttributes printAttributes1, CancellationSignal cancellationSignal0, PrintDocumentAdapter.LayoutResultCallback printDocumentAdapter$LayoutResultCallback0, Bundle bundle0) {
        }

        @Override  // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] arr_pageRange, ParcelFileDescriptor parcelFileDescriptor0, CancellationSignal cancellationSignal0, PrintDocumentAdapter.WriteResultCallback printDocumentAdapter$WriteResultCallback0) {
        }
    }

    class PrintUriAdapter extends PrintDocumentAdapter {
        final PrintHelper azD;
        final String azE;
        final int azF;
        final OnPrintFinishCallback azG;
        PrintAttributes azH;
        final Uri azI;
        AsyncTask azJ;
        Bitmap mBitmap;

        PrintUriAdapter(PrintHelper printHelper0, String s, Uri uri0, OnPrintFinishCallback printHelper$OnPrintFinishCallback0, int v) {
        }

        void cancelLoad() {
        }

        @Override  // android.print.PrintDocumentAdapter
        public void onFinish() {
            super.onFinish();
            this.cancelLoad();
            AsyncTask asyncTask0 = this.azJ;
            if(asyncTask0 != null) {
                asyncTask0.cancel(true);
            }
            OnPrintFinishCallback printHelper$OnPrintFinishCallback0 = this.azG;
            if(printHelper$OnPrintFinishCallback0 != null) {
                printHelper$OnPrintFinishCallback0.onFinish();
            }
            Bitmap bitmap0 = this.mBitmap;
            if(bitmap0 != null) {
                bitmap0.recycle();
                this.mBitmap = null;
            }
        }

        @Override  // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes printAttributes0, PrintAttributes printAttributes1, CancellationSignal cancellationSignal0, PrintDocumentAdapter.LayoutResultCallback printDocumentAdapter$LayoutResultCallback0, Bundle bundle0) {

            class androidx.print.PrintHelper.PrintUriAdapter.1 extends AsyncTask {
                final PrintAttributes azK;
                final PrintAttributes azL;
                final PrintDocumentAdapter.LayoutResultCallback azM;
                final PrintUriAdapter azN;
                final CancellationSignal azw;

                androidx.print.PrintHelper.PrintUriAdapter.1(PrintUriAdapter printHelper$PrintUriAdapter0, CancellationSignal cancellationSignal0, PrintAttributes printAttributes0, PrintAttributes printAttributes1, PrintDocumentAdapter.LayoutResultCallback printDocumentAdapter$LayoutResultCallback0) {
                }

                protected Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri[] arr_uri) {
                    try {
                        return this.azN.azD.Wwwwwwwwwwwwwwwwwwwwwww(this.azN.azI);
                    }
                    catch(FileNotFoundException unused_ex) {
                        return null;
                    }
                }

                @Override  // android.os.AsyncTask
                protected Object doInBackground(Object[] arr_object) {
                    return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Uri[])arr_object));
                }

                protected void onCancelled(Bitmap bitmap0) {
                    this.azM.onLayoutCancelled();
                    this.azN.azJ = null;
                }

                @Override  // android.os.AsyncTask
                protected void onCancelled(Object object0) {
                }

                protected void onPostExecute(Bitmap bitmap0) {
                }

                @Override  // android.os.AsyncTask
                protected void onPostExecute(Object object0) {
                    this.onPostExecute(((Bitmap)object0));
                }

                @Override  // android.os.AsyncTask
                protected void onPreExecute() {

                    class androidx.print.PrintHelper.PrintUriAdapter.1.1 implements CancellationSignal.OnCancelListener {
                        final androidx.print.PrintHelper.PrintUriAdapter.1 azO;

                        androidx.print.PrintHelper.PrintUriAdapter.1.1(androidx.print.PrintHelper.PrintUriAdapter.1 printHelper$PrintUriAdapter$10) {
                        }

                        @Override  // android.os.CancellationSignal$OnCancelListener
                        public void onCancel() {
                        }
                    }

                }
            }

        }

        @Override  // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] arr_pageRange, ParcelFileDescriptor parcelFileDescriptor0, CancellationSignal cancellationSignal0, PrintDocumentAdapter.WriteResultCallback printDocumentAdapter$WriteResultCallback0) {
        }
    }

    public static final int COLOR_MODE_COLOR;
    public static final int COLOR_MODE_MONOCHROME;
    private static final String LOG_TAG;
    public static final int ORIENTATION_LANDSCAPE;
    public static final int ORIENTATION_PORTRAIT;
    private static final int azo;
    static final boolean azp;
    static final boolean azq;
    public static final int azr;
    public static final int azs;
    BitmapFactory.Options azt;
    int azu;
    int azv;
    final Context mContext;
    final Object mLock;
    int mOrientation;

    static {
        boolean z = false;
        PrintHelper.azp = Build.VERSION.SDK_INT < 20 || Build.VERSION.SDK_INT > 23;
        if(Build.VERSION.SDK_INT != 23) {
            z = true;
        }
        PrintHelper.azq = z;
    }

    public PrintHelper(Context context0) {
        this.azt = null;
        this.mLock = new Object();
        this.azu = 2;
        this.azv = 2;
        this.mOrientation = 1;
        this.mContext = context0;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0) {
        return bitmap0.getWidth() <= bitmap0.getHeight();
    }

    Bitmap Wwwwwwwwwwwwwwwwwwwwwww(Uri uri0) throws FileNotFoundException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Uri uri0) throws FileNotFoundException {
    }

    static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, int v) {
    }

    private Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, BitmapFactory.Options bitmapFactory$Options0) throws FileNotFoundException {
    }

    static Matrix Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, RectF rectF0, int v2) {
    }

    private static PrintAttributes.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintAttributes printAttributes0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintAttributes printAttributes0, int v, Bitmap bitmap0, ParcelFileDescriptor parcelFileDescriptor0, CancellationSignal cancellationSignal0, PrintDocumentAdapter.WriteResultCallback printDocumentAdapter$WriteResultCallback0) {

        class androidx.print.PrintHelper.1 extends AsyncTask {
            final int azA;
            final ParcelFileDescriptor azB;
            final PrintDocumentAdapter.WriteResultCallback azC;
            final PrintHelper azD;
            final CancellationSignal azw;
            final PrintAttributes azx;
            final Bitmap azy;
            final PrintAttributes azz;

            androidx.print.PrintHelper.1(PrintHelper printHelper0, CancellationSignal cancellationSignal0, PrintAttributes printAttributes0, Bitmap bitmap0, PrintAttributes printAttributes1, int v, ParcelFileDescriptor parcelFileDescriptor0, PrintDocumentAdapter.WriteResultCallback printDocumentAdapter$WriteResultCallback0) {
            }

            protected Throwable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Void[] arr_void) {
            }

            protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
            }

            @Override  // android.os.AsyncTask
            protected Object doInBackground(Object[] arr_object) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Void[])arr_object));
            }

            @Override  // android.os.AsyncTask
            protected void onPostExecute(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0, OnPrintFinishCallback printHelper$OnPrintFinishCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Uri uri0, OnPrintFinishCallback printHelper$OnPrintFinishCallback0) throws FileNotFoundException {
    }

    public void az(int v) {
    }

    public int getColorMode() {
    }

    public int getOrientation() {
    }

    public static boolean ms() {
    }

    public int mt() {
        return this.azu;
    }

    public void setColorMode(int v) {
    }

    public void setOrientation(int v) {
    }
}

