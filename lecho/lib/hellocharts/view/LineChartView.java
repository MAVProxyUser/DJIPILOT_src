package lecho.lib.hellocharts.view;

import android.content.Context;
import android.graphics.Shader;
import android.util.AttributeSet;
import lecho.lib.hellocharts.listener.LineChartOnValueSelectListener;
import lecho.lib.hellocharts.model.ChartData;
import lecho.lib.hellocharts.model.Line;
import lecho.lib.hellocharts.model.LineChartData;
import lecho.lib.hellocharts.model.PointValue;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.provider.LineChartDataProvider;

public class LineChartView extends AbstractChartView implements LineChartDataProvider {
    private static final String TAG;
    protected LineChartData nJc;
    protected LineChartOnValueSelectListener nJd;

    public LineChartView(Context context0) {
    }

    public LineChartView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public LineChartView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void ewz() {
        SelectedValue selectedValue0 = this.nIN.getSelectedValue();
        if(selectedValue0.isSet()) {
            PointValue pointValue0 = (PointValue)((Line)this.nJc.evJ().get(selectedValue0.evZ())).getValues().get(selectedValue0.ewa());
            this.nJd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(selectedValue0.evZ(), selectedValue0.ewa(), pointValue0);
            return;
        }
        this.nJd.euS();
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public ChartData getChartData() {
        return this.nJc;
    }

    @Override  // lecho.lib.hellocharts.provider.LineChartDataProvider
    public LineChartData getLineChartData() {
        return this.nJc;
    }

    public LineChartOnValueSelectListener getOnValueTouchListener() {
    }

    @Override  // lecho.lib.hellocharts.provider.LineChartDataProvider
    public void setLineChartData(LineChartData lineChartData0) {
    }

    public void setLineShader(Shader shader0) {
    }

    public void setOnValueTouchListener(LineChartOnValueSelectListener lineChartOnValueSelectListener0) {
    }
}

