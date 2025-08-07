package android.support.v4.media;

import android.graphics.Bitmap;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.collection.ArrayMap;
import java.util.Set;

public final class MediaMetadataCompat implements Parcelable {
    public @interface BitmapKey {
    }

    public static final class Builder {
        private final Bundle mBundle;

        public Builder() {
        }

        public Builder(MediaMetadataCompat mediaMetadataCompat0) {
            this.mBundle = new Bundle(mediaMetadataCompat0.mBundle);
            MediaSessionCompat.ensureClassLoader(this.mBundle);
        }

        public Builder(MediaMetadataCompat mediaMetadataCompat0, int v) {
        }

        public MediaMetadataCompat build() {
        }

        public Builder putBitmap(String s, Bitmap bitmap0) {
        }

        public Builder putLong(String s, long v) {
        }

        public Builder putRating(String s, RatingCompat ratingCompat0) {
        }

        public Builder putString(String s, String s1) {
        }

        public Builder putText(String s, CharSequence charSequence0) {
        }

        private Bitmap scaleBitmap(Bitmap bitmap0, int v) {
        }
    }

    public @interface LongKey {
    }

    public @interface RatingKey {
    }

    public @interface TextKey {
    }

    public static final Parcelable.Creator CREATOR;
    static final ArrayMap METADATA_KEYS_TYPE;
    public static final String METADATA_KEY_ADVERTISEMENT;
    public static final String METADATA_KEY_ALBUM;
    public static final String METADATA_KEY_ALBUM_ART;
    public static final String METADATA_KEY_ALBUM_ARTIST;
    public static final String METADATA_KEY_ALBUM_ART_URI;
    public static final String METADATA_KEY_ART;
    public static final String METADATA_KEY_ARTIST;
    public static final String METADATA_KEY_ART_URI;
    public static final String METADATA_KEY_AUTHOR;
    public static final String METADATA_KEY_BT_FOLDER_TYPE;
    public static final String METADATA_KEY_COMPILATION;
    public static final String METADATA_KEY_COMPOSER;
    public static final String METADATA_KEY_DATE;
    public static final String METADATA_KEY_DISC_NUMBER;
    public static final String METADATA_KEY_DISPLAY_DESCRIPTION;
    public static final String METADATA_KEY_DISPLAY_ICON;
    public static final String METADATA_KEY_DISPLAY_ICON_URI;
    public static final String METADATA_KEY_DISPLAY_SUBTITLE;
    public static final String METADATA_KEY_DISPLAY_TITLE;
    public static final String METADATA_KEY_DOWNLOAD_STATUS;
    public static final String METADATA_KEY_DURATION;
    public static final String METADATA_KEY_GENRE;
    public static final String METADATA_KEY_MEDIA_ID;
    public static final String METADATA_KEY_MEDIA_URI;
    public static final String METADATA_KEY_NUM_TRACKS;
    public static final String METADATA_KEY_RATING;
    public static final String METADATA_KEY_TITLE;
    public static final String METADATA_KEY_TRACK_NUMBER;
    public static final String METADATA_KEY_USER_RATING;
    public static final String METADATA_KEY_WRITER;
    public static final String METADATA_KEY_YEAR;
    static final int METADATA_TYPE_BITMAP;
    static final int METADATA_TYPE_LONG;
    static final int METADATA_TYPE_RATING;
    static final int METADATA_TYPE_TEXT;
    private static final String[] PREFERRED_BITMAP_ORDER;
    private static final String[] PREFERRED_DESCRIPTION_ORDER;
    private static final String[] PREFERRED_URI_ORDER;
    private static final String TAG;
    final Bundle mBundle;
    private MediaDescriptionCompat mDescription;
    private Object mMetadataObj;

    static {
    }

    MediaMetadataCompat(Bundle bundle0) {
        this.mBundle = new Bundle(bundle0);
        MediaSessionCompat.ensureClassLoader(this.mBundle);
    }

    MediaMetadataCompat(Parcel parcel0) {
    }

    public boolean containsKey(String s) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static MediaMetadataCompat fromMediaMetadata(Object object0) {
        if(object0 != null && Build.VERSION.SDK_INT >= 21) {
            Parcel parcel0 = Parcel.obtain();
            MediaMetadataCompatApi21.writeToParcel(object0, parcel0, 0);
            parcel0.setDataPosition(0);
            MediaMetadataCompat mediaMetadataCompat0 = (MediaMetadataCompat)MediaMetadataCompat.CREATOR.createFromParcel(parcel0);
            parcel0.recycle();
            mediaMetadataCompat0.mMetadataObj = object0;
            return mediaMetadataCompat0;
        }
        return null;
    }

    public Bitmap getBitmap(String s) {
    }

    public Bundle getBundle() {
        return new Bundle(this.mBundle);
    }

    public MediaDescriptionCompat getDescription() {
    }

    public long getLong(String s) {
    }

    public Object getMediaMetadata() {
    }

    public RatingCompat getRating(String s) {
    }

    public String getString(String s) {
        CharSequence charSequence0 = this.mBundle.getCharSequence(s);
        return charSequence0 == null ? null : charSequence0.toString();
    }

    public CharSequence getText(String s) {
    }

    public Set keySet() {
        return this.mBundle.keySet();
    }

    public int size() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class android.support.v4.media.MediaMetadataCompat.1 implements Parcelable.Creator {
        android.support.v4.media.MediaMetadataCompat.1() {
            super();
        }

        public MediaMetadataCompat createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public MediaMetadataCompat[] newArray(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

