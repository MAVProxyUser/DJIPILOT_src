package com.mapbox.mapboxsdk.maps;

import android.view.KeyEvent;
import android.view.MotionEvent;

final class MapKeyListener {
    class TrackballLongPressTimeOut implements Runnable {
        private boolean cancelled;
        final MapKeyListener iih;

        TrackballLongPressTimeOut(MapKeyListener mapKeyListener0) {
        }

        public void cancel() {
            this.cancelled = true;
        }

        @Override
        public void run() {
        }
    }

    private final Transform ibD;
    private final UiSettings ihw;
    private final MapGestureDetector iif;
    private TrackballLongPressTimeOut iig;

    MapKeyListener(Transform transform0, UiSettings uiSettings0, MapGestureDetector mapGestureDetector0) {
        this.ibD = transform0;
        this.ihw = uiSettings0;
        this.iif = mapGestureDetector0;
    }

    static MapGestureDetector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapKeyListener mapKeyListener0) {
    }

    static TrackballLongPressTimeOut Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapKeyListener mapKeyListener0, TrackballLongPressTimeOut mapKeyListener$TrackballLongPressTimeOut0) {
    }

    static UiSettings Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapKeyListener mapKeyListener0) {
    }

    boolean onKeyDown(int v, KeyEvent keyEvent0) {
        double f = keyEvent0.getRepeatCount() < 5 ? 10.0 : 50.0;
        if(v != 66) {
            switch(v) {
                case 19: {
                    if(!this.ihw.isScrollGesturesEnabled()) {
                        return false;
                    }
                    this.ibD.cux();
                    this.ibD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0.0, f, 0L);
                    return true;
                }
                case 20: {
                    if(!this.ihw.isScrollGesturesEnabled()) {
                        return false;
                    }
                    this.ibD.cux();
                    this.ibD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0.0, -f, 0L);
                    return true;
                }
                case 21: {
                    if(!this.ihw.isScrollGesturesEnabled()) {
                        return false;
                    }
                    this.ibD.cux();
                    this.ibD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, 0.0, 0L);
                    return true;
                }
                case 22: {
                    if(!this.ihw.isScrollGesturesEnabled()) {
                        return false;
                    }
                    this.ibD.cux();
                    this.ibD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-f, 0.0, 0L);
                    return true;
                }
                case 23: {
                    break;
                }
                default: {
                    return false;
                }
            }
        }
        keyEvent0.startTracking();
        return true;
    }

    boolean onKeyLongPress(int v, KeyEvent keyEvent0) {
    }

    boolean onKeyUp(int v, KeyEvent keyEvent0) {
    }

    boolean onTrackballEvent(MotionEvent motionEvent0) {
    }
}

