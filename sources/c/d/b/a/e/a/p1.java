package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class p1 implements c.d.b.a.a.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j5 f6582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.a.q f6583b = new c.d.b.a.a.q();

    public p1(j5 j5Var) {
        this.f6582a = j5Var;
    }

    public final c.d.b.a.a.q a() {
        try {
            if (this.f6582a.h() != null) {
                this.f6583b.c(this.f6582a.h());
            }
        } catch (RemoteException e2) {
            b.v.c.p1("Exception occurred while getting video controller", e2);
        }
        return this.f6583b;
    }
}
