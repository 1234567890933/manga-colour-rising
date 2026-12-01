package c.d.b.a.a.z.a;

import android.net.Uri;
import android.os.RemoteException;
import c.d.b.a.e.a.us1;
import c.d.b.a.e.a.zg;
import java.util.ArrayList;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes.dex */
public final class p implements us1<ArrayList<Uri>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zg f3231a;

    public p(zg zgVar) {
        this.f3231a = zgVar;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        try {
            zg zgVar = this.f3231a;
            String strValueOf = String.valueOf(th.getMessage());
            zgVar.E(strValueOf.length() != 0 ? "Internal error: ".concat(strValueOf) : new String("Internal error: "));
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
    }

    @Override // c.d.b.a.e.a.us1
    public final /* bridge */ /* synthetic */ void b(@Nonnull ArrayList<Uri> arrayList) {
        try {
            this.f3231a.I2(arrayList);
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
    }
}
