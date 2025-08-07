package androidx.appcompat.app;

import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Map;

public class AppCompatViewInflater {
    static class DeclaredOnClickListener implements View.OnClickListener {
        private final View bN;
        private final String bO;
        private Method bP;
        private Context bQ;

        public DeclaredOnClickListener(View view0, String s) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s) {
            while(context0 != null) {
                try {
                    if(!context0.isRestricted()) {
                        Method method0 = context0.getClass().getMethod(this.bO, View.class);
                        if(method0 != null) {
                            this.bP = method0;
                            this.bQ = context0;
                            return;
                        }
                    }
                    goto label_7;
                }
                catch(NoSuchMethodException unused_ex) {
                label_7:
                    if((context0 instanceof ContextWrapper)) {
                        context0 = ((ContextWrapper)context0).getBaseContext();
                        continue;
                    }
                    context0 = null;
                }
            }
            int v = this.bN.getId();
            String s1 = v == -1 ? "" : " with id \'" + this.bN.getContext().getResources().getResourceEntryName(v) + "\'";
            throw new IllegalStateException("Could not find method " + this.bO + "(View) in a parent or ancestor Context for android:onClick " + "attribute defined on view " + this.bN.getClass() + s1);
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }
    }

    private static final String LOG_TAG;
    private final Object[] mConstructorArgs;
    private static final String[] sClassPrefixList;
    private static final Map sConstructorMap;
    private static final Class[] sConstructorSignature;
    private static final int[] sOnClickAttrs;

    static {
    }

    private void checkOnClickListener(View view0, AttributeSet attributeSet0) {
    }

    protected AppCompatAutoCompleteTextView createAutoCompleteTextView(Context context0, AttributeSet attributeSet0) {
    }

    protected AppCompatButton createButton(Context context0, AttributeSet attributeSet0) {
    }

    protected AppCompatCheckBox createCheckBox(Context context0, AttributeSet attributeSet0) {
    }

    protected AppCompatCheckedTextView createCheckedTextView(Context context0, AttributeSet attributeSet0) {
    }

    protected AppCompatEditText createEditText(Context context0, AttributeSet attributeSet0) {
        return new AppCompatEditText(context0, attributeSet0);
    }

    protected AppCompatImageButton createImageButton(Context context0, AttributeSet attributeSet0) {
    }

    protected AppCompatImageView createImageView(Context context0, AttributeSet attributeSet0) {
    }

    protected AppCompatMultiAutoCompleteTextView createMultiAutoCompleteTextView(Context context0, AttributeSet attributeSet0) {
    }

    protected AppCompatRadioButton createRadioButton(Context context0, AttributeSet attributeSet0) {
    }

    protected AppCompatRatingBar createRatingBar(Context context0, AttributeSet attributeSet0) {
    }

    protected AppCompatSeekBar createSeekBar(Context context0, AttributeSet attributeSet0) {
    }

    protected AppCompatSpinner createSpinner(Context context0, AttributeSet attributeSet0) {
    }

    protected AppCompatTextView createTextView(Context context0, AttributeSet attributeSet0) {
    }

    protected View createView(Context context0, String s, AttributeSet attributeSet0) {
    }

    final View createView(View view0, String s, Context context0, AttributeSet attributeSet0, boolean z, boolean z1, boolean z2, boolean z3) {
    }

    private View createViewByPrefix(Context context0, String s, String s1) throws ClassNotFoundException, InflateException {
        Constructor constructor0 = (Constructor)AppCompatViewInflater.sConstructorMap.get(s);
        if(constructor0 == null) {
            try {
                constructor0 = context0.getClassLoader().loadClass((s1 == null ? s : s1 + s)).asSubclass(View.class).getConstructor(AppCompatViewInflater.sConstructorSignature);
                AppCompatViewInflater.sConstructorMap.put(s, constructor0);
            label_4:
                constructor0.setAccessible(true);
                return (View)constructor0.newInstance(this.mConstructorArgs);
            }
            catch(Exception unused_ex) {
                return null;
            }
        }
        goto label_4;
    }

    private View createViewFromTag(Context context0, String s, AttributeSet attributeSet0) {
    }

    private static Context themifyContext(Context context0, AttributeSet attributeSet0, boolean z, boolean z1) {
    }

    private void verifyNotNull(View view0, String s) {
    }
}

