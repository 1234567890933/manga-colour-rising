package c.d.b.a.e.a;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class rf implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sf f7085b;

    public rf(sf sfVar) {
        this.f7085b = sfVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.f7085b.b("User canceled the download.");
    }
}
