package com.facebook.stetho.inspector.database;

import android.net.Uri;

public class ContentProviderSchema {
    public static class Builder {
        private Table mTable;

        static Table access$000(Builder contentProviderSchema$Builder0) {
        }

        public ContentProviderSchema build() {
        }

        public Builder table(Table contentProviderSchema$Table0) {
        }
    }

    public static class Table {
        public static class com.facebook.stetho.inspector.database.ContentProviderSchema.Table.Builder {
            private String[] mProjection;
            private String mTableName;
            private Uri mUri;

            static Uri access$500(com.facebook.stetho.inspector.database.ContentProviderSchema.Table.Builder contentProviderSchema$Table$Builder0) {
            }

            static String[] access$600(com.facebook.stetho.inspector.database.ContentProviderSchema.Table.Builder contentProviderSchema$Table$Builder0) {
            }

            static String access$700(com.facebook.stetho.inspector.database.ContentProviderSchema.Table.Builder contentProviderSchema$Table$Builder0) {
            }

            public Table build() {
            }

            public com.facebook.stetho.inspector.database.ContentProviderSchema.Table.Builder name(String s) {
                this.mTableName = s;
                return this;
            }

            public com.facebook.stetho.inspector.database.ContentProviderSchema.Table.Builder projection(String[] arr_s) {
            }

            public com.facebook.stetho.inspector.database.ContentProviderSchema.Table.Builder uri(Uri uri0) {
            }
        }

        private String[] mProjection;
        private String mTableName;
        private Uri mUri;

        private Table(com.facebook.stetho.inspector.database.ContentProviderSchema.Table.Builder contentProviderSchema$Table$Builder0) {
        }

        Table(com.facebook.stetho.inspector.database.ContentProviderSchema.Table.Builder contentProviderSchema$Table$Builder0, com.facebook.stetho.inspector.database.ContentProviderSchema.1 contentProviderSchema$10) {
        }

        static String access$100(Table contentProviderSchema$Table0) {
        }

        static Uri access$200(Table contentProviderSchema$Table0) {
            return contentProviderSchema$Table0.mUri;
        }

        static String[] access$300(Table contentProviderSchema$Table0) {
            return contentProviderSchema$Table0.mProjection;
        }
    }

    private final String[] mProjection;
    private final String mTableName;
    private final Uri mUri;

    private ContentProviderSchema(Builder contentProviderSchema$Builder0) {
    }

    ContentProviderSchema(Builder contentProviderSchema$Builder0, com.facebook.stetho.inspector.database.ContentProviderSchema.1 contentProviderSchema$10) {
    }

    public String[] getProjection() {
    }

    public String getTableName() {
        return this.mTableName;
    }

    public Uri getUri() {
        return this.mUri;
    }

    class com.facebook.stetho.inspector.database.ContentProviderSchema.1 {
    }

}

