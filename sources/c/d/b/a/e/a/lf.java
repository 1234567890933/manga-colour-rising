package c.d.b.a.e.a;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class lf implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ mf f5833b;

    public lf(mf mfVar) {
        this.f5833b = mfVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.f5833b.b("Operation denied by user.");
    }
}
