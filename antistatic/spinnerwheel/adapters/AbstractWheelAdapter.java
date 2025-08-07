package antistatic.spinnerwheel.adapters;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

public abstract class AbstractWheelAdapter implements WheelViewAdapter {
    private List datasetObservers;

    @Override  // antistatic.spinnerwheel.adapters.WheelViewAdapter
    public View getEmptyItem(View view0, ViewGroup viewGroup0) {
        return null;
    }

    protected void notifyDataChangedEvent() {
    }

    protected void notifyDataInvalidatedEvent() {
    }

    @Override  // antistatic.spinnerwheel.adapters.WheelViewAdapter
    public void registerDataSetObserver(DataSetObserver dataSetObserver0) {
    }

    @Override  // antistatic.spinnerwheel.adapters.WheelViewAdapter
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver0) {
    }
}

