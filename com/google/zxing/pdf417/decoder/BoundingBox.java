package com.google.zxing.pdf417.decoder;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

final class BoundingBox {
    private ResultPoint bottomLeft;
    private ResultPoint bottomRight;
    private BitMatrix image;
    private int maxX;
    private int maxY;
    private int minX;
    private int minY;
    private ResultPoint topLeft;
    private ResultPoint topRight;

    BoundingBox(BitMatrix bitMatrix0, ResultPoint resultPoint0, ResultPoint resultPoint1, ResultPoint resultPoint2, ResultPoint resultPoint3) throws NotFoundException {
    }

    BoundingBox(BoundingBox boundingBox0) {
        this.init(boundingBox0.image, boundingBox0.topLeft, boundingBox0.bottomLeft, boundingBox0.topRight, boundingBox0.bottomRight);
    }

    BoundingBox addMissingRows(int v, int v1, boolean z) throws NotFoundException {
    }

    private void calculateMinMaxValues() {
        if(this.topLeft == null) {
            this.topLeft = new ResultPoint(0.0f, this.topRight.getY());
            this.bottomLeft = new ResultPoint(0.0f, this.bottomRight.getY());
        }
        else if(this.topRight == null) {
            this.topRight = new ResultPoint(((float)(this.image.getWidth() - 1)), this.topLeft.getY());
            this.bottomRight = new ResultPoint(((float)(this.image.getWidth() - 1)), this.bottomLeft.getY());
        }
        this.minX = (int)Math.min(this.topLeft.getX(), this.bottomLeft.getX());
        this.maxX = (int)Math.max(this.topRight.getX(), this.bottomRight.getX());
        this.minY = (int)Math.min(this.topLeft.getY(), this.topRight.getY());
        this.maxY = (int)Math.max(this.bottomLeft.getY(), this.bottomRight.getY());
    }

    ResultPoint getBottomLeft() {
    }

    ResultPoint getBottomRight() {
    }

    int getMaxX() {
    }

    int getMaxY() {
    }

    int getMinX() {
    }

    int getMinY() {
    }

    ResultPoint getTopLeft() {
    }

    ResultPoint getTopRight() {
    }

    private void init(BitMatrix bitMatrix0, ResultPoint resultPoint0, ResultPoint resultPoint1, ResultPoint resultPoint2, ResultPoint resultPoint3) {
    }

    static BoundingBox merge(BoundingBox boundingBox0, BoundingBox boundingBox1) throws NotFoundException {
        if(boundingBox0 == null) {
            return boundingBox1;
        }
        return boundingBox1 == null ? boundingBox0 : new BoundingBox(boundingBox0.image, boundingBox0.topLeft, boundingBox0.bottomLeft, boundingBox1.topRight, boundingBox1.bottomRight);
    }
}

