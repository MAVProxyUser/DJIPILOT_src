package lecho.lib.hellocharts.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import androidx.core.view.ViewCompat;
import lecho.lib.hellocharts.BuildConfig;
import lecho.lib.hellocharts.renderer.PreviewLineChartRenderer;

public class PreviewLineChartView extends LineChartView {
    private static final String TAG;
    protected PreviewLineChartRenderer nJj;

    public PreviewLineChartView(Context context0) {
    }

    public PreviewLineChartView(Context context0, AttributeSet attributeSet0) {
    }

    public PreviewLineChartView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // lecho.lib.hellocharts.view.AbstractChartView
    public boolean canScrollHorizontally(int v) {
    }

    public int getPreviewColor() {
    }

    public void setPreviewColor(int v) {
        if(BuildConfig.DEBUG) {
            Log.d("PreviewLineChartView", "Changing preview area color");
        }
        this.nJj.setPreviewColor(v);
        ViewCompat.Wwww(this);
    }
}

