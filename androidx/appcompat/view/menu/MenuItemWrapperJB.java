package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ActionProvider.VisibilityListener;
import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.View;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider.VisibilityListener;

class MenuItemWrapperJB extends MenuItemWrapperICS {
    class ActionProviderWrapperJB extends ActionProviderWrapper implements ActionProvider.VisibilityListener {
        VisibilityListener jh;
        final MenuItemWrapperJB ji;

        public ActionProviderWrapperJB(MenuItemWrapperJB menuItemWrapperJB0, Context context0, ActionProvider actionProvider0) {
        }

        @Override  // androidx.core.view.ActionProvider
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisibilityListener actionProvider$VisibilityListener0) {
        }

        @Override  // androidx.core.view.ActionProvider
        public boolean isVisible() {
        }

        @Override  // android.view.ActionProvider$VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z) {
        }

        @Override  // androidx.core.view.ActionProvider
        public View onCreateActionView(MenuItem menuItem0) {
            return this.je.onCreateActionView(menuItem0);
        }

        @Override  // androidx.core.view.ActionProvider
        public boolean overridesItemVisibility() {
            return this.je.overridesItemVisibility();
        }

        @Override  // androidx.core.view.ActionProvider
        public void refreshVisibility() {
        }
    }

    MenuItemWrapperJB(Context context0, SupportMenuItem supportMenuItem0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuItemWrapperICS
    ActionProviderWrapper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionProvider actionProvider0) {
    }
}

