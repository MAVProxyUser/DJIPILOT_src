package com.secneo.apkwrapper;

import android.app.Activity;
import android.app.AppComponentFactory;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import android.content.pm.ApplicationInfo;

public final class AP extends AppComponentFactory {
    private AppComponentFactory a;

    private AppComponentFactory a(ClassLoader classLoader0) {
    }

    private static boolean a() {
    }

    public void a(AppComponentFactory appComponentFactory0) {
    }

    @Override  // android.app.AppComponentFactory
    public Activity instantiateActivity(ClassLoader classLoader0, String s, Intent intent0) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
    }

    @Override  // android.app.AppComponentFactory
    public Application instantiateApplication(ClassLoader classLoader0, String s) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
    }

    @Override  // android.app.AppComponentFactory
    public ClassLoader instantiateClassLoader(ClassLoader classLoader0, ApplicationInfo applicationInfo0) {
    }

    @Override  // android.app.AppComponentFactory
    public ContentProvider instantiateProvider(ClassLoader classLoader0, String s) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
    }

    @Override  // android.app.AppComponentFactory
    public BroadcastReceiver instantiateReceiver(ClassLoader classLoader0, String s, Intent intent0) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        if(AP.a()) {
            AW.a();
            AppComponentFactory ex1 = this.a(classLoader0);
            this.a(ex1);
            return ex1 == null ? super.instantiateReceiver(classLoader0, s, intent0) : ex1.instantiateReceiver(classLoader0, s, intent0);
        }
        return super.instantiateReceiver(classLoader0, s, intent0);
    }

    @Override  // android.app.AppComponentFactory
    public Service instantiateService(ClassLoader classLoader0, String s, Intent intent0) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
    }
}

