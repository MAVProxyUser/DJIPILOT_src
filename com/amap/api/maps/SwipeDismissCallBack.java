package com.amap.api.maps;

import android.view.View;

public class SwipeDismissCallBack implements DismissCallbacks {
    SwipeDismissView a;

    public SwipeDismissCallBack(SwipeDismissView swipeDismissView0) {
    }

    @Override  // com.amap.api.maps.SwipeDismissTouchListener$DismissCallbacks
    public boolean canDismiss(Object object0) {
        return true;
    }

    @Override  // com.amap.api.maps.SwipeDismissTouchListener$DismissCallbacks
    public void onDismiss(View view0, Object object0) {
    }

    @Override  // com.amap.api.maps.SwipeDismissTouchListener$DismissCallbacks
    public void onNotifySwipe() {
    }
}

