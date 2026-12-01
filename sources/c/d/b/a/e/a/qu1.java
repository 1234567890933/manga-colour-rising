package c.d.b.a.e.a;

import java.security.GeneralSecurityException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class qu1 implements su1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nu1 f6954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ du1 f6955b;

    public qu1(nu1 nu1Var, du1 du1Var) {
        this.f6954a = nu1Var;
        this.f6955b = du1Var;
    }

    @Override // c.d.b.a.e.a.su1
    public final zt1<?> a() {
        nu1 nu1Var = this.f6954a;
        return new mu1(nu1Var, this.f6955b, nu1Var.f4196c);
    }

    @Override // c.d.b.a.e.a.su1
    public final Class<?> b() {
        return this.f6954a.getClass();
    }

    @Override // c.d.b.a.e.a.su1
    public final Class<?> c() {
        return this.f6955b.getClass();
    }

    @Override // c.d.b.a.e.a.su1
    public final <Q> zt1<Q> d(Class<Q> cls) throws GeneralSecurityException {
        try {
            return new mu1(this.f6954a, this.f6955b, cls);
        } catch (IllegalArgumentException e2) {
            throw new GeneralSecurityException("Primitive type not supported", e2);
        }
    }

    @Override // c.d.b.a.e.a.su1
    public final Set<Class<?>> e() {
        return this.f6954a.f();
    }
}
