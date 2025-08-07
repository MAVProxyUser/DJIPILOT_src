package com.facebook.stetho;

import android.app.Application;
import android.content.Context;
import com.facebook.stetho.common.Util;
import com.facebook.stetho.dumpapp.DumperPlugin;
import com.facebook.stetho.inspector.console.RuntimeReplFactory;
import com.facebook.stetho.inspector.database.DatabaseFilesProvider;
import com.facebook.stetho.inspector.elements.DocumentProviderFactory;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.module.Database.DatabaseDriver;
import com.facebook.stetho.inspector.protocol.module.DatabaseDriver2;
import com.facebook.stetho.server.SocketHandler;
import com.facebook.stetho.server.SocketHandlerFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Stetho {
    static class BuilderBasedInitializer extends Initializer {
        private final DumperPluginsProvider mDumperPlugins;
        private final InspectorModulesProvider mInspectorModules;

        private BuilderBasedInitializer(InitializerBuilder stetho$InitializerBuilder0) {
        }

        BuilderBasedInitializer(InitializerBuilder stetho$InitializerBuilder0, com.facebook.stetho.Stetho.1 stetho$10) {
            this(stetho$InitializerBuilder0);
        }

        @Override  // com.facebook.stetho.Stetho$Initializer
        protected Iterable getDumperPlugins() {
        }

        @Override  // com.facebook.stetho.Stetho$Initializer
        protected Iterable getInspectorModules() {
        }
    }

    public static final class DefaultDumperPluginsBuilder {
        private final Context mContext;
        private final PluginBuilder mDelegate;

        public DefaultDumperPluginsBuilder(Context context0) {
        }

        public Iterable finish() {
        }

        public DefaultDumperPluginsBuilder provide(DumperPlugin dumperPlugin0) {
        }

        private DefaultDumperPluginsBuilder provideIfDesired(DumperPlugin dumperPlugin0) {
        }

        public DefaultDumperPluginsBuilder remove(String s) {
        }
    }

    public static final class DefaultInspectorModulesBuilder {
        private final Application mContext;
        private List mDatabaseDrivers;
        private DatabaseFilesProvider mDatabaseFilesProvider;
        private final PluginBuilder mDelegate;
        private DocumentProviderFactory mDocumentProvider;
        private boolean mExcludeSqliteDatabaseDriver;
        private RuntimeReplFactory mRuntimeRepl;

        public DefaultInspectorModulesBuilder(Context context0) {
        }

        public DefaultInspectorModulesBuilder databaseFiles(DatabaseFilesProvider databaseFilesProvider0) {
        }

        public DefaultInspectorModulesBuilder documentProvider(DocumentProviderFactory documentProviderFactory0) {
            this.mDocumentProvider = documentProviderFactory0;
            return this;
        }

        public DefaultInspectorModulesBuilder excludeSqliteDatabaseDriver(boolean z) {
        }

        public Iterable finish() {
        }

        public DefaultInspectorModulesBuilder provide(ChromeDevtoolsDomain chromeDevtoolsDomain0) {
        }

        public DefaultInspectorModulesBuilder provideDatabaseDriver(DatabaseDriver database$DatabaseDriver0) {
        }

        public DefaultInspectorModulesBuilder provideDatabaseDriver(DatabaseDriver2 databaseDriver20) {
        }

        private DefaultInspectorModulesBuilder provideIfDesired(ChromeDevtoolsDomain chromeDevtoolsDomain0) {
        }

        @Deprecated
        public DefaultInspectorModulesBuilder remove(String s) {
            this.mDelegate.remove(s);
            return this;
        }

        private DocumentProviderFactory resolveDocumentProvider() {
        }

        public DefaultInspectorModulesBuilder runtimeRepl(RuntimeReplFactory runtimeReplFactory0) {
        }
    }

    public static abstract class Initializer {
        class RealSocketHandlerFactory implements SocketHandlerFactory {
            private RealSocketHandlerFactory(Initializer stetho$Initializer0) {
            }

            RealSocketHandlerFactory(Initializer stetho$Initializer0, com.facebook.stetho.Stetho.1 stetho$10) {
            }

            @Override  // com.facebook.stetho.server.SocketHandlerFactory
            public SocketHandler create() {
            }
        }

        private final Context mContext;

        protected Initializer(Context context0) {
        }

        static Context access$100(Initializer stetho$Initializer0) {
        }

        protected abstract Iterable getDumperPlugins();

        protected abstract Iterable getInspectorModules();

        final void start() {
        }
    }

    public static class InitializerBuilder {
        final Context mContext;
        DumperPluginsProvider mDumperPlugins;
        InspectorModulesProvider mInspectorModules;

        private InitializerBuilder(Context context0) {
        }

        InitializerBuilder(Context context0, com.facebook.stetho.Stetho.1 stetho$10) {
        }

        public Initializer build() {
        }

        public InitializerBuilder enableDumpapp(DumperPluginsProvider dumperPluginsProvider0) {
            this.mDumperPlugins = (DumperPluginsProvider)Util.throwIfNull(dumperPluginsProvider0);
            return this;
        }

        public InitializerBuilder enableWebKitInspector(InspectorModulesProvider inspectorModulesProvider0) {
        }
    }

    static class PluginBuilder {
        private boolean mFinished;
        private final ArrayList mPlugins;
        private final Set mProvidedNames;
        private final Set mRemovedNames;

        private PluginBuilder() {
        }

        PluginBuilder(com.facebook.stetho.Stetho.1 stetho$10) {
        }

        public Iterable finish() {
        }

        public void provide(String s, Object object0) {
        }

        public void provideIfDesired(String s, Object object0) {
            this.throwIfFinished();
            if(!this.mRemovedNames.contains(s) && (this.mProvidedNames.add(s))) {
                this.mPlugins.add(object0);
            }
        }

        public void remove(String s) {
        }

        private void throwIfFinished() {
        }
    }

    public static DumperPluginsProvider defaultDumperPluginsProvider(Context context0) {
        return new DumperPluginsProvider(context0) {
            final Context val$context;

            {
                this.val$context = context0;
                super();
            }

            @Override  // com.facebook.stetho.DumperPluginsProvider
            public Iterable get() {
            }
        };
    }

    public static InspectorModulesProvider defaultInspectorModulesProvider(Context context0) {

        final class com.facebook.stetho.Stetho.3 implements InspectorModulesProvider {
            final Context val$context;

            com.facebook.stetho.Stetho.3(Context context0) {
            }

            @Override  // com.facebook.stetho.InspectorModulesProvider
            public Iterable get() {
            }
        }

    }

    public static void initialize(Initializer stetho$Initializer0) {
    }

    public static void initializeWithDefaults(Context context0) {

        final class com.facebook.stetho.Stetho.1 extends Initializer {
            final Context val$context;

            com.facebook.stetho.Stetho.1(Context context0, Context context1) {
            }

            @Override  // com.facebook.stetho.Stetho$Initializer
            protected Iterable getDumperPlugins() {
            }

            @Override  // com.facebook.stetho.Stetho$Initializer
            protected Iterable getInspectorModules() {
                return new DefaultInspectorModulesBuilder(this.val$context).finish();
            }
        }

    }

    public static InitializerBuilder newInitializerBuilder(Context context0) {
    }
}

