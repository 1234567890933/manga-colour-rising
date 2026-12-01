package c.d.b.a.e.a;

import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class vc1<R> implements mi1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final od1<R> f7890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qd1 f7891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ds2 f7892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f7894e;
    public final os2 f;

    @Nullable
    public final ai1 g;

    public vc1(od1<R> od1Var, qd1 qd1Var, ds2 ds2Var, String str, Executor executor, os2 os2Var, @Nullable ai1 ai1Var) {
        this.f7890a = od1Var;
        this.f7891b = qd1Var;
        this.f7892c = ds2Var;
        this.f7893d = str;
        this.f7894e = executor;
        this.f = os2Var;
        this.g = ai1Var;
    }

    @Override // c.d.b.a.e.a.mi1
    @Nullable
    public final ai1 a() {
        return this.g;
    }

    @Override // c.d.b.a.e.a.mi1
    public final mi1 b() {
        return new vc1(this.f7890a, this.f7891b, this.f7892c, this.f7893d, this.f7894e, this.f, this.g);
    }

    @Override // c.d.b.a.e.a.mi1
    public final Executor zza() {
        return this.f7894e;
    }
}
