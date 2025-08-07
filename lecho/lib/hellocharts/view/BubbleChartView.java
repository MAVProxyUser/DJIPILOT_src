package lecho.lib.hellocharts.view;

import android.content.Context;
import android.util.AttributeSet;
import lecho.lib.hellocharts.listener.BubbleChartOnValueSelectListener;
import lecho.lib.hellocharts.listener.DummyBubbleChartOnValueSelectListener;
import lecho.lib.hellocharts.model.BubbleChartData;
import lecho.lib.hellocharts.model.ChartData;
import lecho.lib.hellocharts.provider.BubbleChartDataProvider;
import lecho.lib.hellocharts.renderer.BubbleChartRenderer;

public class BubbleChartView extends AbstractChartView implements BubbleChartDataProvider {
    private static final String TAG;
    protected BubbleChartData nIS;
    protected BubbleChartOnValueSelectListener nIT;
    protected BubbleChartRenderer nIU;

    public BubbleChartView(Context context0) {
    }

    public BubbleChartView(Context context0, AttributeSet attributeSet0) {
    }

    public BubbleChartView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.nIT = new DummyBubbleChartOnValueSelectListener();
        this.nIU = new BubbleChartRenderer(context0, this, this);
        this.setChartRenderer(this.nIU);
        this.setBubbleChartData(BubbleChartData.evn());
    }

    public void ewl() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void ewz() {
    }

    @Override  // lecho.lib.hellocharts.provider.BubbleChartDataProvider
    public BubbleChartData getBubbleChartData() {
        return this.nIS;
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public ChartData getChartData() {
        return this.nIS;
    }

    public BubbleChartOnValueSelectListener getOnValueTouchListener() {
        return this.nIT;
    }

    @Override  // lecho.lib.hellocharts.provider.BubbleChartDataProvider
    public void setBubbleChartData(BubbleChartData bubbleChartData0) {
    }

    public void setOnValueTouchListener(BubbleChartOnValueSelectListener bubbleChartOnValueSelectListener0) {
        if(bubbleChartOnValueSelectListener0 != null) {
            this.nIT = bubbleChartOnValueSelectListener0;
        }
    }
}

