package dji.thirdparty.afinal.http;

public abstract class AjaxCallBack {
    private boolean progress;
    private int rate;

    public int getRate() {
    }

    public boolean isProgress() {
        return this.progress;
    }

    public abstract void onFailure(Throwable arg1, int arg2, String arg3);

    public abstract void onLoading(long arg1, long arg2);

    public abstract void onStart(boolean arg1);

    public abstract void onSuccess(Object arg1);

    public AjaxCallBack progress(boolean z, int v) {
    }
}

