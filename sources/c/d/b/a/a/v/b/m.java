package c.d.b.a.a.v.b;

import android.content.DialogInterface;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class m implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f3090b;

    public m(n nVar) {
        this.f3090b = nVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        g1.r(this.f3090b.f3092b, Uri.parse("https://support.google.com/dfp_premium/answer/7160685#push"));
    }
}
