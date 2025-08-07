package androidx.transition;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

public class Scene {
    private int aNX;
    private View aNY;
    private Runnable aNZ;
    private Runnable aOa;
    private Context mContext;
    private ViewGroup mSceneRoot;

    public Scene(ViewGroup viewGroup0) {
    }

    private Scene(ViewGroup viewGroup0, int v, Context context0) {
    }

    public Scene(ViewGroup viewGroup0, View view0) {
    }

    public static Scene Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Context context0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Scene scene0) {
        view0.setTag(id.transition_current_scene, scene0);
    }

    static Scene c(View view0) {
    }

    public void enter() {
    }

    public void exit() {
    }

    public ViewGroup getSceneRoot() {
    }

    boolean qC() {
    }

    public void setEnterAction(Runnable runnable0) {
    }

    public void setExitAction(Runnable runnable0) {
    }
}

