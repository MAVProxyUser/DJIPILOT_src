package com.google.android.gms.common.internal;

public final class ServiceSpecificExtraArgs {
    public interface CastExtraArgs {
        public static final String LISTENER;

    }

    public interface GamesExtraArgs {
        public static final String DESIRED_LOCALE;
        public static final String GAME_PACKAGE_NAME;
        public static final String SIGNIN_OPTIONS;
        public static final String WINDOW_TOKEN;

    }

    public interface PlusExtraArgs {
        public static final String PLUS_AUTH_PACKAGE;

    }

}

