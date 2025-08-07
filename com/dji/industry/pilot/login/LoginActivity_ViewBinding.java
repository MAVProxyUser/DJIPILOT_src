package com.dji.industry.pilot.login;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class LoginActivity_ViewBinding implements Unbinder {
    private LoginActivity eOE;
    private View eOF;
    private View eOG;
    private View eOH;

    public LoginActivity_ViewBinding(LoginActivity loginActivity0) {
    }

    public LoginActivity_ViewBinding(LoginActivity loginActivity0, View view0) {

        class com.dji.industry.pilot.login.LoginActivity_ViewBinding.1 extends DebouncingOnClickListener {
            final LoginActivity eOI;
            final LoginActivity_ViewBinding eOJ;

            com.dji.industry.pilot.login.LoginActivity_ViewBinding.1(LoginActivity_ViewBinding loginActivity_ViewBinding0, LoginActivity loginActivity0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.login.LoginActivity_ViewBinding.2 extends DebouncingOnClickListener {
            final LoginActivity eOI;
            final LoginActivity_ViewBinding eOJ;

            com.dji.industry.pilot.login.LoginActivity_ViewBinding.2(LoginActivity_ViewBinding loginActivity_ViewBinding0, LoginActivity loginActivity0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.eOI.onSignUpClick();
            }
        }


        class com.dji.industry.pilot.login.LoginActivity_ViewBinding.3 extends DebouncingOnClickListener {
            final LoginActivity eOI;
            final LoginActivity_ViewBinding eOJ;

            com.dji.industry.pilot.login.LoginActivity_ViewBinding.3(LoginActivity_ViewBinding loginActivity_ViewBinding0, LoginActivity loginActivity0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

