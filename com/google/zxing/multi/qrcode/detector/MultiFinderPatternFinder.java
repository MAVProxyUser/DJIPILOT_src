package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.detector.FinderPattern;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import com.google.zxing.qrcode.detector.FinderPatternInfo;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Map;

final class MultiFinderPatternFinder extends FinderPatternFinder {
    static final class ModuleSizeComparator implements Serializable, Comparator {
        private ModuleSizeComparator() {
        }

        ModuleSizeComparator(com.google.zxing.multi.qrcode.detector.MultiFinderPatternFinder.1 multiFinderPatternFinder$10) {
        }

        public int compare(FinderPattern finderPattern0, FinderPattern finderPattern1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
            return this.compare(((FinderPattern)object0), ((FinderPattern)object1));
        }
    }

    private static final float DIFF_MODSIZE_CUTOFF;
    private static final float DIFF_MODSIZE_CUTOFF_PERCENT;
    private static final FinderPatternInfo[] EMPTY_RESULT_ARRAY;
    private static final float MAX_MODULE_COUNT_PER_EDGE;
    private static final float MIN_MODULE_COUNT_PER_EDGE;

    static {
    }

    MultiFinderPatternFinder(BitMatrix bitMatrix0) {
    }

    MultiFinderPatternFinder(BitMatrix bitMatrix0, ResultPointCallback resultPointCallback0) {
    }

    public FinderPatternInfo[] findMulti(Map map0) throws NotFoundException {
    }

    private FinderPattern[][] selectMutipleBestPatterns() throws NotFoundException {
    }

    class com.google.zxing.multi.qrcode.detector.MultiFinderPatternFinder.1 {
    }

}

