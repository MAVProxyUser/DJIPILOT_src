package androidx.core.app;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.os.Build.VERSION;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.Preconditions;
import androidx.versionedparcelable.VersionedParcelable;

public final class RemoteActionCompat implements VersionedParcelable {
    public IconCompat Kz;
    public PendingIntent OX;
    public boolean OY;
    public CharSequence gZ;
    public CharSequence mTitle;
    public boolean oQ;

    public RemoteActionCompat() {
    }

    public RemoteActionCompat(RemoteActionCompat remoteActionCompat0) {
    }

    public RemoteActionCompat(IconCompat iconCompat0, CharSequence charSequence0, CharSequence charSequence1, PendingIntent pendingIntent0) {
        this.Kz = (IconCompat)Preconditions.checkNotNull(iconCompat0);
        this.mTitle = (CharSequence)Preconditions.checkNotNull(charSequence0);
        this.gZ = (CharSequence)Preconditions.checkNotNull(charSequence1);
        this.OX = (PendingIntent)Preconditions.checkNotNull(pendingIntent0);
        this.oQ = true;
        this.OY = true;
    }

    public static RemoteActionCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteAction remoteAction0) {
    }

    public IconCompat eV() {
    }

    public RemoteAction fv() {
        RemoteAction remoteAction0 = new RemoteAction(this.Kz.gm(), this.mTitle, this.gZ, this.OX);
        remoteAction0.setEnabled(this.isEnabled());
        if(Build.VERSION.SDK_INT >= 28) {
            remoteAction0.setShouldShowIcon(this.shouldShowIcon());
        }
        return remoteAction0;
    }

    public PendingIntent getActionIntent() {
    }

    public CharSequence getContentDescription() {
    }

    public CharSequence getTitle() {
    }

    public boolean isEnabled() {
    }

    public void setEnabled(boolean z) {
    }

    public void setShouldShowIcon(boolean z) {
        this.OY = z;
    }

    public boolean shouldShowIcon() {
    }
}

