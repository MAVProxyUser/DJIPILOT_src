package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import java.lang.reflect.InvocationTargetException;

public class AppComponentFactory extends android.app.AppComponentFactory {
    public Service Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, String s, Intent intent0) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
    }

    public BroadcastReceiver Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, String s, Intent intent0) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
    }

    public ContentProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, String s) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
    }

    public Activity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, String s, Intent intent0) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
    }

    public Application Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, String s) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        try {
            return (Application)Class.forName(s, false, classLoader0).asSubclass(Application.class).getDeclaredConstructor().newInstance();
        }
        catch(NoSuchMethodException | InvocationTargetException invocationTargetException0) {
            throw new RuntimeException("Couldn\'t call constructor", invocationTargetException0);
        }
    }

    @Override  // android.app.AppComponentFactory
    public final Activity instantiateActivity(ClassLoader classLoader0, String s, Intent intent0) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
    }

    @Override  // android.app.AppComponentFactory
    public final Application instantiateApplication(ClassLoader classLoader0, String s) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
    }

    @Override  // android.app.AppComponentFactory
    public final ContentProvider instantiateProvider(ClassLoader classLoader0, String s) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
    }

    @Override  // android.app.AppComponentFactory
    public final BroadcastReceiver instantiateReceiver(ClassLoader classLoader0, String s, Intent intent0) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
    }

    @Override  // android.app.AppComponentFactory
    public final Service instantiateService(ClassLoader classLoader0, String s, Intent intent0) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
    }
}

