package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class nt1 extends bt1<ct1> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hs1 f6348e;
    public final /* synthetic */ pt1 f;

    public nt1(pt1 pt1Var, hs1 hs1Var) {
        this.f = pt1Var;
        Objects.requireNonNull(hs1Var);
        this.f6348e = hs1Var;
    }

    @Override // c.d.b.a.e.a.bt1
    public final /* bridge */ /* synthetic */ ct1 a() {
        ct1 ct1VarZza = this.f6348e.zza();
        wh1.O0(ct1VarZza, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.f6348e);
        return ct1VarZza;
    }

    @Override // c.d.b.a.e.a.bt1
    public final String b() {
        return this.f6348e.toString();
    }

    @Override // c.d.b.a.e.a.bt1
    public final boolean c() {
        return this.f.isDone();
    }

    @Override // c.d.b.a.e.a.bt1
    public final /* bridge */ /* synthetic */ void d(ct1 ct1Var, Throwable th) {
        ct1 ct1Var2 = ct1Var;
        if (th == null) {
            this.f.m(ct1Var2);
        } else {
            this.f.l(th);
        }
    }
}
