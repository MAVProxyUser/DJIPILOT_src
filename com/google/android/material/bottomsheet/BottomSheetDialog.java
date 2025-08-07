package com.google.android.material.bottomsheet;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R.id;
import com.google.android.material.R.layout;

public class BottomSheetDialog extends AppCompatDialog {
    private BottomSheetBehavior behavior;
    private BottomSheetCallback bottomSheetCallback;
    boolean cancelable;
    private boolean canceledOnTouchOutside;
    private boolean canceledOnTouchOutsideSet;

    public BottomSheetDialog(Context context0) {
    }

    public BottomSheetDialog(Context context0, int v) {
    }

    protected BottomSheetDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        super(context0, z, dialogInterface$OnCancelListener0);
        this.cancelable = true;
        this.canceledOnTouchOutside = true;
        this.bottomSheetCallback = new BottomSheetCallback() {
            @Override  // com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback
            public void onSlide(View view0, float f) {
            }

            @Override  // com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback
            public void onStateChanged(View view0, int v) {
            }
        };
        this.supportRequestWindowFeature(1);
        this.cancelable = z;
    }

    private static int getThemeResId(Context context0, int v) {
    }

    @Override  // androidx.appcompat.app.AppCompatDialog
    public void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Dialog
    protected void onStart() {
    }

    @Override  // android.app.Dialog
    public void setCancelable(boolean z) {
    }

    @Override  // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
    }

    @Override  // androidx.appcompat.app.AppCompatDialog
    public void setContentView(int v) {
    }

    @Override  // androidx.appcompat.app.AppCompatDialog
    public void setContentView(View view0) {
    }

    @Override  // androidx.appcompat.app.AppCompatDialog
    public void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    boolean shouldWindowCloseOnTouchOutside() {
    }

    private View wrapInBottomSheet(int v, View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        View view1 = (FrameLayout)View.inflate(this.getContext(), layout.design_bottom_sheet_dialog, null);
        CoordinatorLayout coordinatorLayout0 = (CoordinatorLayout)((FrameLayout)view1).findViewById(id.coordinator);
        if(v != 0 && view0 == null) {
            view0 = this.getLayoutInflater().inflate(v, coordinatorLayout0, false);
        }
        FrameLayout frameLayout0 = (FrameLayout)coordinatorLayout0.findViewById(id.design_bottom_sheet);
        this.behavior = BottomSheetBehavior.from(frameLayout0);
        this.behavior.setBottomSheetCallback(this.bottomSheetCallback);
        this.behavior.setHideable(this.cancelable);
        if(viewGroup$LayoutParams0 == null) {
            frameLayout0.addView(view0);
        }
        else {
            frameLayout0.addView(view0, viewGroup$LayoutParams0);
        }
        coordinatorLayout0.findViewById(id.touch_outside).setOnClickListener(new View.OnClickListener() {
            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        });
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(frameLayout0, new AccessibilityDelegateCompat() {
            @Override  // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
                super.onInitializeAccessibilityNodeInfo(view0, accessibilityNodeInfoCompat0);
                if(BottomSheetDialog.this.cancelable) {
                    accessibilityNodeInfoCompat0.addAction(0x100000);
                    accessibilityNodeInfoCompat0.setDismissable(true);
                    return;
                }
                accessibilityNodeInfoCompat0.setDismissable(false);
            }

            @Override  // androidx.core.view.AccessibilityDelegateCompat
            public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
            }
        });
        frameLayout0.setOnTouchListener(new View.OnTouchListener() {
            @Override  // android.view.View$OnTouchListener
            public boolean onTouch(View view0, MotionEvent motionEvent0) {
                return true;
            }
        });
        return view1;
    }
}

