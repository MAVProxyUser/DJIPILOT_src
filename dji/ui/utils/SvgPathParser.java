package dji.ui.utils;

import android.graphics.Path.FillType;
import android.graphics.Path;
import android.graphics.PointF;
import java.text.ParseException;

public class SvgPathParser {
    private String gUx;
    private int mIndex;
    private int mLength;
    private static final int mSW;
    private static final int mSX;
    private static final int mSY;
    private static final int mSZ;
    private int mTa;
    private PointF mTb;

    public Path Cb(String s) throws ParseException {
        this.mTb.set(NaNf, NaNf);
        this.gUx = s;
        this.mIndex = 0;
        this.mLength = this.gUx.length();
        PointF pointF0 = new PointF();
        PointF pointF1 = new PointF();
        PointF pointF2 = new PointF();
        Path path0 = new Path();
        path0.setFillType(Path.FillType.WINDING);
        int v = 1;
    label_10:
        while(0 < this.mLength) {
            int v1 = this.ecn();
            boolean z = this.mTa == 2;
            switch(v1) {
                case 67: 
                case 99: {
                    goto label_15;
                }
                case 72: 
                case 104: {
                    goto label_26;
                }
                case 76: 
                case 108: {
                    goto label_36;
                }
                case 77: 
                case 109: {
                    goto label_44;
                }
                case 86: 
                case 0x76: {
                    goto label_60;
                }
                case 90: 
                case 0x7A: {
                    goto label_70;
                }
            }
            continue;
        label_15:
            if(this.mTb.x != NaNf) {
                while(this.ecm() == 3) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pointF0, z);
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pointF1, z);
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pointF2, z);
                    path0.cubicTo(pointF0.x, pointF0.y, pointF1.x, pointF1.y, pointF2.x, pointF2.y);
                    z = z;
                }
                this.mTb.set(pointF2);
                continue;
            }
            throw new ParseException("Relative commands require current point", 0);
        label_26:
            if(this.mTb.x != NaNf) {
                while(true) {
                    if(this.ecm() != 3) {
                        continue label_10;
                    }
                    float f = this.dE(this.eco());
                    if(z) {
                        this.mTb.x += f;
                    }
                    else {
                        this.mTb.x = f;
                    }
                    path0.lineTo(this.mTb.x, this.mTb.y);
                }
            }
            throw new ParseException("Relative commands require current point", 0);
        label_36:
            if(this.mTb.x != NaNf) {
                while(this.ecm() == 3) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pointF0, z);
                    path0.lineTo(pointF0.x, pointF0.y);
                }
                this.mTb.set(pointF0);
                continue;
            }
            throw new ParseException("Relative commands require current point", 0);
        label_44:
            int v2 = 1;
            while(this.ecm() == 3) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pointF0, (z) && this.mTb.x != NaNf);
                if(v2 != 0) {
                    path0.moveTo(pointF0.x, pointF0.y);
                    if(v != 0) {
                        this.mTb.set(pointF0);
                        v2 = 0;
                        v = 0;
                        continue;
                    }
                    v2 = 0;
                    continue;
                }
                path0.lineTo(pointF0.x, pointF0.y);
            }
            this.mTb.set(pointF0);
            continue;
        label_60:
            if(this.mTb.x != NaNf) {
                while(true) {
                    if(this.ecm() != 3) {
                        continue label_10;
                    }
                    float f1 = this.dF(this.eco());
                    if(z) {
                        this.mTb.y += f1;
                    }
                    else {
                        this.mTb.y = f1;
                    }
                    path0.lineTo(this.mTb.x, this.mTb.y);
                }
            }
            throw new ParseException("Relative commands require current point", 0);
        label_70:
            path0.close();
        }
        return path0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, boolean z) throws ParseException {
    }

    protected float dE(float f) {
    }

    protected float dF(float f) {
    }

    private int ecm() {
        while(true) {
        label_0:
            int v = this.mIndex;
            if(v >= this.mLength) {
                break;
            }
            int v1 = this.gUx.charAt(v);
            if(97 <= v1 && v1 <= 0x7A) {
                this.mTa = 2;
                return 2;
            }
            if(65 <= v1 && v1 <= 90) {
                this.mTa = 1;
                return 1;
            }
            if(0x30 > v1 || v1 > 57) {
                switch(v1) {
                    case 45: 
                    case 46: {
                        this.mTa = 3;
                        return 3;
                    }
                }
                ++this.mIndex;
                goto label_0;
            }
            this.mTa = 3;
            return 3;
        }
        this.mTa = 4;
        return 4;
    }

    private char ecn() throws ParseException {
    }

    private float eco() throws ParseException {
    }
}

