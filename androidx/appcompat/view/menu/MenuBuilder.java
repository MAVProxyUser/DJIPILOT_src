package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MenuBuilder implements SupportMenu {
    public interface Callback {
        boolean onMenuItemSelected(MenuBuilder arg1, MenuItem arg2);

        void onMenuModeChange(MenuBuilder arg1);
    }

    public interface ItemInvoker {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItemImpl arg1);
    }

    private static final String ACTION_VIEW_STATES_KEY;
    private static final String EXPANDED_ACTION_VIEW_ID;
    private static final String PRESENTER_KEY;
    private static final String TAG;
    private ArrayList mActionItems;
    private Callback mCallback;
    private final Context mContext;
    private ContextMenu.ContextMenuInfo mCurrentMenuInfo;
    private int mDefaultShowAsAction;
    private MenuItemImpl mExpandedItem;
    private SparseArray mFrozenViewStates;
    private boolean mGroupDividerEnabled;
    Drawable mHeaderIcon;
    CharSequence mHeaderTitle;
    View mHeaderView;
    private boolean mIsActionItemsStale;
    private boolean mIsClosing;
    private boolean mIsVisibleItemsStale;
    private ArrayList mItems;
    private boolean mItemsChangedWhileDispatchPrevented;
    private ArrayList mNonActionItems;
    private boolean mOptionalIconsVisible;
    private boolean mOverrideVisibleItems;
    private CopyOnWriteArrayList mPresenters;
    private boolean mPreventDispatchingItemsChanged;
    private boolean mQwertyMode;
    private final Resources mResources;
    private boolean mShortcutsVisible;
    private boolean mStructureChangedWhileDispatchPrevented;
    private ArrayList mTempShortcutItemList;
    private ArrayList mVisibleItems;
    private static final int[] sCategoryToOrder;

    static {
    }

    public MenuBuilder(Context context0) {
        this.mDefaultShowAsAction = 0;
        this.mPreventDispatchingItemsChanged = false;
        this.mItemsChangedWhileDispatchPrevented = false;
        this.mStructureChangedWhileDispatchPrevented = false;
        this.mOptionalIconsVisible = false;
        this.mIsClosing = false;
        this.mTempShortcutItemList = new ArrayList();
        this.mPresenters = new CopyOnWriteArrayList();
        this.mGroupDividerEnabled = false;
        this.mContext = context0;
        this.mResources = context0.getResources();
        this.mItems = new ArrayList();
        this.mVisibleItems = new ArrayList();
        this.mIsVisibleItemsStale = true;
        this.mActionItems = new ArrayList();
        this.mNonActionItems = new ArrayList();
        this.mIsActionItemsStale = true;
        this.setShortcutsVisibleInner(true);
    }

    @Override  // android.view.Menu
    public MenuItem add(int v) {
    }

    @Override  // android.view.Menu
    public MenuItem add(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.Menu
    public MenuItem add(int v, int v1, int v2, CharSequence charSequence0) {
    }

    @Override  // android.view.Menu
    public MenuItem add(CharSequence charSequence0) {
    }

    @Override  // android.view.Menu
    public int addIntentOptions(int v, int v1, int v2, ComponentName componentName0, Intent[] arr_intent, Intent intent0, int v3, MenuItem[] arr_menuItem) {
    }

    protected MenuItem addInternal(int v, int v1, int v2, CharSequence charSequence0) {
    }

    public void addMenuPresenter(MenuPresenter menuPresenter0) {
    }

    public void addMenuPresenter(MenuPresenter menuPresenter0, Context context0) {
    }

    @Override  // android.view.Menu
    public SubMenu addSubMenu(int v) {
    }

    @Override  // android.view.Menu
    public SubMenu addSubMenu(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.Menu
    public SubMenu addSubMenu(int v, int v1, int v2, CharSequence charSequence0) {
    }

    @Override  // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence0) {
    }

    public void changeMenuMode() {
    }

    @Override  // android.view.Menu
    public void clear() {
        MenuItemImpl menuItemImpl0 = this.mExpandedItem;
        if(menuItemImpl0 != null) {
            this.collapseItemActionView(menuItemImpl0);
        }
        this.mItems.clear();
        this.onItemsChanged(true);
    }

    public void clearAll() {
    }

    public void clearHeader() {
    }

    @Override  // android.view.Menu
    public void close() {
    }

    public final void close(boolean z) {
    }

    public boolean collapseItemActionView(MenuItemImpl menuItemImpl0) {
    }

    private MenuItemImpl createNewMenuItem(int v, int v1, int v2, int v3, CharSequence charSequence0, int v4) {
        return new MenuItemImpl(this, v, v1, v2, v3, charSequence0, v4);
    }

    boolean dispatchMenuItemSelected(MenuBuilder menuBuilder0, MenuItem menuItem0) {
        return this.mCallback != null && (this.mCallback.onMenuItemSelected(menuBuilder0, menuItem0));
    }

    private void dispatchPresenterUpdate(boolean z) {
    }

    private void dispatchRestoreInstanceState(Bundle bundle0) {
    }

    private void dispatchSaveInstanceState(Bundle bundle0) {
    }

    private boolean dispatchSubMenuSelected(SubMenuBuilder subMenuBuilder0, MenuPresenter menuPresenter0) {
    }

    public boolean expandItemActionView(MenuItemImpl menuItemImpl0) {
    }

    public int findGroupIndex(int v) {
    }

    public int findGroupIndex(int v, int v1) {
    }

    private static int findInsertIndex(ArrayList arrayList0, int v) {
    }

    @Override  // android.view.Menu
    public MenuItem findItem(int v) {
    }

    public int findItemIndex(int v) {
    }

    MenuItemImpl findItemWithShortcutForKey(int v, KeyEvent keyEvent0) {
    }

    void findItemsWithShortcutForKey(List list0, int v, KeyEvent keyEvent0) {
    }

    public void flagActionItems() {
    }

    public ArrayList getActionItems() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected String getActionViewStatesKey() {
        return "android:menu:actionviewstates";
    }

    public Context getContext() {
    }

    public MenuItemImpl getExpandedItem() {
        return this.mExpandedItem;
    }

    public Drawable getHeaderIcon() {
    }

    public CharSequence getHeaderTitle() {
    }

    public View getHeaderView() {
    }

    @Override  // android.view.Menu
    public MenuItem getItem(int v) {
        return (MenuItem)this.mItems.get(v);
    }

    public ArrayList getNonActionItems() {
    }

    boolean getOptionalIconsVisible() {
    }

    private static int getOrdering(int v) {
    }

    Resources getResources() {
    }

    public MenuBuilder getRootMenu() {
    }

    public ArrayList getVisibleItems() {
    }

    @Override  // android.view.Menu
    public boolean hasVisibleItems() {
    }

    public boolean isGroupDividerEnabled() {
    }

    boolean isQwertyMode() {
    }

    @Override  // android.view.Menu
    public boolean isShortcutKey(int v, KeyEvent keyEvent0) {
    }

    public boolean isShortcutsVisible() {
    }

    void onItemActionRequestChanged(MenuItemImpl menuItemImpl0) {
        this.mIsActionItemsStale = true;
        this.onItemsChanged(true);
    }

    void onItemVisibleChanged(MenuItemImpl menuItemImpl0) {
        this.mIsVisibleItemsStale = true;
        this.onItemsChanged(true);
    }

    public void onItemsChanged(boolean z) {
    }

    @Override  // android.view.Menu
    public boolean performIdentifierAction(int v, int v1) {
    }

    public boolean performItemAction(MenuItem menuItem0, int v) {
    }

    public boolean performItemAction(MenuItem menuItem0, MenuPresenter menuPresenter0, int v) {
    }

    @Override  // android.view.Menu
    public boolean performShortcut(int v, KeyEvent keyEvent0, int v1) {
    }

    @Override  // android.view.Menu
    public void removeGroup(int v) {
    }

    @Override  // android.view.Menu
    public void removeItem(int v) {
    }

    public void removeItemAt(int v) {
        this.removeItemAtInt(v, true);
    }

    private void removeItemAtInt(int v, boolean z) {
    }

    public void removeMenuPresenter(MenuPresenter menuPresenter0) {
        for(Object object0: this.mPresenters) {
            WeakReference weakReference0 = (WeakReference)object0;
            MenuPresenter menuPresenter1 = (MenuPresenter)weakReference0.get();
            if(menuPresenter1 != null && menuPresenter1 != menuPresenter0) {
                continue;
            }
            this.mPresenters.remove(weakReference0);
        }
    }

    public void restoreActionViewStates(Bundle bundle0) {
    }

    public void restorePresenterStates(Bundle bundle0) {
        this.dispatchRestoreInstanceState(bundle0);
    }

    public void saveActionViewStates(Bundle bundle0) {
    }

    public void savePresenterStates(Bundle bundle0) {
    }

    public void setCallback(Callback menuBuilder$Callback0) {
        this.mCallback = menuBuilder$Callback0;
    }

    public void setCurrentMenuInfo(ContextMenu.ContextMenuInfo contextMenu$ContextMenuInfo0) {
    }

    public MenuBuilder setDefaultShowAsAction(int v) {
    }

    void setExclusiveItemChecked(MenuItem menuItem0) {
    }

    @Override  // android.view.Menu
    public void setGroupCheckable(int v, boolean z, boolean z1) {
        int v1 = this.mItems.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            MenuItemImpl menuItemImpl0 = (MenuItemImpl)this.mItems.get(v2);
            if(menuItemImpl0.getGroupId() == v) {
                menuItemImpl0.Wwwwwwwwwwww(z1);
                menuItemImpl0.setCheckable(z);
            }
        }
    }

    @Override  // androidx.core.internal.view.SupportMenu
    public void setGroupDividerEnabled(boolean z) {
    }

    @Override  // android.view.Menu
    public void setGroupEnabled(int v, boolean z) {
    }

    @Override  // android.view.Menu
    public void setGroupVisible(int v, boolean z) {
    }

    protected MenuBuilder setHeaderIconInt(int v) {
    }

    protected MenuBuilder setHeaderIconInt(Drawable drawable0) {
    }

    private void setHeaderInternal(int v, CharSequence charSequence0, int v1, Drawable drawable0, View view0) {
    }

    protected MenuBuilder setHeaderTitleInt(int v) {
        this.setHeaderInternal(v, null, 0, null, null);
        return this;
    }

    protected MenuBuilder setHeaderTitleInt(CharSequence charSequence0) {
    }

    protected MenuBuilder setHeaderViewInt(View view0) {
    }

    public void setOptionalIconsVisible(boolean z) {
    }

    public void setOverrideVisibleItems(boolean z) {
    }

    @Override  // android.view.Menu
    public void setQwertyMode(boolean z) {
    }

    public void setShortcutsVisible(boolean z) {
    }

    private void setShortcutsVisibleInner(boolean z) {
    }

    @Override  // android.view.Menu
    public int size() {
    }

    public void startDispatchingItemsChanged() {
    }

    public void stopDispatchingItemsChanged() {
        if(!this.mPreventDispatchingItemsChanged) {
            this.mPreventDispatchingItemsChanged = true;
            this.mItemsChangedWhileDispatchPrevented = false;
            this.mStructureChangedWhileDispatchPrevented = false;
        }
    }
}

