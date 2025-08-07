package com.dji.industry.pilot.domain.model;

import java.io.PrintWriter;

public class RectF {
    public float bottom;
    public float left;
    public float right;
    public float top;

    public RectF() {
    }

    public RectF(float f, float f1, float f2, float f3) {
    }

    public RectF(RectF rectF0) {
        if(rectF0 == null) {
            this.bottom = 0.0f;
            this.right = 0.0f;
            this.top = 0.0f;
            this.left = 0.0f;
            return;
        }
        this.left = rectF0.left;
        this.top = rectF0.top;
        this.right = rectF0.right;
        this.bottom = rectF0.bottom;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
        this.union(rectF0.left, rectF0.top, rectF0.right, rectF0.bottom);
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, RectF rectF1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintWriter printWriter0) {
        printWriter0.print('[');
        printWriter0.print(this.left);
        printWriter0.print(',');
        printWriter0.print(this.top);
        printWriter0.print("][");
        printWriter0.print(this.right);
        printWriter0.print(',');
        printWriter0.print(this.bottom);
        printWriter0.print(']');
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, RectF rectF1) {
    }

    public final float centerX() {
    }

    public final float centerY() {
        return (this.top + this.bottom) * 0.5f;
    }

    public boolean contains(float f, float f1) {
    }

    public boolean contains(float f, float f1, float f2, float f3) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 != null && this.getClass() == object0.getClass() ? this.left == ((RectF)object0).left && this.top == ((RectF)object0).top && this.right == ((RectF)object0).right && this.bottom == ((RectF)object0).bottom : false;
    }

    @Override
    public int hashCode() {
    }

    public final float height() {
    }

    public void inset(float f, float f1) {
        this.left += f;
        this.top += f1;
        this.right -= f;
        this.bottom -= f1;
    }

    public boolean intersect(float f, float f1, float f2, float f3) {
    }

    public boolean intersects(float f, float f1, float f2, float f3) {
    }

    public final boolean isEmpty() {
        return this.left >= this.right || this.top >= this.bottom;
    }

    public void offset(float f, float f1) {
    }

    public void offsetTo(float f, float f1) {
    }

    public void set(float f, float f1, float f2, float f3) {
    }

    public void setEmpty() {
        this.bottom = 0.0f;
        this.top = 0.0f;
        this.right = 0.0f;
        this.left = 0.0f;
    }

    public void sort() {
    }

    public String toShortString() {
    }

    @Override
    public String toString() {
    }

    public void union(float f, float f1) {
    }

    public void union(float f, float f1, float f2, float f3) {
    }

    public final float width() {
    }
}

