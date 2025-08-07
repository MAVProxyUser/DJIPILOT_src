package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;

public class CrashlyticsNdkRegistrar implements ComponentRegistrar {
    static CrashlyticsNativeComponent access$lambda$0(CrashlyticsNdkRegistrar crashlyticsNdkRegistrar0, ComponentContainer componentContainer0) {
    }

    private CrashlyticsNativeComponent buildCrashlyticsNdk(ComponentContainer componentContainer0) {
        return FirebaseCrashlyticsNdk.create(((Context)componentContainer0.get(Context.class)));
    }

    @Override  // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(new Component[]{Component.builder(CrashlyticsNativeComponent.class).add(Dependency.required(Context.class)).factory(CrashlyticsNdkRegistrar..Lambda.1.lambdaFactory$(this)).eagerInDefaultApp().build(), LibraryVersionComponent.create("fire-cls-ndk", "17.1.1")});
    }
}

