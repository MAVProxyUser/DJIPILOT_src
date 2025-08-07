package com.mapbox.android.gestures;

import android.content.Context;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class AndroidGesturesManager {
    public @interface GestureType {
    }

    public static final int hVZ;
    public static final int hWa;
    public static final int hWb;
    public static final int hWc;
    public static final int hWd;
    public static final int hWe;
    public static final int hWf;
    public static final int hWg;
    public static final int hWh;
    public static final int hWi;
    public static final int hWj;
    public static final int hWk;
    public static final int hWl;
    public static final int hWm;
    public static final int hWn;
    public static final int hWo;
    private final List hWp;
    private final List hWq;
    private final StandardGestureDetector hWr;
    private final StandardScaleGestureDetector hWs;
    private final RotateGestureDetector hWt;
    private final ShoveGestureDetector hWu;
    private final MultiFingerTapGestureDetector hWv;
    private final MoveGestureDetector hWw;
    private final SidewaysShoveGestureDetector hWx;

    public AndroidGesturesManager(Context context0) {
    }

    public AndroidGesturesManager(Context context0, List list0, boolean z) {
    }

    public AndroidGesturesManager(Context context0, boolean z) {
        this(context0, new ArrayList(), z);
    }

    @SafeVarargs
    public AndroidGesturesManager(Context context0, Set[] arr_set) {
        this(context0, Arrays.asList(arr_set), true);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMoveGestureListener moveGestureDetector$OnMoveGestureListener0) {
        this.hWw.ek(moveGestureDetector$OnMoveGestureListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMultiFingerTapGestureListener multiFingerTapGestureDetector$OnMultiFingerTapGestureListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRotateGestureListener rotateGestureDetector$OnRotateGestureListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnShoveGestureListener shoveGestureDetector$OnShoveGestureListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSidewaysShoveGestureListener sidewaysShoveGestureDetector$OnSidewaysShoveGestureListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardOnGestureListener standardGestureDetector$StandardOnGestureListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardOnScaleGestureListener standardScaleGestureDetector$StandardOnScaleGestureListener0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Set[] arr_set) {
    }

    private void cnK() {
    }

    public void cnL() {
        this.hWr.removeListener();
    }

    public void cnM() {
    }

    public void cnN() {
    }

    public void cnO() {
    }

    public void cnP() {
        this.hWv.removeListener();
    }

    public void cnQ() {
    }

    public void cnR() {
    }

    public List cnS() {
    }

    public StandardGestureDetector cnT() {
    }

    public StandardScaleGestureDetector cnU() {
    }

    public RotateGestureDetector cnV() {
    }

    public ShoveGestureDetector cnW() {
    }

    public MultiFingerTapGestureDetector cnX() {
    }

    public MoveGestureDetector cnY() {
        return this.hWw;
    }

    public SidewaysShoveGestureDetector cnZ() {
    }

    public List coa() {
    }

    public void dG(List list0) {
    }

    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }
}

