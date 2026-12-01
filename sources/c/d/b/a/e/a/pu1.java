package c.d.b.a.e.a;

import java.security.GeneralSecurityException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class pu1 implements su1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ du1 f6762a;

    public pu1(du1 du1Var) {
        this.f6762a = du1Var;
    }

    @Override // c.d.b.a.e.a.su1
    public final zt1<?> a() {
        du1 du1Var = this.f6762a;
        return new au1(du1Var, du1Var.f4196c);
    }

    @Override // c.d.b.a.e.a.su1
    public final Class<?> b() {
        return this.f6762a.getClass();
    }

    @Override // c.d.b.a.e.a.su1
    public final Class<?> c() {
        return null;
    }

    @Override // c.d.b.a.e.a.su1
    public final <Q> zt1<Q> d(Class<Q> cls) throws GeneralSecurityException {
        try {
            return new au1(this.f6762a, cls);
        } catch (IllegalArgumentException e2) {
            throw new GeneralSecurityException("Primitive type not supported", e2);
        }
    }

    @Override // c.d.b.a.e.a.su1
    public final Set<Class<?>> e() {
        return this.f6762a.f();
    }
}
