package c.d.b.a.e.a;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ou1 implements su1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zt1 f6553a;

    public ou1(zt1 zt1Var) {
        this.f6553a = zt1Var;
    }

    @Override // c.d.b.a.e.a.su1
    public final zt1<?> a() {
        return this.f6553a;
    }

    @Override // c.d.b.a.e.a.su1
    public final Class<?> b() {
        return this.f6553a.getClass();
    }

    @Override // c.d.b.a.e.a.su1
    public final Class<?> c() {
        return null;
    }

    @Override // c.d.b.a.e.a.su1
    public final <Q> zt1<Q> d(Class<Q> cls) {
        if (((au1) this.f6553a).f3589b.equals(cls)) {
            return this.f6553a;
        }
        throw new InternalError("This should never be called, as we always first check supportedPrimitives.");
    }

    @Override // c.d.b.a.e.a.su1
    public final Set<Class<?>> e() {
        return Collections.singleton(((au1) this.f6553a).f3589b);
    }
}
