package com.dji.industry.pilot.contactus;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class ContactUsActivity_ViewBinding implements Unbinder {
    private ContactUsActivity cCp;
    private View cCq;

    public ContactUsActivity_ViewBinding(ContactUsActivity contactUsActivity0) {
    }

    public ContactUsActivity_ViewBinding(ContactUsActivity contactUsActivity0, View view0) {

        class com.dji.industry.pilot.contactus.ContactUsActivity_ViewBinding.1 extends DebouncingOnClickListener {
            final ContactUsActivity cCr;
            final ContactUsActivity_ViewBinding cCs;

            com.dji.industry.pilot.contactus.ContactUsActivity_ViewBinding.1(ContactUsActivity_ViewBinding contactUsActivity_ViewBinding0, ContactUsActivity contactUsActivity0) {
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

