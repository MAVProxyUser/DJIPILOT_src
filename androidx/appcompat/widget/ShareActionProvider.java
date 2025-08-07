package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.view.ActionProvider;

public class ShareActionProvider extends ActionProvider {
    public interface OnShareTargetSelectedListener {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShareActionProvider arg1, Intent arg2);
    }

    class ShareActivityChooserModelPolicy implements OnChooseActivityListener {
        final ShareActionProvider rV;

        ShareActivityChooserModelPolicy(ShareActionProvider shareActionProvider0) {
        }

        @Override  // androidx.appcompat.widget.ActivityChooserModel$OnChooseActivityListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityChooserModel activityChooserModel0, Intent intent0) {
            if(this.rV.rT != null) {
                this.rV.rT.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.rV, intent0);
            }
            return false;
        }
    }

    class ShareMenuItemOnMenuItemClickListener implements MenuItem.OnMenuItemClickListener {
        final ShareActionProvider rV;

        ShareMenuItemOnMenuItemClickListener(ShareActionProvider shareActionProvider0) {
        }

        @Override  // android.view.MenuItem$OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem0) {
        }
    }

    public static final String DEFAULT_SHARE_HISTORY_FILE_NAME;
    final Context mContext;
    private static final int rP;
    private int rQ;
    private final ShareMenuItemOnMenuItemClickListener rR;
    String rS;
    OnShareTargetSelectedListener rT;
    private OnChooseActivityListener rU;

    public ShareActionProvider(Context context0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnShareTargetSelectedListener shareActionProvider$OnShareTargetSelectedListener0) {
    }

    private void aq() {
    }

    @Override  // androidx.core.view.ActionProvider
    public boolean hasSubMenu() {
    }

    @Override  // androidx.core.view.ActionProvider
    public View onCreateActionView() {
    }

    @Override  // androidx.core.view.ActionProvider
    public void onPrepareSubMenu(SubMenu subMenu0) {
    }

    public void setShareHistoryFileName(String s) {
    }

    public void setShareIntent(Intent intent0) {
    }
}

