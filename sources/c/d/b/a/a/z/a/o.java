package c.d.b.a.a.z.a;

import android.os.RemoteException;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.gl;
import c.d.b.a.e.a.o2;
import c.d.b.a.e.a.us1;
import c.d.b.a.e.a.w2;

/* JADX INFO: loaded from: classes.dex */
public final class o implements us1<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gl f3229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f3230b;

    public o(r rVar, gl glVar) {
        this.f3230b = rVar;
        this.f3229a = glVar;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        try {
            gl glVar = this.f3229a;
            String strValueOf = String.valueOf(th.getMessage());
            glVar.w(strValueOf.length() != 0 ? "Internal error. ".concat(strValueOf) : new String("Internal error. "));
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
    }

    @Override // c.d.b.a.e.a.us1
    public final void b(c cVar) {
        c cVar2 = cVar;
        try {
            o2<Boolean> o2Var = w2.p4;
            ct2 ct2Var = ct2.j;
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                if (this.f3230b.f.f7521d >= ((Integer) ct2Var.f.a(w2.r4)).intValue()) {
                    if (cVar2 == null) {
                        this.f3229a.S(null, null, null);
                        return;
                    } else {
                        this.f3229a.S(cVar2.f3207a, cVar2.f3208b, cVar2.f3209c);
                        return;
                    }
                }
            }
            if (cVar2 == null) {
                this.f3229a.K(null, null);
            } else {
                this.f3229a.K(cVar2.f3207a, cVar2.f3208b);
            }
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
    }
}
