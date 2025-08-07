package lecho.lib.hellocharts.model;

import java.util.ArrayList;
import java.util.List;
import lecho.lib.hellocharts.formatter.BubbleChartValueFormatter;
import lecho.lib.hellocharts.formatter.SimpleBubbleChartValueFormatter;

public class BubbleChartData extends AbstractChartData {
    public static final int nFB;
    public static final float nFC;
    private BubbleChartValueFormatter nFD;
    private boolean nFE;
    private boolean nFF;
    private int nFG;
    private float nFH;
    private List values;

    public BubbleChartData() {
    }

    public BubbleChartData(List list0) {
    }

    public BubbleChartData(BubbleChartData bubbleChartData0) {
        super(bubbleChartData0);
        this.nFD = new SimpleBubbleChartValueFormatter();
        this.nFE = false;
        this.nFF = false;
        this.nFG = 6;
        this.nFH = 1.0f;
        this.values = new ArrayList();
        this.nFD = bubbleChartData0.nFD;
        this.nFE = bubbleChartData0.nFE;
        this.nFF = bubbleChartData0.nFF;
        this.nFG = bubbleChartData0.nFG;
        this.nFH = bubbleChartData0.nFH;
        for(Object object0: bubbleChartData0.getValues()) {
            this.values.add(new BubbleValue(((BubbleValue)object0)));
        }
    }

    public BubbleChartData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BubbleChartValueFormatter bubbleChartValueFormatter0) {
    }

    public void ZI(int v) {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void eW(float f) {
    }

    public void eX(float f) {
    }

    public static BubbleChartData evn() {
    }

    public boolean evo() {
    }

    public boolean evp() {
    }

    public int evq() {
    }

    public float evr() {
    }

    public BubbleChartValueFormatter evs() {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void finish() {
    }

    public List getValues() {
    }

    public BubbleChartData hh(List list0) {
    }

    public BubbleChartData xG(boolean z) {
    }

    public BubbleChartData xH(boolean z) {
    }
}

