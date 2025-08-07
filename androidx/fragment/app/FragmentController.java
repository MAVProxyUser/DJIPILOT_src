package androidx.fragment.app;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.collection.SimpleArrayMap;
import androidx.loader.app.LoaderManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;

public class FragmentController {
    private final FragmentHostCallback mHost;

    private FragmentController(FragmentHostCallback fragmentHostCallback0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwww(List list0) {
        return this.mHost.mFragmentManager.kb();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimpleArrayMap simpleArrayMap0) {
    }

    public static FragmentController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentHostCallback fragmentHostCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcelable parcelable0, FragmentManagerNonConfig fragmentManagerNonConfig0) {
    }

    public void dispatchActivityCreated() {
    }

    public void dispatchConfigurationChanged(Configuration configuration0) {
    }

    public boolean dispatchContextItemSelected(MenuItem menuItem0) {
    }

    public void dispatchCreate() {
        this.mHost.mFragmentManager.dispatchCreate();
    }

    public boolean dispatchCreateOptionsMenu(Menu menu0, MenuInflater menuInflater0) {
    }

    public void dispatchDestroy() {
    }

    public void dispatchDestroyView() {
    }

    public void dispatchLowMemory() {
    }

    public void dispatchMultiWindowModeChanged(boolean z) {
    }

    public boolean dispatchOptionsItemSelected(MenuItem menuItem0) {
    }

    public void dispatchOptionsMenuClosed(Menu menu0) {
    }

    public void dispatchPause() {
    }

    public void dispatchPictureInPictureModeChanged(boolean z) {
    }

    public boolean dispatchPrepareOptionsMenu(Menu menu0) {
    }

    public void dispatchResume() {
    }

    public void dispatchStart() {
        this.mHost.mFragmentManager.dispatchStart();
    }

    public void dispatchStop() {
    }

    public void doLoaderDestroy() {
    }

    public void doLoaderStart() {
    }

    @Deprecated
    public void doLoaderStop(boolean z) {
    }

    public void dumpLoaders(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    public boolean execPendingActions() {
    }

    public Fragment findFragmentByWho(String s) {
    }

    public FragmentManager getSupportFragmentManager() {
        return this.mHost.jX();
    }

    public LoaderManager getSupportLoaderManager() {
    }

    public int jS() {
    }

    public FragmentManagerNonConfig jT() {
    }

    public void jU() {
    }

    public void jV() {
    }

    public SimpleArrayMap jW() {
    }

    public void noteStateNotSaved() {
        this.mHost.mFragmentManager.noteStateNotSaved();
    }

    public View onCreateView(View view0, String s, Context context0, AttributeSet attributeSet0) {
    }

    public void reportLoaderStart() {
    }

    public void restoreAllState(Parcelable parcelable0, List list0) {
    }

    public List retainNonConfig() {
    }

    public Parcelable saveAllState() {
        return this.mHost.mFragmentManager.saveAllState();
    }
}

