package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View.OnKeyListener;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import java.util.Timer;
import java.util.TimerTask;

public class PasswordView extends View {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Mode extends Enum {
        public static final enum Mode RECT;
        public static final enum Mode UNDERLINE;
        private static final Mode[] cox;
        private int mode;

        static {
        }

        private Mode(String s, int v, int v1) {
            super(s, v);
            this.mode = v1;
        }

        public int getMode() {
        }

        static Mode iK(int v) {
            Mode[] arr_passwordView$Mode = Mode.values();
            for(int v1 = 0; v1 < arr_passwordView$Mode.length; ++v1) {
                Mode passwordView$Mode0 = arr_passwordView$Mode[v1];
                if(v == passwordView$Mode0.mode) {
                    return passwordView$Mode0;
                }
            }
            throw new IllegalArgumentException();
        }

        public static Mode valueOf(String s) {
        }

        public static Mode[] values() {
        }
    }

    class MyKeyListener implements View.OnKeyListener {
        final PasswordView cow;

        MyKeyListener(PasswordView passwordView0) {
        }

        @Override  // android.view.View$OnKeyListener
        public boolean onKey(View view0, int v, KeyEvent keyEvent0) {
        }
    }

    public interface PasswordListener {
        void Td();

        void Wwwwwwwwwwwwwwwwwwww(String arg1, boolean arg2);

        void dd(String arg1);
    }

    private int borderColor;
    private int borderWidth;
    private int cipherTextSize;
    private Mode cog;
    private long coh;
    private int coi;
    private int coj;
    private int cok;
    private int col;
    private boolean com;
    private boolean con;
    private boolean coo;
    private boolean cop;
    private static String coq;
    private String[] cor;
    private InputMethodManager cos;
    private PasswordListener cot;
    private Timer cou;
    private TimerTask cov;
    private int cursorColor;
    private Paint paint;
    private int passwordLength;
    private int passwordPadding;

    static {
    }

    public PasswordView(Context context0) {
    }

    public PasswordView(Context context0, AttributeSet attributeSet0) {
    }

    private int QQOOOOO(float f) {
    }

    private int QQOOOOOOOO(float f) {
    }

    private String Tc() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PasswordView passwordView0) {
        return passwordView0.passwordLength;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PasswordView passwordView0) {
        return passwordView0.coj;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PasswordView passwordView0) {
    }

    static PasswordListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PasswordView passwordView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PasswordView passwordView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PasswordView passwordView0, boolean z) {
    }

    static String[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PasswordView passwordView0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PasswordView passwordView0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PasswordView passwordView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PasswordView passwordView0, boolean z) {
        passwordView0.com = z;
        return z;
    }

    public void clearPassword() {
    }

    private String dc(String s) {
    }

    public Mode getMode() {
        return this.cog;
    }

    public String getPassword() {
    }

    private void init() {

        class com.dji.industry.pandora.uikit.widget.PasswordView.1 extends TimerTask {
            final PasswordView cow;

            com.dji.industry.pandora.uikit.widget.PasswordView.1(PasswordView passwordView0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // android.view.View
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo0) {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        if(motionEvent0.getAction() == 0) {
            this.requestFocus();
            this.cos.showSoftInput(this, 2);
            return true;
        }
        return super.onTouchEvent(motionEvent0);
    }

    @Override  // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    public void setCipherEnable(boolean z) {
    }

    public void setCursorColor(int v) {
    }

    public void setCursorEnable(boolean z) {
    }

    public void setMode(Mode passwordView$Mode0) {
        this.cog = passwordView$Mode0;
        this.postInvalidate();
    }

    public void setPasswordLength(int v) {
        this.passwordLength = v;
        this.postInvalidate();
    }

    public void setPasswordListener(PasswordListener passwordView$PasswordListener0) {
    }

    public void setPasswordSize(int v) {
    }
}

