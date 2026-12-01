package c.d.b.a.e.a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class u31 implements o81 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ct1<String> f7616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f7617b;

    public u31(ct1<String> ct1Var, Executor executor) {
        this.f7616a = ct1Var;
        this.f7617b = executor;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1 zza() {
        return hu0.s(this.f7616a, s31.f7210a, this.f7617b);
    }
}
