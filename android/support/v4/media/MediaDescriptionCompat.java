package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;

public final class MediaDescriptionCompat implements Parcelable {
    public static final class Builder {
        private CharSequence mDescription;
        private Bundle mExtras;
        private Bitmap mIcon;
        private Uri mIconUri;
        private String mMediaId;
        private Uri mMediaUri;
        private CharSequence mSubtitle;
        private CharSequence mTitle;

        public MediaDescriptionCompat build() {
        }

        public Builder setDescription(CharSequence charSequence0) {
        }

        public Builder setExtras(Bundle bundle0) {
            this.mExtras = bundle0;
            return this;
        }

        public Builder setIconBitmap(Bitmap bitmap0) {
            this.mIcon = bitmap0;
            return this;
        }

        public Builder setIconUri(Uri uri0) {
        }

        public Builder setMediaId(String s) {
        }

        public Builder setMediaUri(Uri uri0) {
        }

        public Builder setSubtitle(CharSequence charSequence0) {
        }

        public Builder setTitle(CharSequence charSequence0) {
        }
    }

    public static final long BT_FOLDER_TYPE_ALBUMS;
    public static final long BT_FOLDER_TYPE_ARTISTS;
    public static final long BT_FOLDER_TYPE_GENRES;
    public static final long BT_FOLDER_TYPE_MIXED;
    public static final long BT_FOLDER_TYPE_PLAYLISTS;
    public static final long BT_FOLDER_TYPE_TITLES;
    public static final long BT_FOLDER_TYPE_YEARS;
    public static final Parcelable.Creator CREATOR;
    public static final String DESCRIPTION_KEY_MEDIA_URI;
    public static final String DESCRIPTION_KEY_NULL_BUNDLE_FLAG;
    public static final String EXTRA_BT_FOLDER_TYPE;
    public static final String EXTRA_DOWNLOAD_STATUS;
    public static final long STATUS_DOWNLOADED;
    public static final long STATUS_DOWNLOADING;
    public static final long STATUS_NOT_DOWNLOADED;
    private final CharSequence mDescription;
    private Object mDescriptionObj;
    private final Bundle mExtras;
    private final Bitmap mIcon;
    private final Uri mIconUri;
    private final String mMediaId;
    private final Uri mMediaUri;
    private final CharSequence mSubtitle;
    private final CharSequence mTitle;

    static {
    }

    MediaDescriptionCompat(Parcel parcel0) {
        this.mMediaId = parcel0.readString();
        this.mTitle = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel0);
        this.mSubtitle = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel0);
        this.mDescription = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel0);
        ClassLoader classLoader0 = this.getClass().getClassLoader();
        this.mIcon = (Bitmap)parcel0.readParcelable(classLoader0);
        this.mIconUri = (Uri)parcel0.readParcelable(classLoader0);
        this.mExtras = parcel0.readBundle(classLoader0);
        this.mMediaUri = (Uri)parcel0.readParcelable(classLoader0);
    }

    MediaDescriptionCompat(String s, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, Bitmap bitmap0, Uri uri0, Bundle bundle0, Uri uri1) {
        this.mMediaId = s;
        this.mTitle = charSequence0;
        this.mSubtitle = charSequence1;
        this.mDescription = charSequence2;
        this.mIcon = bitmap0;
        this.mIconUri = uri0;
        this.mExtras = bundle0;
        this.mMediaUri = uri1;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public static MediaDescriptionCompat fromMediaDescription(Object object0) {
        Uri uri0;
        MediaDescriptionCompat mediaDescriptionCompat0 = null;
        if(object0 != null && Build.VERSION.SDK_INT >= 21) {
            Builder mediaDescriptionCompat$Builder0 = new Builder();
            mediaDescriptionCompat$Builder0.setMediaId(MediaDescriptionCompatApi21.getMediaId(object0));
            mediaDescriptionCompat$Builder0.setTitle(MediaDescriptionCompatApi21.getTitle(object0));
            mediaDescriptionCompat$Builder0.setSubtitle(MediaDescriptionCompatApi21.getSubtitle(object0));
            mediaDescriptionCompat$Builder0.setDescription(MediaDescriptionCompatApi21.getDescription(object0));
            mediaDescriptionCompat$Builder0.setIconBitmap(MediaDescriptionCompatApi21.getIconBitmap(object0));
            mediaDescriptionCompat$Builder0.setIconUri(MediaDescriptionCompatApi21.getIconUri(object0));
            Bundle bundle0 = MediaDescriptionCompatApi21.getExtras(object0);
            if(bundle0 == null) {
                uri0 = null;
            }
            else {
                MediaSessionCompat.ensureClassLoader(bundle0);
                uri0 = (Uri)bundle0.getParcelable("android.support.v4.media.description.MEDIA_URI");
            }
            if(uri0 == null) {
                mediaDescriptionCompat0 = bundle0;
            }
            else if(!bundle0.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundle0.size() != 2) {
                bundle0.remove("android.support.v4.media.description.MEDIA_URI");
                bundle0.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                mediaDescriptionCompat0 = bundle0;
            }
            mediaDescriptionCompat$Builder0.setExtras(((Bundle)mediaDescriptionCompat0));
            if(uri0 != null) {
                mediaDescriptionCompat$Builder0.setMediaUri(uri0);
            }
            else if(Build.VERSION.SDK_INT >= 23) {
                mediaDescriptionCompat$Builder0.setMediaUri(MediaDescriptionCompatApi23.getMediaUri(object0));
            }
            mediaDescriptionCompat0 = mediaDescriptionCompat$Builder0.build();
            mediaDescriptionCompat0.mDescriptionObj = object0;
        }
        return mediaDescriptionCompat0;
    }

    public CharSequence getDescription() {
        return this.mDescription;
    }

    public Bundle getExtras() {
    }

    public Bitmap getIconBitmap() {
        return this.mIcon;
    }

    public Uri getIconUri() {
        return this.mIconUri;
    }

    public Object getMediaDescription() {
    }

    public String getMediaId() {
    }

    public Uri getMediaUri() {
    }

    public CharSequence getSubtitle() {
        return this.mSubtitle;
    }

    public CharSequence getTitle() {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        if(Build.VERSION.SDK_INT < 21) {
            parcel0.writeString(this.mMediaId);
            TextUtils.writeToParcel(this.mTitle, parcel0, v);
            TextUtils.writeToParcel(this.mSubtitle, parcel0, v);
            TextUtils.writeToParcel(this.mDescription, parcel0, v);
            parcel0.writeParcelable(this.mIcon, v);
            parcel0.writeParcelable(this.mIconUri, v);
            parcel0.writeBundle(this.mExtras);
            parcel0.writeParcelable(this.mMediaUri, v);
            return;
        }
        MediaDescriptionCompatApi21.writeToParcel(this.getMediaDescription(), parcel0, v);
    }

    final class android.support.v4.media.MediaDescriptionCompat.1 implements Parcelable.Creator {
        public MediaDescriptionCompat createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public MediaDescriptionCompat[] newArray(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

