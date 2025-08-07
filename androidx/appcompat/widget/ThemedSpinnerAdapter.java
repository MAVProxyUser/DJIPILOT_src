package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources.Theme;
import android.view.LayoutInflater;
import android.widget.SpinnerAdapter;
import androidx.appcompat.view.ContextThemeWrapper;

public interface ThemedSpinnerAdapter extends SpinnerAdapter {
    public static final class Helper {
        private final LayoutInflater QQOOOOOOOOO;
        private final Context mContext;
        private LayoutInflater tx;

        public Helper(Context context0) {
        }

        public LayoutInflater av() {
        }

        public Resources.Theme getDropDownViewTheme() {
        }

        public void setDropDownViewTheme(Resources.Theme resources$Theme0) {
            if(resources$Theme0 == null) {
                this.tx = null;
                return;
            }
            if(resources$Theme0 == this.mContext.getTheme()) {
                this.tx = this.QQOOOOOOOOO;
                return;
            }
            this.tx = LayoutInflater.from(new ContextThemeWrapper(this.mContext, resources$Theme0));
        }
    }

    Resources.Theme getDropDownViewTheme();

    void setDropDownViewTheme(Resources.Theme arg1);
}

