package dji.internal.analytics.listener;

import dji.common.flightcontroller.FlightControllerState;

public class ProductLifecycleListener {
    private static boolean isAnalyticsEnabled;
    private static ProductLifecycleListener ourInstance;

    static {
    }

    public void flightControllerStateChanged(FlightControllerState flightControllerState0) {

        class dji.internal.analytics.listener.ProductLifecycleListener.2 implements Runnable {
            final FlightControllerState val$currentState;

            dji.internal.analytics.listener.ProductLifecycleListener.2(ProductLifecycleListener productLifecycleListener0, FlightControllerState flightControllerState0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static ProductLifecycleListener getInstance() {
        return ProductLifecycleListener.ourInstance;
    }

    public void refreshProductConnectionStatus(boolean z) {

        class dji.internal.analytics.listener.ProductLifecycleListener.1 implements Runnable {
            final boolean val$isConnected;

            dji.internal.analytics.listener.ProductLifecycleListener.1(boolean z) {
                ProductLifecycleListener.this = productLifecycleListener0;
                this.val$isConnected = z;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public void setIsAnalyticsEnable(boolean z) {
    }
}

