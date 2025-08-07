package com.dji.mobileinfra.cloudcontrol;

import java.util.concurrent.Executor;

public class CloudControl {
    private final b hgA;
    private static volatile CloudControl hgB;
    private final a hgC;
    private volatile CloudControlConfiguration hgw;
    private final com.dji.mobileinfra.cloudcontrol.a hgx;
    private final Cache hgy;
    private final Executor hgz;

    CloudControl(com.dji.mobileinfra.cloudcontrol.a a0, Cache cache0, Executor executor0, b b0, a cloudControlConfiguration$a0) {
    }

    static CloudControlConfiguration Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CloudControl cloudControl0) throws ParseError {
    }

    static a Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CloudControl cloudControl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CloudControlConfiguration cloudControlConfiguration0) {
    }

    static com.dji.mobileinfra.cloudcontrol.a Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CloudControl cloudControl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CloudControlConfiguration cloudControlConfiguration0) {
    }

    static b Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CloudControl cloudControl0) {
        return cloudControl0.hgA;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CloudControl cloudControl0, CloudControlConfiguration cloudControlConfiguration0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CloudControlBuilder cloudControlBuilder0) {
        Class class0 = CloudControl.class;
        synchronized(class0) {
            if(CloudControl.hgB != null) {
                throw new IllegalStateException("CloudControl has been initialized!");
            }
            CloudControl.hgB = cloudControlBuilder0.bYR();
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback callback0) {

        class com.dji.mobileinfra.cloudcontrol.CloudControl.2 implements Runnable {
            final Callback hgG;
            final CloudControl hgH;

            com.dji.mobileinfra.cloudcontrol.CloudControl.2(CloudControl cloudControl0, Callback callback0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestBuilder requestBuilder0, Callback callback0) {

        class com.dji.mobileinfra.cloudcontrol.CloudControl.1 implements Runnable {
            final RequestBuilder hgD;
            final Callback hgE;
            final CloudControl hgF;

            com.dji.mobileinfra.cloudcontrol.CloudControl.1(CloudControl cloudControl0, RequestBuilder requestBuilder0, Callback callback0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void a(Runnable runnable0) {
    }

    public CloudControlConfiguration bYO() {
        return this.hgw;
    }

    private CloudControlConfiguration bYP() throws ParseError {
    }

    public static CloudControl bYQ() {
    }
}

