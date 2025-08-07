package com.google.zxing.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DetectorResult;
import com.google.zxing.common.PerspectiveTransform;
import java.util.Map;

public class Detector {
    private final BitMatrix image;
    private ResultPointCallback resultPointCallback;

    public Detector(BitMatrix bitMatrix0) {
    }

    protected final float calculateModuleSize(ResultPoint resultPoint0, ResultPoint resultPoint1, ResultPoint resultPoint2) {
    }

    private float calculateModuleSizeOneWay(ResultPoint resultPoint0, ResultPoint resultPoint1) {
        float f = this.sizeOfBlackWhiteBlackRunBothWays(((int)resultPoint0.getX()), ((int)resultPoint0.getY()), ((int)resultPoint1.getX()), ((int)resultPoint1.getY()));
        float f1 = this.sizeOfBlackWhiteBlackRunBothWays(((int)resultPoint1.getX()), ((int)resultPoint1.getY()), ((int)resultPoint0.getX()), ((int)resultPoint0.getY()));
        if(Float.isNaN(f)) {
            return f1 / 7.0f;
        }
        return Float.isNaN(f1) ? f / 7.0f : (f + f1) / 14.0f;
    }

    private static int computeDimension(ResultPoint resultPoint0, ResultPoint resultPoint1, ResultPoint resultPoint2, float f) throws NotFoundException {
    }

    private static PerspectiveTransform createTransform(ResultPoint resultPoint0, ResultPoint resultPoint1, ResultPoint resultPoint2, ResultPoint resultPoint3, int v) {
    }

    public DetectorResult detect() throws NotFoundException, FormatException {
        return this.detect(null);
    }

    public final DetectorResult detect(Map map0) throws NotFoundException, FormatException {
        this.resultPointCallback = map0 == null ? null : ((ResultPointCallback)map0.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK));
        return this.processFinderPatternInfo(new FinderPatternFinder(this.image, this.resultPointCallback).find(map0));
    }

    protected final AlignmentPattern findAlignmentInRegion(float f, int v, int v1, float f1) throws NotFoundException {
        int v2 = (int)(f1 * f);
        int v3 = Math.max(0, v - v2);
        int v4 = Math.min(this.image.getWidth() - 1, v + v2) - v3;
        if(((float)v4) >= 3.0f * f) {
            int v5 = Math.max(0, v1 - v2);
            int v6 = Math.min(this.image.getHeight() - 1, v1 + v2) - v5;
            if(((float)v6) >= 3.0f * f) {
                return new AlignmentPatternFinder(this.image, v3, v5, v4, v6, f, this.resultPointCallback).find();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    protected final BitMatrix getImage() {
        return this.image;
    }

    protected final ResultPointCallback getResultPointCallback() {
    }

    protected final DetectorResult processFinderPatternInfo(FinderPatternInfo finderPatternInfo0) throws NotFoundException, FormatException {
    }

    private static BitMatrix sampleGrid(BitMatrix bitMatrix0, PerspectiveTransform perspectiveTransform0, int v) throws NotFoundException {
    }

    private float sizeOfBlackWhiteBlackRun(int v, int v1, int v2, int v3) {
    }

    private float sizeOfBlackWhiteBlackRunBothWays(int v, int v1, int v2, int v3) {
    }
}

