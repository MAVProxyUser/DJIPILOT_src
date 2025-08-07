package lecho.lib.hellocharts.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class Viewport implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public float bottom;
    public float left;
    public float right;
    public float top;

    static {
    }

    public Viewport() {
    }

    public Viewport(float f, float f1, float f2, float f3) {
    }

    public Viewport(Viewport viewport0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Viewport viewport0) {
        return this.intersect(viewport0.left, viewport0.top, viewport0.right, viewport0.bottom);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Viewport viewport0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Viewport viewport0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Viewport viewport0) {
    }

    public final float centerX() {
    }

    public final float centerY() {
    }

    public boolean contains(float f, float f1) {
    }

    public boolean contains(float f, float f1, float f2, float f3) {
        return ((this.left < this.right)) && (((this.bottom < this.top)) && ((this.left <= f)) && ((this.top >= f1)) && ((this.right >= f2)) && ((this.bottom <= f3)));
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public final float height() {
    }

    public void inset(float f, float f1) {
    }

    public boolean intersect(float f, float f1, float f2, float f3) {
    }

    public final boolean isEmpty() {
    }

    public void offset(float f, float f1) {
    }

    public void offsetTo(float f, float f1) {
    }

    public void readFromParcel(Parcel parcel0) {
    }

    public void set(float f, float f1, float f2, float f3) {
    }

    public void setEmpty() {
    }

    @Override
    public String toString() {
    }

    public void union(float f, float f1, float f2, float f3) {
    }

    public final float width() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class lecho.lib.hellocharts.model.Viewport.1 implements Parcelable.Creator {
        public Viewport Illlllllll(Parcel parcel0) {
        }

        public Viewport[] aaa(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

