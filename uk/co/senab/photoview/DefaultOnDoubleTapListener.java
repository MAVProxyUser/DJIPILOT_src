package uk.co.senab.photoview;

import android.view.GestureDetector.OnDoubleTapListener;
import android.view.MotionEvent;

public class DefaultOnDoubleTapListener implements GestureDetector.OnDoubleTapListener {
    private PhotoViewAttacher nKk;

    public DefaultOnDoubleTapListener(PhotoViewAttacher photoViewAttacher0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoViewAttacher photoViewAttacher0) {
    }

    @Override  // android.view.GestureDetector$OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent0) {
        PhotoViewAttacher photoViewAttacher0 = this.nKk;
        if(photoViewAttacher0 == null) {
            return false;
        }
        try {
            float f = photoViewAttacher0.getScale();
            float f1 = motionEvent0.getX();
            float f2 = motionEvent0.getY();
            if((f < this.nKk.getMediumScale())) {
                this.nKk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nKk.getMediumScale(), f1, f2, true);
                return true;
            }
            if(((f >= this.nKk.getMediumScale())) && ((f < this.nKk.getMaximumScale()))) {
                this.nKk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nKk.getMaximumScale(), f1, f2, true);
                return true;
            }
            this.nKk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nKk.getMinimumScale(), f1, f2, true);
        }
        catch(ArrayIndexOutOfBoundsException unused_ex) {
        }
        return true;
    }

    @Override  // android.view.GestureDetector$OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.GestureDetector$OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
    }
}

