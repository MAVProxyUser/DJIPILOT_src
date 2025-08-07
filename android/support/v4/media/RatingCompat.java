package android.support.v4.media;

import android.media.Rating;
import android.os.Build.VERSION;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public final class RatingCompat implements Parcelable {
    public @interface StarStyle {
    }

    public @interface Style {
    }

    public static final Parcelable.Creator CREATOR;
    public static final int RATING_3_STARS;
    public static final int RATING_4_STARS;
    public static final int RATING_5_STARS;
    public static final int RATING_HEART;
    public static final int RATING_NONE;
    private static final float RATING_NOT_RATED;
    public static final int RATING_PERCENTAGE;
    public static final int RATING_THUMB_UP_DOWN;
    private static final String TAG;
    private Object mRatingObj;
    private final int mRatingStyle;
    private final float mRatingValue;

    static {
    }

    RatingCompat(int v, float f) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public static RatingCompat fromRating(Object object0) {
    }

    public float getPercentRating() {
        return this.mRatingStyle != 6 || !this.isRated() ? -1.0f : this.mRatingValue;
    }

    public Object getRating() {
        if(this.mRatingObj == null && Build.VERSION.SDK_INT >= 19) {
            if(this.isRated()) {
                int v = this.mRatingStyle;
                switch(v) {
                    case 1: {
                        this.mRatingObj = Rating.newHeartRating(this.hasHeart());
                        return this.mRatingObj;
                    }
                    case 2: {
                        this.mRatingObj = Rating.newThumbRating(this.isThumbUp());
                        return this.mRatingObj;
                    }
                    case 3: 
                    case 4: 
                    case 5: {
                        this.mRatingObj = Rating.newStarRating(v, this.getStarRating());
                        return this.mRatingObj;
                    }
                    case 6: {
                        break;
                    }
                    default: {
                        return null;
                    }
                }
                this.mRatingObj = Rating.newPercentageRating(this.getPercentRating());
                return this.mRatingObj;
            }
            this.mRatingObj = Rating.newUnratedRating(this.mRatingStyle);
        }
        return this.mRatingObj;
    }

    public int getRatingStyle() {
    }

    public float getStarRating() {
        switch(this.mRatingStyle) {
            case 3: 
            case 4: 
            case 5: {
                return this.isRated() ? this.mRatingValue : -1.0f;
            }
            default: {
                return -1.0f;
            }
        }
    }

    public boolean hasHeart() {
        return this.mRatingStyle != 1 ? false : this.mRatingValue == 1.0f;
    }

    public boolean isRated() {
    }

    public boolean isThumbUp() {
    }

    public static RatingCompat newHeartRating(boolean z) {
    }

    public static RatingCompat newPercentageRating(float f) {
    }

    public static RatingCompat newStarRating(int v, float f) {
    }

    public static RatingCompat newThumbRating(boolean z) {
        return z ? new RatingCompat(2, 1.0f) : new RatingCompat(2, 0.0f);
    }

    public static RatingCompat newUnratedRating(int v) {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.mRatingStyle);
        parcel0.writeFloat(this.mRatingValue);
    }

    final class android.support.v4.media.RatingCompat.1 implements Parcelable.Creator {
        public RatingCompat createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public RatingCompat[] newArray(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

