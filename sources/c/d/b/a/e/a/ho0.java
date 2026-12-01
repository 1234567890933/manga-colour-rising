package c.d.b.a.e.a;

import android.content.Context;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ho0 implements vn0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yn0 f5046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final of1 f5047c;

    public ho0(long j, Context context, yn0 yn0Var, ct ctVar, String str) {
        this.f5045a = j;
        this.f5046b = yn0Var;
        bv bvVarU = ctVar.u();
        Objects.requireNonNull(bvVarU);
        Objects.requireNonNull(context);
        bvVarU.f3803a = context;
        bvVarU.f3804b = str;
        this.f5047c = bvVarU.a().h.a();
    }

    @Override // c.d.b.a.e.a.vn0
    public final void a() {
        try {
            of1 of1Var = this.f5047c;
            go0 go0Var = new go0(this);
            Objects.requireNonNull(of1Var);
            b.v.c.e("#008 Must be called on the main UI thread.");
            of1Var.f6468c.f3699e.set(go0Var);
            of1 of1Var2 = this.f5047c;
            c.d.b.a.c.b bVar = new c.d.b.a.c.b(null);
            synchronized (of1Var2) {
                of1Var2.F3(bVar, of1Var2.h);
            }
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    @Override // c.d.b.a.e.a.vn0
    public final void b() {
    }

    @Override // c.d.b.a.e.a.vn0
    public final void c(ds2 ds2Var) {
        try {
            of1 of1Var = this.f5047c;
            fo0 fo0Var = new fo0(this);
            synchronized (of1Var) {
                of1Var.H3(ds2Var, fo0Var, 2);
            }
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }
}
