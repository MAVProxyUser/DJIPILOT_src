package com.mapbox.mapboxsdk.location;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.mapbox.mapboxsdk.maps.MapboxMap.CancelableCallback;

class MapboxCameraAnimatorAdapter extends MapboxFloatAnimator {
    final class MapboxAnimatorListener extends AnimatorListenerAdapter {
        final MapboxCameraAnimatorAdapter ifB;

        private MapboxAnimatorListener(MapboxCameraAnimatorAdapter mapboxCameraAnimatorAdapter0) {
        }

        MapboxAnimatorListener(MapboxCameraAnimatorAdapter mapboxCameraAnimatorAdapter0, com.mapbox.mapboxsdk.location.MapboxCameraAnimatorAdapter.1 mapboxCameraAnimatorAdapter$10) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationCancel(Animator animator0) {
            if(this.ifB.ifA != null) {
                this.ifB.ifA.onCancel();
            }
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }
    }

    private final CancelableCallback ifA;

    MapboxCameraAnimatorAdapter(Float[] arr_float, AnimationsValueChangeListener mapboxAnimator$AnimationsValueChangeListener0, CancelableCallback mapboxMap$CancelableCallback0) {
    }

    class com.mapbox.mapboxsdk.location.MapboxCameraAnimatorAdapter.1 {
    }

}

