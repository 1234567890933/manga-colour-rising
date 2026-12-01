package c.d.b.a.e.a;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class m5 extends c.d.b.a.a.t.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l5 f5980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f5981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f5982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f5983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5984e;
    public final int f;

    public m5(l5 l5Var) {
        Drawable drawable;
        double dE;
        int iC;
        this.f5980a = l5Var;
        Uri uriB = null;
        try {
            c.d.b.a.c.a aVarA = l5Var.a();
            drawable = aVarA != null ? (Drawable) c.d.b.a.c.b.J1(aVarA) : null;
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
        this.f5981b = drawable;
        try {
            uriB = this.f5980a.b();
        } catch (RemoteException e3) {
            b.v.c.p1("", e3);
        }
        this.f5982c = uriB;
        try {
            dE = this.f5980a.e();
        } catch (RemoteException e4) {
            b.v.c.p1("", e4);
            dE = 1.0d;
        }
        this.f5983d = dE;
        int iD = -1;
        try {
            iC = this.f5980a.c();
        } catch (RemoteException e5) {
            b.v.c.p1("", e5);
            iC = -1;
        }
        this.f5984e = iC;
        try {
            iD = this.f5980a.d();
        } catch (RemoteException e6) {
            b.v.c.p1("", e6);
        }
        this.f = iD;
    }

    @Override // c.d.b.a.a.t.c
    public final Drawable a() {
        return this.f5981b;
    }

    @Override // c.d.b.a.a.t.c
    public final double b() {
        return this.f5983d;
    }

    @Override // c.d.b.a.a.t.c
    public final Uri c() {
        return this.f5982c;
    }

    @Override // c.d.b.a.a.t.c
    public final int d() {
        return this.f5984e;
    }

    @Override // c.d.b.a.a.t.c
    public final int e() {
        return this.f;
    }
}
